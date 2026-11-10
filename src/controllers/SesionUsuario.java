/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

/**
 *
 * @author ander
 */
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import models.Usuario;

public class SesionUsuario {

    private static Usuario usuarioActual;
    private static Set<String> permisos = Collections.emptySet();

    // Iniciar sesión con el usuario autenticado
    public static void iniciarSesion(
            Usuario usuario, Set<String> permisosUsuario) {

        if (usuario == null || permisosUsuario == null) {
            throw new IllegalArgumentException(
                    "Los datos de sesión no son válidos."
            );
        }

        if (!usuario.isEstado()) {
            throw new IllegalArgumentException(
                    "El usuario está inactivo."
            );
        }

        usuario.setContrasenaHash(null);

        usuarioActual = usuario;
        permisos = Collections.unmodifiableSet(
                new HashSet<>(permisosUsuario)
        );
    }

    // Obtener el usuario que inició sesión
    public static Usuario getUsuarioActual() {
        return usuarioActual;
    }

    // Verificar si tiene un permiso
    public static boolean tienePermiso(String nombrePermiso) {
        return usuarioActual != null
                && permisos.contains(nombrePermiso);
    }

    // Cerrar sesión
    public static void cerrarSesion() {
        usuarioActual = null;
        permisos = Collections.emptySet();
    }
}