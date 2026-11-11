/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;
import dao.SuspensionDAO;
import java.sql.SQLException;
import java.util.List;
import models.Usuario;
import java.time.LocalDate;

/**
 *
 * @author ander
 */
public class SuspensionController {
    private final SuspensionDAO suspensionDAO =
            new SuspensionDAO();

    public List<String[]> listarSuspensiones()
            throws SQLException {

        // Verificar que exista una sesión activa
        Usuario usuarioActual =
                SesionUsuario.getUsuarioActual();

        if (usuarioActual == null) {
            throw new SecurityException(
                    "No existe una sesión activa."
            );
        }

        // Verificar el permiso para consultar suspensiones
        if (!SesionUsuario.tienePermiso("CONSULTAR_SUSPENSIONES")) {
            throw new SecurityException(
                    "No tiene permiso para consultar suspensiones."
            );
        }

        // Obtener los registros desde SQL Server
        suspensionDAO.sincronizarEstadosSuspension();
        return suspensionDAO.listarSuspensiones(
                usuarioActual.getIdUsuario()
        );
    }
    
public String registrarSuspension(
        String idContrato,
        String idTipoSuspension,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        String observaciones) throws SQLException {

    // Verificar sesión activa
    Usuario usuarioActual = SesionUsuario.getUsuarioActual();

    if (usuarioActual == null) {
        throw new SecurityException(
                "No existe una sesión activa."
        );
    }

    // Verificar permiso
    if (!SesionUsuario.tienePermiso("REGISTRAR_SUSPENSION")) {
        throw new SecurityException(
                "No tiene permiso para registrar suspensiones."
        );
    }

    // Validar contrato seleccionado
    if (idContrato == null || idContrato.trim().isEmpty()) {
        throw new IllegalArgumentException(
                "Debe seleccionar un contrato."
        );
    }

    // Validar tipo de suspensión
    if (idTipoSuspension == null
            || idTipoSuspension.trim().isEmpty()) {
        throw new IllegalArgumentException(
                "Debe seleccionar un tipo de suspensión."
        );
    }

    // Validar fecha de inicio
    if (fechaInicio == null) {
        throw new IllegalArgumentException(
                "Debe indicar la fecha de inicio."
        );
    }

    // Validar fecha de finalización, si existe
    if (fechaFin != null && fechaFin.isBefore(fechaInicio)) {
        throw new IllegalArgumentException(
                "La fecha de finalización no puede ser "
                + "anterior a la fecha de inicio."
        );
    }

    // Validar observaciones
    if (observaciones != null
            && observaciones.trim().length() > 100) {
        throw new IllegalArgumentException(
                "Las observaciones no pueden superar "
                + "los 100 caracteres."
        );
    }

    // Registrar mediante el DAO
    return suspensionDAO.registrarSuspension(
            usuarioActual.getIdUsuario(),
            idContrato.trim(),
            idTipoSuspension.trim(),
            fechaInicio,
            fechaFin,
            observaciones
    );
}

public List<String[]> listarTiposSuspension()
        throws SQLException {

    // Verificar que exista una sesión activa
    Usuario usuarioActual = SesionUsuario.getUsuarioActual();

    if (usuarioActual == null) {
        throw new SecurityException(
                "No existe una sesión activa."
        );
    }

    // Verificar los permisos autorizados
    boolean tienePermiso =
            SesionUsuario.tienePermiso("CONSULTAR_TIPOS_SUSPENSION")
            || SesionUsuario.tienePermiso("REGISTRAR_SUSPENSION")
            || SesionUsuario.tienePermiso("MODIFICAR_SUSPENSION");

    if (!tienePermiso) {
        throw new SecurityException(
                "No tiene permiso para consultar tipos de suspensión."
        );
    }

    // Obtener los tipos desde el DAO
    return suspensionDAO.listarTiposSuspension(
            usuarioActual.getIdUsuario()
    );
}

public List<String[]> listarContratosActivosParaSuspension()
        throws SQLException {

    // Verificar que exista una sesión activa
    Usuario usuarioActual = SesionUsuario.getUsuarioActual();

    if (usuarioActual == null) {
        throw new SecurityException(
                "No existe una sesión activa."
        );
    }

    // Verificar permiso para registrar suspensiones
    if (!SesionUsuario.tienePermiso("REGISTRAR_SUSPENSION")) {
        throw new SecurityException(
                "No tiene permiso para consultar contratos "
                + "durante el registro de suspensiones."
        );
    }

    // Obtener contratos activos desde el DAO
    return suspensionDAO.listarContratosActivosParaSuspension(
            usuarioActual.getIdUsuario()
    );
}

public List<String[]> buscarSuspensiones(String textoBusqueda)
        throws SQLException {

    // Verificar sesión activa
    Usuario usuarioActual = SesionUsuario.getUsuarioActual();

    if (usuarioActual == null) {
        throw new SecurityException(
                "No existe una sesión activa."
        );
    }

    // Verificar permiso para consultar suspensiones
    if (!SesionUsuario.tienePermiso("CONSULTAR_SUSPENSIONES")) {
        throw new SecurityException(
                "No tiene permiso para consultar suspensiones."
        );
    }

    // Preparar el texto de búsqueda
    if (textoBusqueda == null) {
        textoBusqueda = "";
    }

    textoBusqueda = textoBusqueda.trim();

    // Validar longitud del texto
    if (textoBusqueda.length() > 100) {
        throw new IllegalArgumentException(
                "El texto de búsqueda no puede superar los 100 caracteres."
        );
    }

    // Ejecutar la búsqueda mediante el DAO
    return suspensionDAO.buscarSuspensiones(
            usuarioActual.getIdUsuario(),
            textoBusqueda
    );
}

public String modificarSuspension(
        String idSuspension,
        String idTipoSuspension,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        String observaciones) throws SQLException {

    // Verificar sesión activa
    Usuario usuarioActual = SesionUsuario.getUsuarioActual();

    if (usuarioActual == null) {
        throw new SecurityException(
                "No existe una sesión activa."
        );
    }

    // Verificar permiso
    if (!SesionUsuario.tienePermiso("MODIFICAR_SUSPENSION")) {
        throw new SecurityException(
                "No tiene permiso para modificar suspensiones."
        );
    }

    // Validar identificador de suspensión
    if (idSuspension == null || idSuspension.isBlank()) {
        throw new IllegalArgumentException(
                "Debe indicar la suspensión que desea modificar."
        );
    }

    // Validar tipo de suspensión
    if (idTipoSuspension == null || idTipoSuspension.isBlank()) {
        throw new IllegalArgumentException(
                "Debe seleccionar un tipo de suspensión."
        );
    }

    // Validar fecha de inicio
    if (fechaInicio == null) {
        throw new IllegalArgumentException(
                "La fecha de inicio es obligatoria."
        );
    }

    // Validar fecha de finalización
    if (fechaFin != null && fechaFin.isBefore(fechaInicio)) {
        throw new IllegalArgumentException(
                "La fecha de finalización no puede ser anterior "
                        + "a la fecha de inicio."
        );
    }

    // Validar observaciones
    if (observaciones != null
            && observaciones.trim().length() > 100) {
        throw new IllegalArgumentException(
                "Las observaciones no pueden superar los 100 caracteres."
        );
    }

    // Enviar los datos al DAO
    return suspensionDAO.modificarSuspension(
            usuarioActual.getIdUsuario(),
            idSuspension.trim(),
            idTipoSuspension.trim(),
            fechaInicio,
            fechaFin,
            observaciones
    );
}

    
}
