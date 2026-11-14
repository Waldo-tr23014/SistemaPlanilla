
CREATE OR ALTER VIEW dbo.vw_DetallePlanillas
AS
SELECT
    -- Identificación
    d.id_planilla,
    d.id_empleado,
    e.nombre AS nombre_empleado,

    -- Información del periodo
    p.periodo,
    p.fecha_inicio,
    p.fecha_fin,
    p.estado AS estado_planilla,

    -- Minutos y salario
    d.minutos_trabajados,
    d.salario_devengado,

    -- Horas extraordinarias
    d.minutos_extra,
    d.pago_horas_extra,

    -- Nocturnidad
    d.minutos_nocturnos,
    d.pago_nocturnidad,

    -- Otros ingresos
    d.bonificaciones,
    d.pago_incapacidad,

    -- Descuentos
    d.retencion_renta,
    d.descuento_prestamo,
    d.descuento_anticipo,
    d.descuento_isss,
    d.descuento_afp,

    -- Salario final
    d.salario_neto

FROM dbo.Detalle_Planilla d

INNER JOIN dbo.Empleado e
    ON d.id_empleado = e.id_empleado

INNER JOIN dbo.Planilla p
    ON d.id_planilla = p.id_planilla;
GO
