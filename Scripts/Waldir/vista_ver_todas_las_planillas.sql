
CREATE OR ALTER VIEW dbo.vw_ResumenPlanillas
AS
SELECT
    p.id_planilla,
    p.fecha_inicio,
    p.fecha_fin,
    p.periodo,
    p.fecha_generacion,
    p.fecha_pago,
    p.estado,
    COUNT(d.id_empleado) AS total_empleados,
    COALESCE(SUM(d.salario_neto), 0) AS total_planilla
FROM dbo.Planilla p
LEFT JOIN dbo.Detalle_Planilla d
    ON p.id_planilla = d.id_planilla
GROUP BY
    p.id_planilla,
    p.fecha_inicio,
    p.fecha_fin,
    p.periodo,
    p.fecha_generacion,
    p.fecha_pago,
    p.estado;
GO
