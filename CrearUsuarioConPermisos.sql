
--Primera ejecucion
USE master;
GO

CREATE LOGIN planilla_app
WITH PASSWORD = 'andersito07!';
GO

USE SistemaPlanilla;
GO

CREATE USER planilla_app
FOR LOGIN planilla_app;

GO

--Segunda Ejecucion
USE SistemaPlanilla;
GO

GRANT SELECT, INSERT, UPDATE, DELETE
TO planilla_app;
GO

--Tercera Ejecucion
GRANT EXECUTE TO planilla_app;
GO

-- Verificar que el usuario exista
USE master;
GO

SELECT
    name,
    is_disabled
FROM sys.sql_logins
WHERE name = 'planilla_app';