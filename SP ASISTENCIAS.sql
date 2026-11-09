USE SistemaPlanilla;
GO

-- Secuencia para id_asistencia (AS00000001, AS00000002, ...)
IF NOT EXISTS (SELECT 1 FROM sys.sequences WHERE name = 'seq_asistencia')
    CREATE SEQUENCE seq_asistencia START WITH 1 INCREMENT BY 1;
GO

-- Ya no se usa
DROP PROCEDURE IF EXISTS sp_Asistencia_RegistrarSalida;
GO

-- 1. Registrar asistencia (jornada completa)
CREATE OR ALTER PROCEDURE sp_Asistencia_Registrar
    @id_empleado     VARCHAR(10),
    @id_tipo_jornada VARCHAR(10),
    @hora_entrada    DATETIME,
    @hora_salida     DATETIME,
    @observacion     VARCHAR(100) = NULL
AS
BEGIN
    SET NOCOUNT ON;

    IF NOT EXISTS (SELECT 1 FROM Empleado WHERE id_empleado = @id_empleado)
        THROW 50010, 'El empleado no existe.', 1;
    IF NOT EXISTS (SELECT 1 FROM TipoJornada WHERE id_tipo_jornada = @id_tipo_jornada)
        THROW 50011, 'El tipo de jornada no existe.', 1;
    IF @hora_entrada IS NULL OR @hora_salida IS NULL
        THROW 50012, 'La hora de entrada y la de salida son obligatorias.', 1;
    IF @hora_salida <= @hora_entrada
        THROW 50001, 'La hora de salida debe ser mayor que la de entrada.', 1;
    IF DATEDIFF(MINUTE, @hora_entrada, @hora_salida) > 720
        THROW 50006, 'La jornada no puede superar las 12 horas.', 1;

    IF EXISTS (SELECT 1 FROM Asistencia
               WHERE id_empleado = @id_empleado AND hora_entrada = @hora_entrada)
        THROW 50002, 'Ya existe un registro con esa entrada para el empleado.', 1;

    IF EXISTS (SELECT 1 FROM Asistencia
               WHERE id_empleado = @id_empleado
                 AND hora_entrada < @hora_salida
                 AND hora_salida  > @hora_entrada)
        THROW 50003, 'El intervalo se superpone con otro registro del empleado.', 1;

    DECLARE @id_asistencia VARCHAR(10) =
        'AS' + RIGHT('00000000' + CAST(NEXT VALUE FOR seq_asistencia AS VARCHAR(8)), 8);

    INSERT INTO Asistencia (id_asistencia, id_empleado, id_tipo_jornada,
                            hora_entrada, hora_salida, observacion)
    VALUES (@id_asistencia, @id_empleado, @id_tipo_jornada,
            @hora_entrada, @hora_salida, @observacion);

    SELECT @id_asistencia AS id_asistencia;
END
GO

-- 2. Modificar registro incorrecto (según permisos)
CREATE OR ALTER PROCEDURE sp_Asistencia_Modificar
    @id_asistencia   VARCHAR(10),
    @id_tipo_jornada VARCHAR(10),
    @hora_entrada    DATETIME,
    @hora_salida     DATETIME,
    @observacion     VARCHAR(100) = NULL,
    @tiene_permiso   BIT
AS
BEGIN
    SET NOCOUNT ON;
    IF @tiene_permiso = 0
        THROW 50005, 'No tiene permisos para modificar asistencias.', 1;

    DECLARE @id_empleado VARCHAR(10);
    SELECT @id_empleado = id_empleado FROM Asistencia WHERE id_asistencia = @id_asistencia;

    IF @id_empleado IS NULL
        THROW 50004, 'El registro de asistencia no existe.', 1;
    IF NOT EXISTS (SELECT 1 FROM TipoJornada WHERE id_tipo_jornada = @id_tipo_jornada)
        THROW 50011, 'El tipo de jornada no existe.', 1;
    IF @hora_entrada IS NULL OR @hora_salida IS NULL
        THROW 50012, 'La hora de entrada y la de salida son obligatorias.', 1;
    IF @hora_salida <= @hora_entrada
        THROW 50001, 'La hora de salida debe ser mayor que la de entrada.', 1;
    IF DATEDIFF(MINUTE, @hora_entrada, @hora_salida) > 720
        THROW 50006, 'La jornada no puede superar las 12 horas.', 1;

    IF EXISTS (SELECT 1 FROM Asistencia
               WHERE id_empleado = @id_empleado
                 AND id_asistencia <> @id_asistencia
                 AND hora_entrada < @hora_salida
                 AND hora_salida  > @hora_entrada)
        THROW 50003, 'El intervalo se superpone con otro registro del empleado.', 1;

    UPDATE Asistencia
    SET id_tipo_jornada = @id_tipo_jornada, hora_entrada = @hora_entrada,
        hora_salida = @hora_salida, observacion = @observacion
    WHERE id_asistencia = @id_asistencia;
END
GO

-- 3. Obtener un registro (para cargar el diálogo de modificar)
CREATE OR ALTER PROCEDURE sp_Asistencia_Obtener
    @id_asistencia VARCHAR(10)
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id_empleado, id_tipo_jornada, hora_entrada, hora_salida, observacion
    FROM Asistencia WHERE id_asistencia = @id_asistencia;
END
GO

-- 4. Consultar por empleado (nombre o ID) y rango de fechas
CREATE OR ALTER PROCEDURE sp_Asistencia_Consultar
    @busqueda     VARCHAR(100) = NULL,
    @fecha_inicio DATE,
    @fecha_fin    DATE
AS
BEGIN
    SET NOCOUNT ON;
    SELECT a.id_asistencia, a.id_empleado, e.nombre AS empleado,
           tj.nombre_jornada, a.hora_entrada, a.hora_salida,
           CAST(DATEDIFF(MINUTE, a.hora_entrada, a.hora_salida) / 60.0 AS DECIMAL(6,2)) AS horas
    FROM Asistencia a
    JOIN Empleado e     ON e.id_empleado = a.id_empleado
    JOIN TipoJornada tj ON tj.id_tipo_jornada = a.id_tipo_jornada
    WHERE a.hora_entrada >= @fecha_inicio
      AND a.hora_entrada <  DATEADD(DAY, 1, @fecha_fin)
      AND (ISNULL(@busqueda,'') = ''
           OR a.id_empleado = @busqueda
           OR e.nombre LIKE '%' + @busqueda + '%')
    ORDER BY a.hora_entrada DESC;
END
GO

-- 5. Horas registradas para planillas
CREATE OR ALTER PROCEDURE sp_Asistencia_HorasPlanilla
    @fecha_inicio DATE,
    @fecha_fin    DATE,
    @id_empleado  VARCHAR(10) = NULL
AS
BEGIN
    SET NOCOUNT ON;
    SELECT a.id_empleado, e.nombre,
           CAST(SUM(DATEDIFF(MINUTE, a.hora_entrada, a.hora_salida)) / 60.0 AS DECIMAL(8,2)) AS total_horas,
           COUNT(*) AS jornadas
    FROM Asistencia a
    JOIN Empleado e ON e.id_empleado = a.id_empleado
    WHERE a.hora_entrada >= @fecha_inicio
      AND a.hora_entrada <  DATEADD(DAY, 1, @fecha_fin)
      AND (@id_empleado IS NULL OR a.id_empleado = @id_empleado)
    GROUP BY a.id_empleado, e.nombre
    ORDER BY e.nombre;
END
GO

-- 6. Listas para los combos
CREATE OR ALTER PROCEDURE sp_Empleado_Listar
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id_empleado, nombre FROM Empleado ORDER BY nombre;
END
GO

CREATE OR ALTER PROCEDURE sp_TipoJornada_Listar
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id_tipo_jornada, nombre_jornada FROM TipoJornada ORDER BY nombre_jornada;
END
GO

