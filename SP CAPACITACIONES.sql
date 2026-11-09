USE SistemaPlanilla;
GO

--Secuencia 
IF NOT EXISTS (SELECT 1 FROM sys.sequences WHERE name = 'seq_capacitacion')
    CREATE SEQUENCE seq_capacitacion START WITH 1 INCREMENT BY 1;
IF NOT EXISTS (SELECT 1 FROM sys.sequences WHERE name = 'seq_empleado_capacitacion')
    CREATE SEQUENCE seq_empleado_capacitacion START WITH 1 INCREMENT BY 1;
GO

CREATE OR ALTER PROCEDURE sp_Capacitacion_Registrar
    @nombre_capacitacion VARCHAR(150),
    @descripcion         VARCHAR(250) = NULL,
    @duracion            INT,
    @institucion         VARCHAR(150)
AS
BEGIN
    SET NOCOUNT ON;
    IF ISNULL(LTRIM(RTRIM(@nombre_capacitacion)), '') = ''
        THROW 50030, 'El nombre de la capacitación es obligatorio.', 1;
    IF ISNULL(LTRIM(RTRIM(@institucion)), '') = ''
        THROW 50031, 'La institución responsable es obligatoria.', 1;
    IF @duracion IS NULL OR @duracion <= 0
        THROW 50032, 'La duración (en meses) debe ser mayor que cero.', 1;
    IF EXISTS (SELECT 1 FROM Capacitacion WHERE nombre_capacitacion = @nombre_capacitacion)
        THROW 50033, 'Ya existe una capacitación con ese nombre.', 1;

    DECLARE @id VARCHAR(10) =
        'CP' + RIGHT('00000000' + CAST(NEXT VALUE FOR seq_capacitacion AS VARCHAR(8)), 8);

    INSERT INTO Capacitacion (id_capacitacion, nombre_capacitacion, descripcion, duracion, institucion)
    VALUES (@id, @nombre_capacitacion, @descripcion, @duracion, @institucion);

    SELECT @id AS id_capacitacion;
END
GO


CREATE OR ALTER PROCEDURE sp_Capacitacion_Modificar
    @id_capacitacion     VARCHAR(10),
    @nombre_capacitacion VARCHAR(150),
    @descripcion         VARCHAR(250) = NULL,
    @duracion            INT,
    @institucion         VARCHAR(150)
AS
BEGIN
    SET NOCOUNT ON;
    IF NOT EXISTS (SELECT 1 FROM Capacitacion WHERE id_capacitacion = @id_capacitacion)
        THROW 50034, 'La capacitación no existe.', 1;
    IF ISNULL(LTRIM(RTRIM(@nombre_capacitacion)), '') = ''
        THROW 50030, 'El nombre de la capacitación es obligatorio.', 1;
    IF ISNULL(LTRIM(RTRIM(@institucion)), '') = ''
        THROW 50031, 'La institución responsable es obligatoria.', 1;
    IF @duracion IS NULL OR @duracion <= 0
        THROW 50032, 'La duración (en meses) debe ser mayor que cero.', 1;
    IF EXISTS (SELECT 1 FROM Capacitacion
               WHERE nombre_capacitacion = @nombre_capacitacion
                 AND id_capacitacion <> @id_capacitacion)
        THROW 50033, 'Ya existe una capacitación con ese nombre.', 1;

    UPDATE Capacitacion
    SET nombre_capacitacion = @nombre_capacitacion, descripcion = @descripcion,
        duracion = @duracion, institucion = @institucion
    WHERE id_capacitacion = @id_capacitacion;
END
GO

CREATE OR ALTER PROCEDURE sp_Capacitacion_Consultar
    @busqueda VARCHAR(150) = NULL
AS
BEGIN
    SET NOCOUNT ON;
    SELECT c.id_capacitacion, c.nombre_capacitacion, c.descripcion, c.duracion, c.institucion,
           (SELECT COUNT(*) FROM EmpleadoCapacitacion ec
            WHERE ec.id_capacitacion = c.id_capacitacion) AS participantes
    FROM Capacitacion c
    WHERE ISNULL(@busqueda, '') = ''
       OR c.id_capacitacion = @busqueda
       OR c.nombre_capacitacion LIKE '%' + @busqueda + '%'
       OR c.institucion LIKE '%' + @busqueda + '%'
    ORDER BY c.nombre_capacitacion;
END
GO


CREATE OR ALTER PROCEDURE sp_Capacitacion_Obtener
    @id_capacitacion VARCHAR(10)
AS
BEGIN
    SET NOCOUNT ON;
    SELECT nombre_capacitacion, descripcion, duracion, institucion
    FROM Capacitacion WHERE id_capacitacion = @id_capacitacion;
END
GO



CREATE OR ALTER PROCEDURE sp_Capacitacion_Eliminar
    @id_capacitacion VARCHAR(10)
AS
BEGIN
    SET NOCOUNT ON;
    IF NOT EXISTS (SELECT 1 FROM Capacitacion WHERE id_capacitacion = @id_capacitacion)
        THROW 50034, 'La capacitación no existe.', 1;
    IF EXISTS (SELECT 1 FROM EmpleadoCapacitacion WHERE id_capacitacion = @id_capacitacion)
        THROW 50035, 'No se puede eliminar: la capacitación tiene empleados asociados.', 1;

    DELETE FROM Capacitacion WHERE id_capacitacion = @id_capacitacion;
END
GO


CREATE OR ALTER PROCEDURE sp_Capacitacion_Listar
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id_capacitacion, nombre_capacitacion FROM Capacitacion ORDER BY nombre_capacitacion;
END
GO


//////////////////////////////TABLA CAPACITACIONES EMPLEADOS////////////////////////////////////

CREATE OR ALTER PROCEDURE sp_Empleado_Buscar
    @busqueda VARCHAR(100) = NULL
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id_empleado, nombre FROM Empleado
    WHERE ISNULL(@busqueda, '') = ''
       OR id_empleado = @busqueda
       OR nombre LIKE '%' + @busqueda + '%'
    ORDER BY nombre;
END
GO



CREATE OR ALTER PROCEDURE sp_CapacitacionEmpleado_Asignar
    @id_capacitacion    VARCHAR(10),
    @id_empleado        VARCHAR(10),
    @fecha_comienzo     DATE,
    @fecha_finalizacion DATE = NULL,
    @calificacion       DECIMAL(5,2) = NULL,
    @resultado          VARCHAR(30) = NULL,
    @observaciones      VARCHAR(100) = NULL
AS
BEGIN
    SET NOCOUNT ON;
    SET @resultado = ISNULL(NULLIF(LTRIM(RTRIM(@resultado)), ''), 'En curso');

    IF NOT EXISTS (SELECT 1 FROM Capacitacion WHERE id_capacitacion = @id_capacitacion)
        THROW 50040, 'La capacitación no existe.', 1;
    IF NOT EXISTS (SELECT 1 FROM Empleado WHERE id_empleado = @id_empleado)
        THROW 50041, 'El empleado no existe.', 1;
    IF @fecha_comienzo IS NULL
        THROW 50042, 'La fecha de comienzo es obligatoria.', 1;
    IF @fecha_finalizacion IS NOT NULL AND @fecha_finalizacion < @fecha_comienzo
        THROW 50043, 'La fecha de finalización no puede ser anterior a la de comienzo.', 1;
    IF @calificacion IS NOT NULL AND (@calificacion < 0 OR @calificacion > 10)
        THROW 50044, 'La calificación debe estar entre 0 y 10.', 1;
    IF @resultado NOT IN ('Aprobado', 'Reprobado', 'En curso')
        THROW 50047, 'El resultado debe ser Aprobado, Reprobado o En curso.', 1;
    IF EXISTS (SELECT 1 FROM EmpleadoCapacitacion
               WHERE id_capacitacion = @id_capacitacion AND id_empleado = @id_empleado)
        THROW 50045, 'El empleado ya está asignado a esta capacitación.', 1;

    DECLARE @id VARCHAR(10) =
        'EC' + RIGHT('00000000' + CAST(NEXT VALUE FOR seq_empleado_capacitacion AS VARCHAR(8)), 8);

    INSERT INTO EmpleadoCapacitacion (id_empleado_capacitacion, id_capacitacion, id_empleado,
                                      fecha_comienzo, fecha_finalizacion,
                                      Calificacion, Resultado, Observaciones)
    VALUES (@id, @id_capacitacion, @id_empleado,
            @fecha_comienzo, @fecha_finalizacion,
            @calificacion, @resultado, @observaciones);

    SELECT @id AS id_empleado_capacitacion;
END
GO



CREATE OR ALTER PROCEDURE sp_CapacitacionEmpleado_Modificar
    @id_empleado_capacitacion VARCHAR(10),
    @fecha_comienzo           DATE,
    @fecha_finalizacion       DATE = NULL,
    @calificacion             DECIMAL(5,2) = NULL,
    @resultado                VARCHAR(30) = NULL,
    @observaciones            VARCHAR(100) = NULL
AS
BEGIN
    SET NOCOUNT ON;
    SET @resultado = ISNULL(NULLIF(LTRIM(RTRIM(@resultado)), ''), 'En curso');

    IF NOT EXISTS (SELECT 1 FROM EmpleadoCapacitacion
                   WHERE id_empleado_capacitacion = @id_empleado_capacitacion)
        THROW 50046, 'La asignación no existe.', 1;
    IF @fecha_comienzo IS NULL
        THROW 50042, 'La fecha de comienzo es obligatoria.', 1;
    IF @fecha_finalizacion IS NOT NULL AND @fecha_finalizacion < @fecha_comienzo
        THROW 50043, 'La fecha de finalización no puede ser anterior a la de comienzo.', 1;
    IF @calificacion IS NOT NULL AND (@calificacion < 0 OR @calificacion > 10)
        THROW 50044, 'La calificación debe estar entre 0 y 10.', 1;
    IF @resultado NOT IN ('Aprobado', 'Reprobado', 'En curso')
        THROW 50047, 'El resultado debe ser Aprobado, Reprobado o En curso.', 1;

    UPDATE EmpleadoCapacitacion
    SET fecha_comienzo = @fecha_comienzo, fecha_finalizacion = @fecha_finalizacion,
        Calificacion = @calificacion, Resultado = @resultado, Observaciones = @observaciones
    WHERE id_empleado_capacitacion = @id_empleado_capacitacion;
END
GO



CREATE OR ALTER PROCEDURE sp_CapacitacionEmpleado_PorCapacitacion
    @id_capacitacion VARCHAR(10)
AS
BEGIN
    SET NOCOUNT ON;
    SELECT ec.id_empleado_capacitacion, ec.id_empleado, e.nombre AS empleado,
           CAST(ec.fecha_comienzo AS DATE) AS fecha_comienzo,
           CAST(ec.fecha_finalizacion AS DATE) AS fecha_finalizacion,
           ec.Calificacion AS calificacion, ec.Resultado AS resultado,
           ec.Observaciones AS observaciones
    FROM EmpleadoCapacitacion ec
    JOIN Empleado e ON e.id_empleado = ec.id_empleado
    WHERE ec.id_capacitacion = @id_capacitacion
    ORDER BY e.nombre;
END
GO



CREATE OR ALTER PROCEDURE sp_CapacitacionEmpleado_Historial
    @id_empleado VARCHAR(10)
AS
BEGIN
    SET NOCOUNT ON;
    SELECT ec.id_empleado_capacitacion, c.nombre_capacitacion, c.institucion, c.duracion,
           CAST(ec.fecha_comienzo AS DATE) AS fecha_comienzo,
           CAST(ec.fecha_finalizacion AS DATE) AS fecha_finalizacion,
           ec.Calificacion AS calificacion, ec.Resultado AS resultado
    FROM EmpleadoCapacitacion ec
    JOIN Capacitacion c ON c.id_capacitacion = ec.id_capacitacion
    WHERE ec.id_empleado = @id_empleado
    ORDER BY ec.fecha_comienzo DESC;
END
GO


