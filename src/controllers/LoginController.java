/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

/**
 *
 * @author ander
 */
import dao.UsuarioDAO;
import java.util.Set;
import java.sql.SQLException;
import models.Usuario;
import utils.SeguridadContrasena;

public class LoginController {

    private final UsuarioDAO usuarioDAO;

    public LoginController() {
        usuarioDAO = new UsuarioDAO();
    }

    public Usuario iniciarSesion(
            String nombreUsuario,
            String contrasena) throws SQLException {

        // Validar campos vacíos
        if (nombreUsuario == null
                || nombreUsuario.trim().isEmpty()
                || contrasena == null
                || contrasena.isEmpty()) {

            return null;
        }

        // Consultar el usuario en SQL Server
        Usuario usuario = usuarioDAO.obtenerUsuarioLogin(
                nombreUsuario.trim()
        );

        // Comprobar que exista y esté activo
        if (usuario == null || !usuario.isEstado()) {
            return null;
        }

        // Verificar la contraseña mediante BCrypt
        boolean contrasenaCorrecta =
                SeguridadContrasena.verificarContrasena(
                        contrasena,
                        usuario.getContrasenaHash()
                );

        if (!contrasenaCorrecta) {
    return null;
}

// Obtener los permisos desde SQL Server
Set<String> permisosUsuario =
        usuarioDAO.obtenerPermisosUsuario(
                usuario.getIdUsuario()
        );

// Eliminar el hash del objeto
usuario.setContrasenaHash(null);

// Guardar el usuario y sus permisos en la sesión
SesionUsuario.iniciarSesion(usuario, permisosUsuario);

return usuario;
    }
}
