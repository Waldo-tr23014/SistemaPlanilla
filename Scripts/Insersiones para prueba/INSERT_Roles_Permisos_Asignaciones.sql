Use SistemaPlanilla;

INSERT INTO Roles (id_rol, nombre_rol, descripcion)
VALUES
('ROL000001', 'Administrador del Sistema',
 'Administra usuarios, roles, permisos y consulta la bitácora'),

('ROL000002', 'Operativo de RRHH',
 'Gestiona empleados, contratos, suspensiones, asistencias y capacitaciones'),

('ROL000003', 'Administrador de Nómina',
 'Gestiona planillas, préstamos, anticipos y parámetros de nómina');


--Permisos para el mpodulo de Usuarios
INSERT INTO Permisos
    (id_permiso, nombre_permiso, descripcion)
VALUES
('PER000001', 'CONSULTAR_USUARIOS',
 'Permite visualizar los usuarios registrados'),

('PER000002', 'REGISTRAR_USUARIO',
 'Permite registrar nuevos usuarios'),

('PER000003', 'MODIFICAR_USUARIO',
 'Permite modificar los datos de un usuario'),

('PER000004', 'CAMBIAR_ESTADO_USUARIO',
 'Permite activar o desactivar usuarios'),

('PER000005', 'RESTABLECER_CONTRASENA',
 'Permite restablecer la contraseña de un usuario');





 INSERT INTO Permisos
    (id_permiso, nombre_permiso, descripcion)
VALUES
('PER000006', 'CONSULTAR_ROLES',
 'Permite visualizar los roles registrados'),

('PER000007', 'REGISTRAR_ROL',
 'Permite registrar nuevos roles'),

('PER000008', 'MODIFICAR_ROL',
 'Permite modificar los datos de un rol'),

('PER000009', 'ASIGNAR_PERMISOS',
 'Permite asignar y retirar permisos de los roles'),

('PER000010', 'CONSULTAR_PERMISOS',
 'Permite visualizar los permisos disponibles'),

('PER000011', 'CONSULTAR_BITACORA',
 'Permite consultar los registros de la bitácora');
  --Permisos y contratos

 INSERT INTO Permisos
    (id_permiso, nombre_permiso, descripcion)
VALUES
('PER000012', 'CONSULTAR_CONTRATOS',
 'Permite consultar los contratos registrados'),

('PER000013', 'REGISTRAR_CONTRATO',
 'Permite registrar nuevos contratos'),

('PER000014', 'MODIFICAR_CONTRATO',
 'Permite modificar los datos de un contrato'),

('PER000015', 'CONSULTAR_SUSPENSIONES',
 'Permite consultar las suspensiones de contratos'),

('PER000016', 'REGISTRAR_SUSPENSION',
 'Permite registrar nuevas suspensiones'),

('PER000017', 'MODIFICAR_SUSPENSION',
 'Permite modificar las suspensiones registradas');
 select * from permisos;


 INSERT INTO Permisos
    (id_permiso, nombre_permiso, descripcion)
VALUES
('PER000018', 'CONSULTAR_EMPLEADOS',
 'Permite consultar los empleados registrados'),

('PER000019', 'REGISTRAR_EMPLEADO',
 'Permite registrar nuevos empleados'),

('PER000020', 'MODIFICAR_EMPLEADO',
 'Permite modificar los datos de los empleados'),

('PER000021', 'CONSULTAR_ASISTENCIAS',
 'Permite consultar los registros de asistencia'),

('PER000022', 'REGISTRAR_ASISTENCIA',
 'Permite registrar asistencias de empleados'),

('PER000023', 'MODIFICAR_ASISTENCIA',
 'Permite modificar registros de asistencia'),

('PER000024', 'CONSULTAR_CAPACITACIONES',
 'Permite consultar las capacitaciones'),

('PER000025', 'REGISTRAR_CAPACITACION',
 'Permite registrar nuevas capacitaciones'),

('PER000026', 'MODIFICAR_CAPACITACION',
 'Permite modificar capacitaciones existentes');

 -- 
 INSERT INTO Permisos
    (id_permiso, nombre_permiso, descripcion)
VALUES
('PER000027', 'CONSULTAR_CARGOS',
 'Permite consultar los cargos registrados'),

('PER000028', 'ADMINISTRAR_CARGOS',
 'Permite registrar y modificar cargos'),

('PER000029', 'CONSULTAR_DEPARTAMENTOS',
 'Permite consultar los departamentos'),

('PER000030', 'ADMINISTRAR_DEPARTAMENTOS',
 'Permite registrar y modificar departamentos'),

('PER000031', 'CONSULTAR_TIPOS_JORNADA',
 'Permite consultar los tipos de jornada'),

('PER000032', 'ADMINISTRAR_TIPOS_JORNADA',
 'Permite registrar y modificar tipos de jornada'),

('PER000033', 'CONSULTAR_TIPOS_SUSPENSION',
 'Permite consultar los tipos de suspensión'),

('PER000034', 'ADMINISTRAR_TIPOS_SUSPENSION',
 'Permite registrar y modificar tipos de suspensión');

 --Permisos administrador de planillas

 INSERT INTO Permisos
    (id_permiso, nombre_permiso, descripcion)
VALUES
('PER000035', 'CONSULTAR_PLANILLAS',
 'Permite consultar las planillas registradas'),

('PER000036', 'PROCESAR_PLANILLAS',
 'Permite generar y procesar planillas'),

('PER000037', 'CONSULTAR_PRESTAMOS',
 'Permite consultar los préstamos de empleados'),

('PER000038', 'ADMINISTRAR_PRESTAMOS',
 'Permite registrar y gestionar préstamos'),

('PER000039', 'CONSULTAR_ANTICIPOS',
 'Permite consultar los anticipos de empleados'),

('PER000040', 'ADMINISTRAR_ANTICIPOS',
 'Permite registrar y gestionar anticipos'),

('PER000041', 'CONSULTAR_REPORTES_NOMINA',
 'Permite consultar los reportes de nómina'),

('PER000042', 'CONSULTAR_TASAS_COTIZACION',
 'Permite consultar las tasas de cotización'),

('PER000043', 'ADMINISTRAR_TASAS_COTIZACION',
 'Permite registrar y modificar tasas de cotización'),

('PER000044', 'CONSULTAR_TRAMOS_RENTA',
 'Permite consultar los tramos de renta'),

('PER000045', 'ADMINISTRAR_TRAMOS_RENTA',
 'Permite registrar y modificar tramos de renta');




 --Asignando permisos a roles_
 INSERT INTO rolpermiso (id_permiso, id_rol)
SELECT id_permiso, 'ROL000001'
FROM Permisos
WHERE id_permiso IN (
    'PER000001',
    'PER000002',
    'PER000003',
    'PER000004',
    'PER000005',
    'PER000006',
    'PER000007',
    'PER000008',
    'PER000009',
    'PER000010',
    'PER000011'
);

INSERT INTO rolpermiso (id_permiso, id_rol)
SELECT id_permiso, 'ROL000002'
FROM Permisos
WHERE id_permiso IN (
    -- Contratos y suspensiones
    'PER000012',
    'PER000013',
    'PER000014',
    'PER000015',
    'PER000016',
    'PER000017',

    -- Empleados
    'PER000018',
    'PER000019',
    'PER000020',

    -- Asistencias
    'PER000021',
    'PER000022',
    'PER000023',

    -- Capacitaciones
    'PER000024',
    'PER000025',
    'PER000026',

    -- Cargos
    'PER000027',
    'PER000028',

    -- Departamentos
    'PER000029',
    'PER000030',

    -- Tipos de jornada
    'PER000031',
    'PER000032',

    -- Tipos de suspensión
    'PER000033',
    'PER000034'
);

SELECT
    r.nombre_rol,
    p.id_permiso,
    p.nombre_permiso
FROM rolpermiso rp
INNER JOIN Roles r
    ON rp.id_rol = r.id_rol
INNER JOIN Permisos p
    ON rp.id_permiso = p.id_permiso
WHERE r.id_rol = 'ROL000002'
ORDER BY p.id_permiso;


--Administrador de nómina
INSERT INTO rolpermiso (id_permiso, id_rol)
SELECT id_permiso, 'ROL000003'
FROM Permisos
WHERE id_permiso IN (
    -- Consultas de Recursos Humanos
    'PER000012', -- Consultar contratos
    'PER000015', -- Consultar suspensiones
    'PER000018', -- Consultar empleados
    'PER000021', -- Consultar asistencias

    -- Planillas
    'PER000035', -- Consultar planillas
    'PER000036', -- Procesar planillas

    -- Préstamos
    'PER000037', -- Consultar préstamos
    'PER000038', -- Administrar préstamos

    -- Anticipos
    'PER000039', -- Consultar anticipos
    'PER000040', -- Administrar anticipos

    -- Reportes
    'PER000041', -- Consultar reportes de nómina

    -- Tasas de cotización
    'PER000042', -- Consultar tasas
    'PER000043', -- Administrar tasas

    -- Tramos de renta
    'PER000044', -- Consultar tramos
    'PER000045'  -- Administrar tramos
);
SELECT
    r.nombre_rol,
    p.id_permiso,
    p.nombre_permiso
FROM rolpermiso rp
INNER JOIN Roles r
    ON rp.id_rol = r.id_rol
INNER JOIN Permisos p
    ON rp.id_permiso = p.id_permiso
WHERE r.id_rol = 'ROL000003'
ORDER BY p.id_permiso;



SELECT
    r.id_rol,
    r.nombre_rol,
    COUNT(rp.id_permiso) AS total_permisos
FROM Roles r
LEFT JOIN rolpermiso rp
    ON r.id_rol = rp.id_rol
GROUP BY
    r.id_rol,
    r.nombre_rol
ORDER BY r.id_rol;

Use sistemaPlanilla;
SELECT
    name AS nombre_usuario,
    type_desc AS tipo_usuario
FROM sys.database_principals
WHERE name = 'planilla_app';





USE SistemaPlanilla;
GO

-- Total de empleados registrados
SELECT COUNT(*) AS TotalEmpleados
FROM dbo.Empleado;

-- Contratos activos y vigentes a la fecha actual
SELECT COUNT(*) AS TotalContratosActivos
FROM dbo.Contrato
WHERE estado_contrato = 'Activo'
  AND fecha_inicio < DATEADD(DAY, 1, CAST(GETDATE() AS DATE))
  AND (
      fecha_fin IS NULL
      OR fecha_fin >= CAST(GETDATE() AS DATE)
  );

-- Total de asistencias registradas
SELECT COUNT(*) AS TotalAsistencias
FROM dbo.Asistencia;

-- Estados disponibles de las planillas
SELECT
    estado,
    COUNT(*) AS Cantidad
FROM dbo.Planilla
GROUP BY estado;

--creadno usuario
INSERT INTO Usuarios (
    id_usuario,
    id_rol,
    nombre_usuario,
    contrasena_hash,
    estado
)
VALUES (
    'USR000001',
    'ROL000001',
    'admin',
    '$2a$12$tRrKcjkuCcR52Sf.m/tIo.jH2W1tLerNpbAUoRfwptnMfERlxpJWi',
    1
);
