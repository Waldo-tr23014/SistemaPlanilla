
CREATE OR ALTER PROCEDURE dbo.sp_pagar_planilla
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
    DECLARE @fecha_fin DATE;

    BEGIN TRY
        BEGIN TRANSACTION;

        -- Obtener los datos de la planilla
        SELECT
            @estado_actual = estado,
            @fecha_fin = fecha_fin
        FROM dbo.Planilla WITH (UPDLOCK, HOLDLOCK)
        WHERE id_planilla = @id_planilla;

        -- Validar existencia
        IF @estado_actual IS NULL
        BEGIN
            THROW 50003, 'La planilla no existe.', 1;
        END;

        -- Validar estado
        IF @estado_actual <> 'Generada'
        BEGIN
            THROW 50004, 'Solo se pueden pagar planillas generadas.', 1;
        END;

        -- Validar fecha de pago
        IF CAST(GETDATE() AS DATE) < @fecha_fin
        BEGIN
            THROW 50005, 'No se puede pagar antes de finalizar el periodo.', 1;
        END;

        -- Actualizar estado y fecha de pago
        UPDATE dbo.Planilla
        SET
            estado = 'Pagada',
            fecha_pago = CAST(GETDATE() AS DATE)
        WHERE id_planilla = @id_planilla;

        COMMIT TRANSACTION;

        PRINT 'Planilla pagada correctamente.';

    END TRY
    BEGIN CATCH
        IF @@TRANCOUNT > 0
            ROLLBACK TRANSACTION;

        THROW;
    END CATCH;
END;
GO
