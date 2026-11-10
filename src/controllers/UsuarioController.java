/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;
import dao.UsuarioDAO;
import models.Usuario;
import java.sql.SQLException;
import java.util.List;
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



    
}
