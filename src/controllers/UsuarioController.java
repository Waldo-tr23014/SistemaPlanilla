/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;
import dao.UsuarioDAO;
import models.Usuario;
import java.util.List;
import utils.SeguridadContrasena;
import java.sql.SQLException;
import models.Usuario;
import utils.SeguridadContrasena;




/**
 *
 * @author ander
 */
public class UsuarioController {
    private final UsuarioDAO usuarioDAO;

    public UsuarioController() {
        usuarioDAO = new UsuarioDAO();
    }

    // Consultar los usuarios registrados
    
public List<Usuario> listarUsuarios() throws SQLException {

    // Verificar que exista una sesión activa
    if (SesionUsuario.getUsuarioActual() == null) {
        throw new SecurityException(
                "No existe una sesión activa."
        );
    }

    // Verificar el permiso para consultar usuarios
    if (!SesionUsuario.tienePermiso("CONSULTAR_USUARIOS")) {
        throw new SecurityException(
                "No tiene permiso para consultar usuarios."
        );
    }

    // Obtener los usuarios mediante el DAO
    return usuarioDAO.listarUsuarios();
}

    // Buscar usuarios por identificador o nombre
    public List<Usuario> buscarUsuarios(String textoBusqueda)
            throws SQLException {

        // Verificar que exista una sesión activa
        if (SesionUsuario.getUsuarioActual() == null) {
            throw new SecurityException(
                    "No existe una sesión activa."
            );
        }

        // Verificar el permiso para consultar usuarios
        if (!SesionUsuario.tienePermiso("CONSULTAR_USUARIOS")) {
            throw new SecurityException(
                    "No tiene permiso para consultar usuarios."
            );
        }

        // Preparar el texto de búsqueda
        if (textoBusqueda == null) {
            textoBusqueda = "";
        }

        // Consultar mediante el DAO
        return usuarioDAO.buscarUsuarios(
                textoBusqueda.trim()
        );
    }
    
    
    // Registrar un nuevo usuario
    public String registrarUsuario(
            String nombreUsuario,
            String contrasena,
            String confirmarContrasena,
            String idRol) throws SQLException {

        // Validar sesión activa
        Usuario usuarioActual = SesionUsuario.getUsuarioActual();

        if (usuarioActual == null) {
            throw new SecurityException(
                    "No existe una sesión activa."
            );
        }

        // Validar permiso de registro
        if (!SesionUsuario.tienePermiso("REGISTRAR_USUARIO")) {
            throw new SecurityException(
                    "No tiene permiso para registrar usuarios."
            );
        }

        // Validar nombre de usuario
        if (nombreUsuario == null ||
                nombreUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre de usuario es obligatorio."
            );
        }

        nombreUsuario = nombreUsuario.trim();

        if (nombreUsuario.length() > 50) {
            throw new IllegalArgumentException(
                    "El nombre de usuario no puede superar los 50 caracteres."
            );
        }

        // Validar contraseña
        if (contrasena == null || contrasena.isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar una contraseña."
            );
        }

        if (contrasena.length() < 8) {
            throw new IllegalArgumentException(
                    "La contraseña debe tener al menos 8 caracteres."
            );
        }

        // Confirmar que las contraseñas coincidan
        if (!contrasena.equals(confirmarContrasena)) {
            throw new IllegalArgumentException(
                    "Las contraseñas no coinciden."
            );
        }

        // Validar el rol seleccionado
        if (idRol == null || idRol.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un rol."
            );
        }

        // Generar hash BCrypt
        String contrasenaHash =
                SeguridadContrasena.generarHash(contrasena);

        // Registrar mediante el DAO
        return usuarioDAO.registrarUsuario(
                usuarioActual.getIdUsuario(),
                nombreUsuario,
                contrasenaHash,
                idRol.trim()
        );
    }

    
public void modificarUsuario(
        String idUsuario,
        String nombreUsuario) throws SQLException {

    // Validar sesión activa
    Usuario usuarioActual = SesionUsuario.getUsuarioActual();

    if (usuarioActual == null) {
        throw new SecurityException(
                "No existe una sesión activa."
        );
    }

    // Validar permiso
    if (!SesionUsuario.tienePermiso("MODIFICAR_USUARIO")) {
        throw new SecurityException(
                "No tiene permiso para modificar usuarios."
        );
    }

    // Validar identificador
    if (idUsuario == null || idUsuario.trim().isEmpty()) {
        throw new IllegalArgumentException(
                "Debe seleccionar un usuario."
        );
    }

    // Validar nombre
    if (nombreUsuario == null || nombreUsuario.trim().isEmpty()) {
        throw new IllegalArgumentException(
                "El nombre de usuario es obligatorio."
        );
    }

    nombreUsuario = nombreUsuario.trim();

    if (nombreUsuario.length() > 50) {
        throw new IllegalArgumentException(
                "El nombre de usuario no puede superar los 50 caracteres."
        );
    }

    // Enviar la modificación al DAO
    usuarioDAO.modificarUsuario(
            usuarioActual.getIdUsuario(),
            idUsuario.trim(),
            nombreUsuario
    );
}



public void asignarRolUsuario(
        String idUsuario,
        String idRol) throws SQLException {

    // Validar sesión activa
    Usuario usuarioActual = SesionUsuario.getUsuarioActual();

    if (usuarioActual == null) {
        throw new SecurityException(
                "No existe una sesión activa."
        );
    }

    // Validar permiso
    if (!SesionUsuario.tienePermiso("MODIFICAR_USUARIO")) {
        throw new SecurityException(
                "No tiene permiso para asignar roles a usuarios."
        );
    }

    // Validar usuario seleccionado
    if (idUsuario == null || idUsuario.trim().isEmpty()) {
        throw new IllegalArgumentException(
                "Debe seleccionar un usuario."
        );
    }

    // Validar rol seleccionado
    if (idRol == null || idRol.trim().isEmpty()) {
        throw new IllegalArgumentException(
                "Debe seleccionar un nuevo rol."
        );
    }

    // Evitar modificar el propio rol
    if (usuarioActual.getIdUsuario().equals(idUsuario.trim())) {
        throw new IllegalArgumentException(
                "No puede modificar su propio rol."
        );
    }

    // Ejecutar la asignación mediante el DAO
    usuarioDAO.asignarRolUsuario(
            usuarioActual.getIdUsuario(),
            idUsuario.trim(),
            idRol.trim()
    );
}



public boolean cambiarEstadoUsuario(String idUsuario)
        throws SQLException {

    // Validar que exista una sesión activa
    Usuario usuarioActual = SesionUsuario.getUsuarioActual();

    if (usuarioActual == null) {
        throw new SecurityException(
                "No existe una sesión activa."
        );
    }

    // Validar permiso
    if (!SesionUsuario.tienePermiso("CAMBIAR_ESTADO_USUARIO")) {
        throw new SecurityException(
                "No tiene permiso para cambiar el estado de usuarios."
        );
    }

    // Validar usuario seleccionado
    if (idUsuario == null || idUsuario.trim().isEmpty()) {
        throw new IllegalArgumentException(
                "Debe seleccionar un usuario."
        );
    }

    idUsuario = idUsuario.trim();

    // Impedir cambiar el estado de la propia cuenta
    if (usuarioActual.getIdUsuario().equals(idUsuario)) {
        throw new IllegalArgumentException(
                "No puede cambiar el estado de su propia cuenta."
        );
    }

    // Ejecutar mediante el DAO y devolver el nuevo estado
    return usuarioDAO.cambiarEstadoUsuario(
            usuarioActual.getIdUsuario(),
            idUsuario
    );
}


public void restablecerContrasena(
        String idUsuario,
        String nuevaContrasena,
        String confirmarContrasena) throws SQLException {

    // Verificar sesión activa
    Usuario usuarioActual = SesionUsuario.getUsuarioActual();

    if (usuarioActual == null) {
        throw new SecurityException(
                "No existe una sesión activa."
        );
    }

    // Verificar permiso
    if (!SesionUsuario.tienePermiso("RESTABLECER_CONTRASENA")) {
        throw new SecurityException(
                "No tiene permiso para restablecer contraseñas."
        );
    }

    // Validar usuario seleccionado
    if (idUsuario == null || idUsuario.trim().isEmpty()) {
        throw new IllegalArgumentException(
                "Debe seleccionar un usuario válido."
        );
    }

    // Validar nueva contraseña
    if (nuevaContrasena == null
            || nuevaContrasena.isEmpty()) {
        throw new IllegalArgumentException(
                "Debe ingresar una nueva contraseña."
        );
    }

    if (nuevaContrasena.length() < 8) {
        throw new IllegalArgumentException(
                "La contraseña debe contener al menos 8 caracteres."
        );
    }

    // Validar confirmación
    if (confirmarContrasena == null
            || !nuevaContrasena.equals(confirmarContrasena)) {
        throw new IllegalArgumentException(
                "Las contraseñas no coinciden."
        );
    }

    // Generar hash BCrypt
    String contrasenaHash =
            SeguridadContrasena.generarHash(nuevaContrasena);

    // Guardar mediante el DAO
    usuarioDAO.restablecerContrasena(
            usuarioActual.getIdUsuario(),
            idUsuario.trim(),
            contrasenaHash
    );
}







    
}
