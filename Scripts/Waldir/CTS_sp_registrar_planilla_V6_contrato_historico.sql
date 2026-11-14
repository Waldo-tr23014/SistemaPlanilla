-- ===== sp_registrar_planilla_CTS_V6_contrato_historico.sql =====
/*
 CTS - Planilla con salario devengado por minutos reales. Version 6: corrige vigencia historica de contratos.
 Basada en V5; mantiene permiso PROCESAR_PLANILLAS y las formulas de pago.
 Tablas verificadas contra CTS_BD_fechas_corregidas(2).sql.
 REGLAS ESPECIFICAS DEL PROYECTO (no implica validacion de normativa laboral):
 - Solo TPJ_ORD alimenta salario devengado y minutos nocturnos.
 - TPJ_EXO se paga como adicional a valor ordinario por minuto (factor 1).
 - Pago de nocturnidad es COMPLEMENTO de 1 vez el minuto nocturno.
 - ISSS por incapacidad: 75% del salario diario (salario mensual/2/15),
   con maximo de 44 horas equivalentes (5.5 dias de 8 horas) por quincena.
   Solo cubre dias del periodo SIN asistencias.
 - Deducciones aplican SOLO contra salario_devengado (no contra incapacidad,
   bonos, horas extra ni complemento nocturno).
 - Prestamos/anticipos: SOLO se calculan, NO se actualizan aqui.
 - El procesamiento real de cuotas/anticipos queda pendiente de diseñar
   para la transicion de planilla a Pagada.
*/
CREATE OR ALTER PROCEDURE dbo.sp_registrar_planilla
	@id_usuario   VARCHAR(10),
	@id_rol		  VARCHAR(10),
    @id_planilla  VARCHAR(10),
    @fecha_inicio DATE,
    @fecha_fin    DATE,
    @periodo      VARCHAR(50)
AS
BEGIN
    SET NOCOUNT ON;
    SET XACT_ABORT ON;

    -- Verificar permiso para procesar planillas
    IF NOT EXISTS (
        SELECT 1
        FROM dbo.Usuarios AS u
        INNER JOIN dbo.rolpermiso AS rp
            ON u.id_rol = rp.id_rol
        INNER JOIN dbo.Permisos AS p
            ON rp.id_permiso = p.id_permiso
        WHERE u.id_usuario = @id_usuario
          AND u.estado = 1
          AND p.nombre_permiso = 'PROCESAR_PLANILLAS'
    )
    BEGIN
        THROW 50012,
            'No tiene permiso para procesar planillas.',
            1;
    END;

    DECLARE @inicio_inclusivo DATETIME;
    DECLARE @fin_exclusivo DATETIME;
    DECLARE @lock_result INT;
    DECLARE @total_empleados INT;
    DECLARE @i INT = 1;

    DECLARE @empleados TABLE (
        fila INT IDENTITY(1,1) PRIMARY KEY,
        id_empleado VARCHAR(10) NOT NULL,
        salario_base DECIMAL(10,2) NOT NULL
    );

    DECLARE @id_empleado VARCHAR(10);
    DECLARE @v_salario_base_mensual DECIMAL(10,2);
    DECLARE @v_salario_base_quincenal DECIMAL(18,2);
    DECLARE @v_valor_minutos DECIMAL(18,8);
    DECLARE @v_salario_diario DECIMAL(18,8);

    DECLARE @minutos_trabajados INT;
    DECLARE @minutos_extra INT;
    DECLARE @minutos_nocturnos INT;
    DECLARE @dias_incapacidad INT;
    DECLARE @dias_incapacidad_pagados DECIMAL(4,1);

    DECLARE @salario_devengado DECIMAL(10,2);
    DECLARE @pago_horas_extra DECIMAL(10,2);
    DECLARE @pago_nocturnidad DECIMAL(10,2);
    DECLARE @pago_incapacidad DECIMAL(10,2);
    DECLARE @bonificaciones DECIMAL(10,2);

    DECLARE @tasa_isss DECIMAL(5,2);
    DECLARE @tasa_afp DECIMAL(5,2);
    DECLARE @porcentaje_renta DECIMAL(5,2);
    DECLARE @cuota_fija_renta DECIMAL(10,2);

    DECLARE @retencion_renta DECIMAL(10,2);
    DECLARE @descuento_isss DECIMAL(10,2);
    DECLARE @descuento_afp DECIMAL(10,2);
    DECLARE @descuento_anticipo DECIMAL(10,2);
    DECLARE @descuento_prestamo DECIMAL(10,2);
    DECLARE @saldo_base DECIMAL(18,2);
    DECLARE @salario_neto DECIMAL(18,2);

    IF NULLIF(LTRIM(RTRIM(@id_planilla)), '') IS NULL
       OR @fecha_inicio IS NULL
       OR @fecha_fin IS NULL
       OR NULLIF(LTRIM(RTRIM(@periodo)), '') IS NULL
        THROW 50001, 'Debe proporcionar ID, fechas y periodo.', 1;

    IF @fecha_fin <= @fecha_inicio
        THROW 50002, 'La fecha final debe ser posterior a la inicial.', 1;

    IF @fecha_fin = '9999-12-31'
        THROW 50003, 'La fecha final no puede ser 9999-12-31.', 1;

    SET @inicio_inclusivo = CAST(@fecha_inicio AS DATETIME);
    SET @fin_exclusivo = DATEADD(DAY, 1, CAST(@fecha_fin AS DATETIME));

    BEGIN TRY
        BEGIN TRANSACTION;

        -- Serializa las ejecuciones de ESTE procedimiento.
        EXEC @lock_result = sys.sp_getapplock
            @Resource = 'CTS_GENERAR_PLANILLA',
            @LockMode = 'Exclusive',
            @LockOwner = 'Transaction',
            @LockTimeout = 10000;

        IF @lock_result < 0
            THROW 50004, 'No se pudo bloquear la generacion de planilla.', 1;

        IF EXISTS (
            SELECT 1 FROM dbo.Planilla WITH (UPDLOCK, HOLDLOCK)
            WHERE id_planilla = @id_planilla
        )
            THROW 50005, 'Ya existe una planilla con ese ID.', 1;

        -- Se bloquean solapamientos con planillas NO anuladas.
        -- Requiere UX_PLANILLA_PERIODO_NO_ANULADA en lugar de la UNIQUE original.
        IF EXISTS (
            SELECT 1 FROM dbo.Planilla WITH (UPDLOCK, HOLDLOCK)
            WHERE @fecha_inicio <= fecha_fin
              AND @fecha_fin >= fecha_inicio
              AND estado <> 'Anulada'
        )
            THROW 50006, 'El periodo se superpone con otra planilla.', 1;

        INSERT INTO dbo.Planilla (id_planilla, fecha_inicio, fecha_fin, periodo)
        VALUES (@id_planilla, @fecha_inicio, @fecha_fin, @periodo);

        -- Elegibilidad HISTORICA: el estado actual del contrato no impide
        -- pagar un periodo anterior a la renuncia, despido o finalizacion.
        -- Las fechas de fin y finalizacion real se consideran INCLUSIVAS.
        -- Si existen varios contratos, el empleado se inserta solo una vez.
        INSERT INTO @empleados (id_empleado, salario_base)
        SELECT e.id_empleado, e.salario_base
        FROM dbo.Empleado AS e
        WHERE EXISTS (
            SELECT 1
            FROM dbo.Contrato AS c
            WHERE c.id_empleado = e.id_empleado
              AND c.fecha_inicio <= @fecha_fin
              AND (c.fecha_fin IS NULL OR c.fecha_fin >= @fecha_inicio)
              AND (c.fecha_finalizacion_real IS NULL
                   OR c.fecha_finalizacion_real >= @fecha_inicio)
        );

        SELECT @total_empleados = COUNT(*) FROM @empleados;
        IF @total_empleados = 0
            THROW 50007, 'No hay empleados con contratos vigentes en el periodo.', 1;

        -- Las tasas son iguales para todos los empleados del mismo periodo.
        SET @tasa_isss = NULL;
        SET @tasa_afp = NULL;

        SELECT TOP (1) @tasa_isss = t.porcentaje
        FROM dbo.Tasa_Cotizacion AS t
        WHERE t.tipo_cotizacion = 'ISSS'
          AND t.fecha_inicio_vigencia <= @fecha_fin
          AND (t.fecha_fin_vigencia IS NULL OR t.fecha_fin_vigencia >= @fecha_fin)
        ORDER BY t.fecha_inicio_vigencia DESC, t.id_tasa DESC;

        SELECT TOP (1) @tasa_afp = t.porcentaje
        FROM dbo.Tasa_Cotizacion AS t
        WHERE t.tipo_cotizacion = 'AFP'
          AND t.fecha_inicio_vigencia <= @fecha_fin
          AND (t.fecha_fin_vigencia IS NULL OR t.fecha_fin_vigencia >= @fecha_fin)
        ORDER BY t.fecha_inicio_vigencia DESC, t.id_tasa DESC;

        IF @tasa_isss IS NULL OR @tasa_afp IS NULL
            THROW 50008, 'No hay tasas ISSS y AFP vigentes al cierre del periodo.', 1;

        WHILE @i <= @total_empleados
        BEGIN
            SELECT
                @id_empleado = x.id_empleado,
                @v_salario_base_mensual = x.salario_base
            FROM @empleados AS x WHERE x.fila = @i;

            SET @v_salario_base_quincenal = @v_salario_base_mensual / 2.0;
            SET @v_valor_minutos = @v_salario_base_quincenal / 5280.0;
            SET @v_salario_diario = @v_salario_base_quincenal / 15.0;
            SET @bonificaciones = 0;

            /*
             TPJ_ORD: todos los minutos ordinarios se pagan una sola vez
             dentro de salario_devengado. Los nocturnos solo generan
             el complemento posterior, no otro salario devengado.
             TPJ_EXO: su duracion se guarda y paga aparte.
             Se recortan las asistencias tanto al periodo de planilla
             COMO a los periodos historicos reales de los contratos.
             Varios contratos superpuestos o contiguos se fusionan para
             evitar contar los mismos minutos dos veces.
            */
            ;WITH ContratosRecortados AS (
                SELECT
                    CASE WHEN c.fecha_inicio < @fecha_inicio
                         THEN @inicio_inclusivo
                         ELSE CAST(c.fecha_inicio AS DATETIME) END AS inicio,
                    CASE
                        -- Se toma la fecha mas temprana de las dos terminaciones.
                        -- Se usa el dia siguiente como limite exclusivo.
                        WHEN c.fecha_fin IS NOT NULL
                             AND c.fecha_fin < @fecha_fin
                             AND (c.fecha_finalizacion_real IS NULL
                                  OR c.fecha_fin <= c.fecha_finalizacion_real)
                            THEN DATEADD(DAY, 1, CAST(c.fecha_fin AS DATETIME))
                        WHEN c.fecha_finalizacion_real IS NOT NULL
                             AND c.fecha_finalizacion_real < @fecha_fin
                            THEN DATEADD(DAY, 1, CAST(c.fecha_finalizacion_real AS DATETIME))
                        ELSE @fin_exclusivo
                    END AS fin
                FROM dbo.Contrato AS c
                WHERE c.id_empleado = @id_empleado
                  AND c.fecha_inicio <= @fecha_fin
                  AND (c.fecha_fin IS NULL OR c.fecha_fin >= @fecha_inicio)
                  AND (c.fecha_finalizacion_real IS NULL
                       OR c.fecha_finalizacion_real >= @fecha_inicio)
            ),
            ContratosOrdenados AS (
                SELECT inicio, fin,
                       MAX(fin) OVER (
                           ORDER BY inicio, fin
                           ROWS BETWEEN UNBOUNDED PRECEDING AND 1 PRECEDING
                       ) AS fin_max_anterior
                FROM ContratosRecortados
                WHERE fin > inicio
            ),
            ContratosAgrupados AS (
                SELECT inicio, fin,
                       SUM(CASE WHEN fin_max_anterior IS NULL
                                     OR inicio > fin_max_anterior
                                THEN 1 ELSE 0 END) OVER (
                           ORDER BY inicio, fin
                           ROWS UNBOUNDED PRECEDING
                       ) AS grupo
                FROM ContratosOrdenados
            ),
            PeriodosContrato AS (
                SELECT MIN(inicio) AS inicio, MAX(fin) AS fin
                FROM ContratosAgrupados
                GROUP BY grupo
            ),
            AsistenciasDelPeriodo AS (
                SELECT a.id_tipo_jornada,
                    CASE WHEN a.hora_entrada > pc.inicio
                         THEN a.hora_entrada ELSE pc.inicio END AS inicio,
                    CASE WHEN a.hora_salida < pc.fin
                         THEN a.hora_salida ELSE pc.fin END AS fin
                FROM dbo.Asistencia AS a
                INNER JOIN PeriodosContrato AS pc
                    ON a.hora_entrada < pc.fin
                   AND a.hora_salida > pc.inicio
                WHERE a.id_empleado = @id_empleado
                  AND a.id_tipo_jornada IN ('TPJ_ORD', 'TPJ_EXO')
            )
            SELECT
                @minutos_trabajados = COALESCE(SUM(
                    CASE WHEN h.id_tipo_jornada = 'TPJ_ORD'
                         THEN DATEDIFF(MINUTE, h.inicio, h.fin) ELSE 0 END), 0),
                @minutos_extra = COALESCE(SUM(
                    CASE WHEN h.id_tipo_jornada = 'TPJ_EXO'
                         THEN DATEDIFF(MINUTE, h.inicio, h.fin) ELSE 0 END), 0),
                @minutos_nocturnos = COALESCE(SUM(
                    CASE WHEN h.id_tipo_jornada = 'TPJ_ORD'
                         THEN COALESCE(n.minutos_noche, 0) ELSE 0 END), 0)
            FROM AsistenciasDelPeriodo AS h
            OUTER APPLY (
                -- Se examinan las ventanas nocturnas 00:00-06:00 y 18:00-24:00
                -- del dia inicial y del dia siguiente (turno 18:00-02:00).
                -- IMPORTANTE: se calculan los limites de cada interseccion
                -- ANTES de SUM para evitar el error 8124 de SQL Server.
                SELECT SUM(
                    CASE
                        WHEN recorte.fin_real > recorte.inicio_real
                        THEN DATEDIFF(MINUTE,
                                      recorte.inicio_real,
                                      recorte.fin_real)
                        ELSE 0
                    END
                ) AS minutos_noche
                FROM (VALUES (0), (1)) AS x(desfase)
                CROSS APPLY (
                    SELECT DATEADD(DAY, x.desfase,
                                   CAST(CAST(h.inicio AS DATE) AS DATETIME)) AS dia
                ) AS d
                CROSS APPLY (VALUES
                    (d.dia, DATEADD(HOUR, 6, d.dia)),
                    (DATEADD(HOUR, 18, d.dia), DATEADD(DAY, 1, d.dia))
                ) AS w(inicio_noche, fin_noche)
                CROSS APPLY (
                    SELECT
                        CASE WHEN h.inicio > w.inicio_noche
                             THEN h.inicio ELSE w.inicio_noche END AS inicio_real,
                        CASE WHEN h.fin < w.fin_noche
                             THEN h.fin ELSE w.fin_noche END AS fin_real
                ) AS recorte
            ) AS n;

            SET @salario_devengado = ROUND(@minutos_trabajados * @v_valor_minutos, 2);
            SET @pago_horas_extra = ROUND(@minutos_extra * @v_valor_minutos, 2);
            -- Una vez adicional al salario que esos minutos YA devengaron.
            SET @pago_nocturnidad = ROUND(@minutos_nocturnos * @v_valor_minutos, 2);

            /*
             INCAPACIDAD ISSS:
             - Dias de calendario dentro del periodo y del contrato.
             - Sin asistencia ese dia (la incapacidad sustituye la ausencia).
             - Una fecha cuenta una vez aunque haya dos suspensiones ISSS.
             - Maximo 44 horas equivalentes => 5.5 dias de 8 horas.
             - Salario diario = (salario_base / 2) / 15; se paga 75%.
            */
            ;WITH Dias AS (
                SELECT @fecha_inicio AS dia
                UNION ALL
                SELECT DATEADD(DAY, 1, dia)
                FROM Dias
                WHERE dia < @fecha_fin
            )
            SELECT @dias_incapacidad = COUNT(*)
            FROM Dias AS d
            WHERE EXISTS (
                SELECT 1
                FROM dbo.SuspensionContrato AS s
                INNER JOIN dbo.TipoSuspension AS ts
                    ON ts.id_tipo_suspension = s.id_tipo_suspension
                INNER JOIN dbo.Contrato AS c
                    ON c.id_contrato = s.id_contrato
                WHERE c.id_empleado = @id_empleado
                  -- La incapacidad historica sigue contando si el contrato
                  -- hoy esta Finalizado o Despedido.
                  AND ts.nombre = 'ISSS'
                  AND s.fecha_inicio <= d.dia
                  AND (s.fecha_fin IS NULL OR s.fecha_fin >= d.dia)
                  AND c.fecha_inicio <= d.dia
                  AND (c.fecha_fin IS NULL OR c.fecha_fin >= d.dia)
                  AND (c.fecha_finalizacion_real IS NULL
                       OR c.fecha_finalizacion_real >= d.dia)
            )
            AND NOT EXISTS (
                SELECT 1
                FROM dbo.Asistencia AS a
                WHERE a.id_empleado = @id_empleado
                  AND a.hora_entrada < DATEADD(DAY, 1, CAST(d.dia AS DATETIME))
                  AND a.hora_salida > CAST(d.dia AS DATETIME)
            )
            OPTION (MAXRECURSION 0);

            SET @dias_incapacidad_pagados = CASE
                WHEN @dias_incapacidad > 5 THEN 5.5
                ELSE CAST(@dias_incapacidad AS DECIMAL(4,1))
            END;
            SET @pago_incapacidad = ROUND(
                @dias_incapacidad_pagados * @v_salario_diario * 0.75, 2);

            -- Las tasas se aplican al DEVENGADO, NO al salario base.
            SET @descuento_isss = ROUND(@salario_devengado * @tasa_isss / 100.0, 2);
            SET @descuento_afp = ROUND(@salario_devengado * @tasa_afp / 100.0, 2);

            -- El salario mensual SOLO se utiliza para ubicar tramo renta.
            SET @porcentaje_renta = 0;
            SET @cuota_fija_renta = 0;

            SELECT TOP (1)
                @porcentaje_renta = r.porcentaje,
                @cuota_fija_renta = r.cuota_fija
            FROM dbo.Tramo_Renta AS r
            WHERE @v_salario_base_mensual >= r.limite_inferior
              AND (r.limite_superior IS NULL
                   OR @v_salario_base_mensual <= r.limite_superior)
              AND r.fecha_inicio_vigencia <= @fecha_fin
              AND (r.fecha_fin_vigencia IS NULL OR r.fecha_fin_vigencia >= @fecha_fin)
            ORDER BY r.fecha_inicio_vigencia DESC, r.id_tramo DESC;

            -- Sin salario devengado no corresponde generar renta.
            -- Evita que la cuota fija cause saldo negativo en una
            -- quincena con cero asistencias y pago solo por incapacidad.
            IF @salario_devengado = 0
                SET @retencion_renta = 0;
            ELSE
                SET @retencion_renta = ROUND(
                    @salario_devengado * @porcentaje_renta / 100.0
                    + @cuota_fija_renta, 2);

            -- IMPORTANTE: no permitir que descuentos consuman incapacidad,
            -- horas extra, complemento nocturno o bonos.
            SET @saldo_base = @salario_devengado
                            - @retencion_renta - @descuento_isss - @descuento_afp;
            IF @saldo_base < 0
                THROW 50009, 'Las retenciones obligatorias exceden el salario devengado.', 1;

            -- Los anticipos se RESERVAN en el detalle, no se entregan ni pagan.
            -- Se consideran los aprobados solicitados hasta fecha_fin.
            SELECT @descuento_anticipo = COALESCE(SUM(a.monto), 0)
            FROM dbo.Anticipo AS a
            WHERE a.id_empleado = @id_empleado
              AND a.estado = 'Aprobado'
              AND a.fecha_solicitud <= @fecha_fin;

            IF @descuento_anticipo > ROUND(@v_salario_base_quincenal * 0.50, 2)
                THROW 50010, 'Los anticipos aprobados superan el 50% de la quincena.', 1;

            IF @descuento_anticipo > @saldo_base
                THROW 50011, 'Los anticipos superan el salario devengado disponible.', 1;

            SET @saldo_base = @saldo_base - @descuento_anticipo;

            /*
             Estimar cuotas vencidas/que vencen hasta fecha_fin, por orden
             de fecha de vencimiento, numero y ID. No modifica las cuotas.
             Si no alcanza el saldo del salario devengado, solo se reserva
             el importe disponible, como pago parcial.
            */
            SET @descuento_prestamo = 0;
            ;WITH Cuotas AS (
                SELECT
                    CAST(cp.monto_cuota - cp.monto_pagado AS DECIMAL(18,2))
                        AS pendiente,
                    SUM(CAST(cp.monto_cuota - cp.monto_pagado AS DECIMAL(18,2)))
                        OVER (ORDER BY cp.fecha_vencimiento,
                                       cp.numero_cuota, cp.id_cuota
                              ROWS UNBOUNDED PRECEDING) AS acumulado
                FROM dbo.Cuota_Prestamo AS cp
                INNER JOIN dbo.Prestamo AS p ON p.id_prestamo = cp.id_prestamo
                WHERE p.id_empleado = @id_empleado
                  AND p.estado = 'Desembolsado'
                  AND p.fecha_desembolso <= @fecha_fin
                  AND cp.estado_cuota IN ('Pendiente', 'Parcial', 'Vencida')
                  AND cp.fecha_vencimiento <= @fecha_fin
                  AND cp.monto_pagado < cp.monto_cuota
            )
            SELECT @descuento_prestamo = COALESCE(SUM(
                CASE
                    WHEN @saldo_base <= acumulado - pendiente THEN 0
                    WHEN @saldo_base >= acumulado THEN pendiente
                    ELSE @saldo_base - (acumulado - pendiente)
                END
            ), 0)
            FROM Cuotas;

            SET @saldo_base = @saldo_base - @descuento_prestamo;

            -- Nunca se restan descuentos del subsidio ISSS por incapacidad.
            SET @salario_neto = @saldo_base
                              + @pago_horas_extra
                              + @pago_nocturnidad
                              + @bonificaciones
                              + @pago_incapacidad;

            INSERT INTO dbo.Detalle_Planilla (
                id_empleado, id_planilla,
                minutos_trabajados, salario_devengado,
                minutos_extra, pago_horas_extra,
                minutos_nocturnos, pago_nocturnidad,
                bonificaciones, retencion_renta,
                descuento_prestamo, descuento_anticipo,
                descuento_isss, descuento_afp,
                pago_incapacidad, salario_neto
            ) VALUES (
                @id_empleado, @id_planilla,
                @minutos_trabajados, @salario_devengado,
                @minutos_extra, @pago_horas_extra,
                @minutos_nocturnos, @pago_nocturnidad,
                @bonificaciones, @retencion_renta,
                @descuento_prestamo, @descuento_anticipo,
                @descuento_isss, @descuento_afp,
                @pago_incapacidad, @salario_neto
            );

            SET @i = @i + 1;
        END;

        UPDATE dbo.Planilla
        SET estado = 'Generada',
            fecha_generacion = SYSDATETIME()
        WHERE id_planilla = @id_planilla;

        COMMIT TRANSACTION;

        SELECT @id_planilla AS id_planilla,
               @total_empleados AS empleados_procesados,
               'Generada' AS estado;
    END TRY
    BEGIN CATCH
        IF XACT_STATE() <> 0
            ROLLBACK TRANSACTION;
        THROW;
    END CATCH;
END;
GO