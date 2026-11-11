/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package controllers;
/**
 *
 * @author ander
 */


import java.time.LocalDate;
import dao.BitacoraDAO;
import java.sql.SQLException;
import java.util.List;
import models.Usuario;

// Agrega aquí los imports de Usuario y SesionUsuario
// que ya utilizas en SuspensionController.

public class BitacoraController {

    private final BitacoraDAO bitacoraDAO = new BitacoraDAO();

   
public List<String[]> listarBitacora(String textoBusqueda)
        throws SQLException {

    return listarBitacora(
            textoBusqueda,
            null,
            null,
            null,
            null
    );
}

public List<String[]> listarBitacora(
        String textoBusqueda,
        String usuarioFiltro,
        String accionFiltro,
        LocalDate fechaInicio,
        LocalDate fechaFin) throws SQLException {

    // Verificar sesión activa
    Usuario usuarioActual = SesionUsuario.getUsuarioActual();

    if (usuarioActual == null) {
        throw new SecurityException(
                "No existe una sesión activa."
        );
    }

    // Verificar permiso
    if (!SesionUsuario.tienePermiso("CONSULTAR_BITACORA")) {
        throw new SecurityException(
                "No tiene permiso para consultar la bitácora."
        );
    }

    // Validar búsqueda
    if (textoBusqueda == null) {
        textoBusqueda = "";
    }

    textoBusqueda = textoBusqueda.trim();

    if (textoBusqueda.length() > 100) {
        throw new IllegalArgumentException(
                "El texto de búsqueda no puede superar los 100 caracteres."
        );
    }

    // Validar rango de fechas
    if (fechaInicio != null
            && fechaFin != null
            && fechaFin.isBefore(fechaInicio)) {

        throw new IllegalArgumentException(
                "La fecha final no puede ser anterior "
                + "a la fecha inicial."
        );
    }

    // Enviar filtros al DAO
    return bitacoraDAO.listarBitacora(
            usuarioActual.getIdUsuario(),
            textoBusqueda,
            usuarioFiltro,
            accionFiltro,
            fechaInicio,
            fechaFin
    );
}


public String registrarBitacora(
        String accion,
        String objetoAfectado,
        String idRegistroAfectado,
        String resultado,
        String descripcion,
        String datosAnteriores,
        String datosNuevos) throws SQLException {

    // Obtener el usuario de la sesión actual
    Usuario usuarioActual = SesionUsuario.getUsuarioActual();

    if (usuarioActual == null) {
        throw new SecurityException(
                "No existe una sesión activa."
        );
    }

    // Validar que exista una acción
    if (accion == null || accion.isBlank()) {
        throw new IllegalArgumentException(
                "La acción es obligatoria."
        );
    }

    // Convertir las acciones del sistema a las permitidas
    // por la base de datos: INSERT, UPDATE y DELETE
    String accionNormalizada =
            accion.trim().toUpperCase(java.util.Locale.ROOT);

    String accionBD;

    switch (accionNormalizada) {

        case "REGISTRAR":
        case "INSERT":
            accionBD = "INSERT";
            break;

        case "MODIFICAR":
        case "ASIGNAR":
        case "ACTIVAR":
        case "DESACTIVAR":
        case "RESTABLECER":
        case "REINICIAR":
        case "UPDATE":
            accionBD = "UPDATE";
            break;

        case "ELIMINAR":
        case "DELETE":
            accionBD = "DELETE";
            break;

        default:
            throw new IllegalArgumentException(
                    "Acción de Bitácora no reconocida: "
                    + accionNormalizada
            );
    }

    // Validar objeto afectado
    if (objetoAfectado == null
            || objetoAfectado.isBlank()
            || objetoAfectado.length() > 100) {

        throw new IllegalArgumentException(
                "El objeto afectado es obligatorio "
                + "y no puede superar 100 caracteres."
        );
    }

    // Validar resultado
    if (resultado == null
            || resultado.isBlank()
            || resultado.length() > 20) {

        throw new IllegalArgumentException(
                "El resultado debe contener entre 1 y 20 caracteres."
        );
    }

    // Validar identificador del registro afectado
    if (idRegistroAfectado != null
            && idRegistroAfectado.length() > 50) {

        throw new IllegalArgumentException(
                "El identificador del registro es demasiado largo."
        );
    }

    // Validar descripción
    if (descripcion != null
            && descripcion.length() > 500) {

        throw new IllegalArgumentException(
                "La descripción no puede superar 500 caracteres."
        );
    }

    // Registrar la actividad usando la acción compatible
    // con la restricción CK_BITACORA_ACCION
    return bitacoraDAO.registrarBitacora(
            usuarioActual.getIdUsuario(),
            accionBD,
            objetoAfectado.trim(),
            idRegistroAfectado,
            resultado.trim(),
            descripcion,
            datosAnteriores,
            datosNuevos
    );
}


}
