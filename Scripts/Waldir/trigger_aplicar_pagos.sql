
CREATE OR ALTER TRIGGER dbo.trg_pagar_planilla
ON dbo.Planilla
AFTER UPDATE
AS
BEGIN
    SET NOCOUNT ON;
    SET XACT_ABORT ON;

    DECLARE
        @id_planilla VARCHAR(10),
        @fecha_fin DATE,
        @fecha_pago DATE;

    -- Ejecutar solamente si se actualiza el estado
    IF NOT UPDATE(estado)
        RETURN;

    -- Impedir revertir una planilla pagada
    IF EXISTS (
        SELECT 1
        FROM inserted i
        INNER JOIN deleted d
            ON i.id_planilla = d.id_planilla
        WHERE d.estado = 'Pagada'
          AND i.estado <> 'Pagada'
    )
    BEGIN
        THROW 51001,
            'No se puede revertir una planilla pagada.', 1;
    END;

    -- Solo Generada puede cambiar a Pagada
    IF EXISTS (
        SELECT 1
        FROM inserted i
        INNER JOIN deleted d
            ON i.id_planilla = d.id_planilla
        WHERE i.estado = 'Pagada'
          AND d.estado NOT IN ('Generada', 'Pagada')
    )
    BEGIN
        THROW 51002,
            'Solo se pueden pagar planillas generadas.', 1;
    END;

    -- Si no hubo una nueva planilla pagada, terminar
    IF NOT EXISTS (
        SELECT 1
        FROM inserted i
        INNER JOIN deleted d
            ON i.id_planilla = d.id_planilla
        WHERE i.estado = 'Pagada'
          AND d.estado = 'Generada'
    )
        RETURN;

    -- Evitar procesar varias planillas en un solo UPDATE
    IF (
        SELECT COUNT(*)
        FROM inserted i
        INNER JOIN deleted d
            ON i.id_planilla = d.id_planilla
        WHERE i.estado = 'Pagada'
          AND d.estado = 'Generada'
    ) > 1
    BEGIN
        THROW 51003,
            'Pague una planilla a la vez.', 1;
    END;

    -- Obtener la planilla seleccionada
    SELECT
        @id_planilla = i.id_planilla,
        @fecha_fin = i.fecha_fin,
        @fecha_pago = i.fecha_pago
    FROM inserted i
    INNER JOIN deleted d
        ON i.id_planilla = d.id_planilla
    WHERE i.estado = 'Pagada'
      AND d.estado = 'Generada';

    -- Validar fecha de pago
    IF @fecha_pago IS NULL OR @fecha_pago < @fecha_fin
    BEGIN
        THROW 51004,
            'La fecha de pago es invalida.', 1;
    END;

    -- Validar que exista al menos un detalle
    IF NOT EXISTS (
        SELECT 1
        FROM dbo.Detalle_Planilla
        WHERE id_planilla = @id_planilla
    )
    BEGIN
        THROW 51005,
            'La planilla no contiene empleados.', 1;
    END;

    --  1. VALIDAR LOS ANTICIPOS

    -- La suma de anticipos aprobados debe coincidir
    -- con el descuento registrado en cada detalle.

    IF EXISTS (
        SELECT 1
        FROM dbo.Detalle_Planilla dp
        OUTER APPLY (
            SELECT SUM(a.monto) AS total_anticipo
            FROM dbo.Anticipo a WITH (UPDLOCK, HOLDLOCK)
            WHERE a.id_empleado = dp.id_empleado
              AND a.estado = 'Aprobado'
              AND a.fecha_solicitud <= @fecha_fin
        ) ant
        WHERE dp.id_planilla = @id_planilla
          AND dp.descuento_anticipo <>
              ISNULL(ant.total_anticipo, 0)
    )
    BEGIN
        THROW 51006,
            'Los anticipos no coinciden con la planilla.', 1;
    END;

    --2. CALCULAR LOS ABONOS A PRESTAMOS

    CREATE TABLE #Abonos (
        id_cuota VARCHAR(10) PRIMARY KEY,
        id_prestamo VARCHAR(10) NOT NULL,
        id_empleado VARCHAR(10) NOT NULL,
        monto_aplicar DECIMAL(10,2) NOT NULL
    );

    ;WITH CuotasElegibles AS (
        SELECT
            cp.id_cuota,
            cp.id_prestamo,
            p.id_empleado,
            cp.fecha_vencimiento,
            cp.numero_cuota,
            CAST(
                cp.monto_cuota - cp.monto_pagado
                AS DECIMAL(10,2)
            ) AS saldo_pendiente,
            dp.descuento_prestamo
        FROM dbo.Detalle_Planilla dp
        INNER JOIN dbo.Prestamo p WITH (UPDLOCK, HOLDLOCK)
            ON p.id_empleado = dp.id_empleado
        INNER JOIN dbo.Cuota_Prestamo cp WITH (UPDLOCK, HOLDLOCK)
            ON cp.id_prestamo = p.id_prestamo
        WHERE dp.id_planilla = @id_planilla
          AND p.estado = 'Desembolsado'
          AND p.fecha_desembolso <= @fecha_fin
          AND cp.estado_cuota IN (
              'Pendiente', 'Parcial', 'Vencida'
          )
          AND cp.fecha_vencimiento <= @fecha_fin
          AND cp.monto_pagado < cp.monto_cuota
    ),
    CuotasAcumuladas AS (
        SELECT
            *,
            SUM(saldo_pendiente) OVER (
                PARTITION BY id_empleado
                ORDER BY
                    fecha_vencimiento,
                    numero_cuota,
                    id_cuota
                ROWS UNBOUNDED PRECEDING
            ) AS acumulado
        FROM CuotasElegibles
    )
    INSERT INTO #Abonos (
        id_cuota,
        id_prestamo,
        id_empleado,
        monto_aplicar
    )
    SELECT
        c.id_cuota,
        c.id_prestamo,
        c.id_empleado,
        x.monto_aplicar
    FROM CuotasAcumuladas c
    CROSS APPLY (
        SELECT CAST(
            CASE
                WHEN c.descuento_prestamo <=
                     c.acumulado - c.saldo_pendiente
                    THEN 0

                WHEN c.descuento_prestamo >= c.acumulado
                    THEN c.saldo_pendiente

                ELSE c.descuento_prestamo -
                     (c.acumulado - c.saldo_pendiente)
            END
            AS DECIMAL(10,2)
        ) AS monto_aplicar
    ) x
    WHERE x.monto_aplicar > 0;

    -- 3. VALIDAR LOS ABONOS CALCULADOS

    IF EXISTS (
        SELECT 1
        FROM dbo.Detalle_Planilla dp
        OUTER APPLY (
            SELECT SUM(a.monto_aplicar) AS total_abonos
            FROM #Abonos a
            WHERE a.id_empleado = dp.id_empleado
        ) ab
        WHERE dp.id_planilla = @id_planilla
          AND dp.descuento_prestamo <>
              ISNULL(ab.total_abonos, 0)
    )
    BEGIN
        THROW 51007,
            'Los abonos no coinciden con los descuentos.', 1;
    END;

    -- 4. PAGAR LAS CUOTAS

    UPDATE cp
    SET
        monto_pagado = cp.monto_pagado + a.monto_aplicar,

        estado_cuota =
            CASE
                WHEN cp.monto_pagado + a.monto_aplicar
                     = cp.monto_cuota
                    THEN 'Pagada'
                ELSE 'Parcial'
            END,

        fecha_pago =
            CASE
                WHEN cp.monto_pagado + a.monto_aplicar
                     = cp.monto_cuota
                    THEN @fecha_pago
                ELSE cp.fecha_pago
            END
    FROM dbo.Cuota_Prestamo cp
    INNER JOIN #Abonos a
        ON a.id_cuota = cp.id_cuota;

    -- 5. FINALIZAR PRESTAMOS CANCELADOS

    UPDATE p
    SET estado = 'Pagado'
    FROM dbo.Prestamo p
    WHERE p.estado = 'Desembolsado'

      AND EXISTS (
          SELECT 1
          FROM #Abonos a
          WHERE a.id_prestamo = p.id_prestamo
      )

      AND NOT EXISTS (
          SELECT 1
          FROM dbo.Cuota_Prestamo cp
          WHERE cp.id_prestamo = p.id_prestamo
            AND (
                cp.monto_pagado <> cp.monto_cuota
                OR cp.estado_cuota <> 'Pagada'
            )
      );

    -- 6. DESCONTAR ANTICIPOS

    UPDATE a
    SET estado = 'Descontado'
    FROM dbo.Anticipo a
    INNER JOIN dbo.Detalle_Planilla dp
        ON dp.id_empleado = a.id_empleado
    WHERE dp.id_planilla = @id_planilla
      AND a.estado = 'Aprobado'
      AND a.fecha_solicitud <= @fecha_fin;

END;
GO
