
CREATE OR ALTER PROCEDURE dbo.sp_anular_planilla
	@id_usuario  VARCHAR(10),
	@id_rol      VARCHAR(10),
    @id_planilla VARCHAR(10)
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
	
    DECLARE @estado_actual VARCHAR(30);

    BEGIN TRY
        BEGIN TRANSACTION;

        -- Obtener el estado actual
        SELECT @estado_actual = estado
        FROM dbo.Planilla WITH (UPDLOCK, HOLDLOCK)
        WHERE id_planilla = @id_planilla;

        -- Validar existencia
        IF @estado_actual IS NULL
        BEGIN
            THROW 50001, 'La planilla no existe.', 1;
        END;

        -- Validar que pueda anularse
        IF @estado_actual IN ('Pagada', 'Anulada')
        BEGIN
            THROW 50002, 'No se puede anular una planilla pagada o anulada.', 1;
        END;

        -- Actualizar estado
        UPDATE dbo.Planilla
        SET estado = 'Anulada'
        WHERE id_planilla = @id_planilla;

        COMMIT TRANSACTION;

        PRINT 'Planilla anulada correctamente.';

    END TRY
    BEGIN CATCH
        IF @@TRANCOUNT > 0
            ROLLBACK TRANSACTION;

        THROW;
    END CATCH;
END;
GO
