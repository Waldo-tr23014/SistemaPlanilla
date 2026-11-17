/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;
import dao.ContratoDAO;
import java.sql.SQLException;
import java.time.LocalDate;
import models.Usuario;
import java.util.List;
import java.util.List;
import java.sql.SQLException;
import models.Usuario;

/**
 *
 * @author ander
 */
public class ContratoController {
    private final ContratoDAO contratoDAO = new ContratoDAO();

    public String registrarContrato(
            String idEmpleado,
            String tipoContrato,
            LocalDate fechaInicio,
            LocalDate fechaFin) throws SQLException {

        // Verificar sesión activa
        Usuario usuarioActual = SesionUsuario.getUsuarioActual();

        if (usuarioActual == null) {
            throw new SecurityException(
                    "No existe una sesión activa."
            );
        }

        // Verificar permiso para registrar contratos
        if (!SesionUsuario.tienePermiso("REGISTRAR_CONTRATO")) {
            throw new SecurityException(
                    "No tiene permiso para registrar contratos."
            );
        }

        // Validar empleado seleccionado
        if (idEmpleado == null || idEmpleado.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un empleado."
            );
        }

        // Validar tipo de contrato
        if (!"Temporal".equals(tipoContrato)
                && !"Permanente".equals(tipoContrato)) {
            throw new IllegalArgumentException(
                    "El tipo de contrato debe ser Temporal o Permanente."
            );
        }

        // Validar fecha de inicio
        if (fechaInicio == null) {
            throw new IllegalArgumentException(
                    "Debe indicar la fecha de inicio."
            );
        }

        // Validar fechas según el tipo de contrato
        if ("Temporal".equals(tipoContrato) && fechaFin == null) {
            throw new IllegalArgumentException(
                    "Los contratos temporales requieren una fecha de finalización."
            );
        }

        if ("Permanente".equals(tipoContrato) && fechaFin != null) {
            throw new IllegalArgumentException(
                    "Los contratos permanentes no deben tener una fecha de finalización prevista."
            );
        }

        // Validar orden de las fechas
        if (fechaFin != null && !fechaFin.isAfter(fechaInicio)) {
            throw new IllegalArgumentException(
                    "La fecha de finalización debe ser posterior a la fecha de inicio."
            );
        }

        // Registrar mediante el DAO
        return contratoDAO.registrarContrato(
                usuarioActual.getIdUsuario(),
                idEmpleado.trim(),
                tipoContrato,
                fechaInicio,
                fechaFin
        );
    }
    
    
public List<String[]> listarEmpleadosParaContrato()
        throws SQLException {

    // Verificar sesión activa
    Usuario usuarioActual = SesionUsuario.getUsuarioActual();

    if (usuarioActual == null) {
        throw new SecurityException(
                "No existe una sesión activa."
        );
    }

    // Verificar permiso para registrar contratos
    if (!SesionUsuario.tienePermiso("REGISTRAR_CONTRATO")) {
        throw new SecurityException(
                "No tiene permiso para consultar empleados "
                + "durante el registro de contratos."
        );
    }

    // Obtener empleados mediante el DAO
    return contratoDAO.listarEmpleadosParaContrato(
            usuarioActual.getIdUsuario()
    );
}

public List<String[]> listarContratos() throws SQLException {

    // Verificar que exista una sesión activa
    Usuario usuarioActual = SesionUsuario.getUsuarioActual();

    if (usuarioActual == null) {
        throw new SecurityException(
                "No existe una sesión activa."
        );
    }

    // Verificar permiso para consultar contratos
    if (!SesionUsuario.tienePermiso("CONSULTAR_CONTRATOS")) {
        throw new SecurityException(
                "No tiene permiso para consultar contratos."
        );
    }

    // Consultar los contratos mediante el DAO
    return contratoDAO.listarContratos(
            usuarioActual.getIdUsuario()
    );
}

public List<String[]> buscarContratos(String textoBusqueda)
        throws SQLException {

    // Verificar sesión activa
    Usuario usuarioActual = SesionUsuario.getUsuarioActual();

    if (usuarioActual == null) {
        throw new SecurityException(
                "No existe una sesión activa."
        );
    }

    // Verificar permiso para consultar contratos
    if (!SesionUsuario.tienePermiso("CONSULTAR_CONTRATOS")) {
        throw new SecurityException(
                "No tiene permiso para consultar contratos."
        );
    }

    // Preparar el texto de búsqueda
    if (textoBusqueda == null) {
        textoBusqueda = "";
    }

    textoBusqueda = textoBusqueda.trim();

    // Validar la longitud del texto
    if (textoBusqueda.length() > 100) {
        throw new IllegalArgumentException(
                "El texto de búsqueda no puede superar los 100 caracteres."
        );
    }

    // Consultar mediante el DAO
    return contratoDAO.buscarContratos(
            usuarioActual.getIdUsuario(),
            textoBusqueda
    );
}

public void modificarContrato(
        String idContrato,
        String tipoContrato,
        LocalDate fechaInicio,
        LocalDate fechaFin) throws SQLException {

    // Verificar sesión activa
    Usuario usuarioActual = SesionUsuario.getUsuarioActual();

    if (usuarioActual == null) {
        throw new SecurityException(
                "No existe una sesión activa."
        );
    }

    // Verificar permiso para modificar contratos
    if (!SesionUsuario.tienePermiso("MODIFICAR_CONTRATO")) {
        throw new SecurityException(
                "No tiene permiso para modificar contratos."
        );
    }

    // Validar contrato seleccionado
    if (idContrato == null || idContrato.trim().isEmpty()) {
        throw new IllegalArgumentException(
                "Debe seleccionar un contrato válido."
        );
    }

    // Validar tipo de contrato
    if (!"Temporal".equals(tipoContrato)
            && !"Permanente".equals(tipoContrato)) {
        throw new IllegalArgumentException(
                "El tipo de contrato debe ser Temporal o Permanente."
        );
    }

    // Validar fecha de inicio
    if (fechaInicio == null) {
        throw new IllegalArgumentException(
                "Debe indicar la fecha de inicio."
        );
    }

    // Validar fecha de finalización para contratos temporales
    if ("Temporal".equals(tipoContrato) && fechaFin == null) {
        throw new IllegalArgumentException(
                "Los contratos temporales requieren una fecha de finalización."
        );
    }

    // Validar contratos permanentes
    if ("Permanente".equals(tipoContrato) && fechaFin != null) {
        throw new IllegalArgumentException(
                "Los contratos permanentes no deben tener una fecha "
                + "de finalización prevista."
        );
    }

    // Comprobar que las fechas sean coherentes
    if (fechaFin != null && !fechaFin.isAfter(fechaInicio)) {
        throw new IllegalArgumentException(
                "La fecha de finalización debe ser posterior "
                + "a la fecha de inicio."
        );
    }

    // Guardar los cambios mediante el DAO
    contratoDAO.modificarContrato(
            usuarioActual.getIdUsuario(),
            idContrato.trim(),
            tipoContrato,
            fechaInicio,
            fechaFin
    );
}

public void terminarContrato(
        String idContrato,
        String motivo,
        LocalDate fechaTerminacion) throws SQLException {

    // 1. Verificar sesión activa
    Usuario usuarioActual = SesionUsuario.getUsuarioActual();

    if (usuarioActual == null) {
        throw new SecurityException(
                "No existe una sesión activa."
        );
    }

    // 2. Verificar permiso
    if (!SesionUsuario.tienePermiso("MODIFICAR_CONTRATO")) {
        throw new SecurityException(
                "No tiene permiso para terminar contratos."
        );
    }

    // 3. Validar contrato seleccionado
    if (idContrato == null
            || idContrato.trim().isEmpty()) {
        throw new IllegalArgumentException(
                "Debe seleccionar un contrato válido."
        );
    }

    // 4. Validar motivo de terminación
    if (motivo == null
            || (!motivo.equals("Vencimiento")
            && !motivo.equals("Renuncia")
            && !motivo.equals("Mutuo acuerdo")
            && !motivo.equals("Despido"))) {

        throw new IllegalArgumentException(
                "El motivo de terminación no es válido."
        );
    }

    // 5. Validar fecha efectiva
    if (fechaTerminacion == null) {
        throw new IllegalArgumentException(
                "Debe indicar la fecha de terminación."
        );
    }

    if (fechaTerminacion.isAfter(LocalDate.now())) {
        throw new IllegalArgumentException(
                "La fecha de terminación no puede ser futura."
        );
    }

    // 6. Enviar datos al DAO
    contratoDAO.terminarContrato(
            usuarioActual.getIdUsuario(),
            idContrato.trim(),
            motivo,
            fechaTerminacion
    );
}



}
