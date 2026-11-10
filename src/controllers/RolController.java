/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

/**
 *
 * @author ander
 */

import dao.RolDAO;
import models.Rol;
import models.Usuario;
import java.sql.SQLException;
import java.util.List;
import models.Permiso;

public class RolController {

    private final RolDAO rolDAO;

    public RolController() {
        rolDAO = new RolDAO();
    }

    // Consultar todos los roles
    public List<Rol> listarRoles() throws SQLException {

        validarPermiso("CONSULTAR_ROLES");

        return rolDAO.listarRoles();
    }

    // Buscar roles por nombre o identificador
    public List<Rol> buscarRoles(String textoBusqueda)
            throws SQLException {

        validarPermiso("CONSULTAR_ROLES");

        if (textoBusqueda == null) {
            textoBusqueda = "";
        }

        return rolDAO.buscarRoles(textoBusqueda.trim());
    }

    // Registrar un nuevo rol
    public String registrarRol(
            String nombreRol,
            String descripcion) throws SQLException {

        Usuario usuario = validarPermiso("REGISTRAR_ROL");

        // Validar el nombre del rol
        if (nombreRol == null || nombreRol.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre del rol es obligatorio."
            );
        }

        nombreRol = nombreRol.trim();

        if (nombreRol.length() > 50) {
            throw new IllegalArgumentException(
                    "El nombre del rol no puede superar los 50 caracteres."
            );
        }

        // Validar la descripción
        if (descripcion != null) {
            descripcion = descripcion.trim();

            if (descripcion.length() > 200) {
                throw new IllegalArgumentException(
                        "La descripción no puede superar los 200 caracteres."
                );
            }

            if (descripcion.isEmpty()) {
                descripcion = null;
            }
        }

        // Enviar los datos al DAO
        return rolDAO.registrarRol(
                usuario.getIdUsuario(),
                nombreRol,
                descripcion
        );
    }
    
    
    
    
    // Modificar un rol existente
    public void modificarRol(
            String idRol,
            String nombreRol,
            String descripcion) throws SQLException {

        // Verificar sesión y permiso
        Usuario usuario = validarPermiso("MODIFICAR_ROL");

        // Validar el identificador
        if (idRol == null || idRol.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un rol para modificar."
            );
        }

        // Validar el nombre
        if (nombreRol == null || nombreRol.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre del rol es obligatorio."
            );
        }

        nombreRol = nombreRol.trim();

        if (nombreRol.length() > 50) {
            throw new IllegalArgumentException(
                    "El nombre del rol no puede superar los 50 caracteres."
            );
        }

        // Validar la descripción
        if (descripcion != null) {
            descripcion = descripcion.trim();

            if (descripcion.length() > 200) {
                throw new IllegalArgumentException(
                        "La descripción no puede superar los 200 caracteres."
                );
            }

            if (descripcion.isEmpty()) {
                descripcion = null;
            }
        }

        // Enviar los datos al DAO
        rolDAO.modificarRol(
                usuario.getIdUsuario(),
                idRol.trim(),
                nombreRol,
                descripcion
        );
    }
    
    
    // Consultar todos los permisos del sistema
    public List<Permiso> listarPermisos() throws SQLException {

        validarPermiso("ASIGNAR_PERMISOS");

        return rolDAO.listarPermisos();
    }

    // Consultar los permisos asignados a un rol
    public List<Permiso> obtenerPermisosRol(String idRol)
            throws SQLException {

        validarPermiso("ASIGNAR_PERMISOS");

        if (idRol == null || idRol.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un rol."
            );
        }

        return rolDAO.obtenerPermisosRol(idRol.trim());
    }
    
    // Guardar los permisos asignados a un rol
    public void guardarPermisosRol(
            String idRol,
            List<Permiso> permisos) throws SQLException {

        // Verificar la sesión y el permiso
        Usuario usuario = validarPermiso("ASIGNAR_PERMISOS");

        // Validar el rol
        if (idRol == null || idRol.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un rol."
            );
        }

        idRol = idRol.trim();

        // Proteger temporalmente el rol administrador
        if (idRol.equals("ROL000001")) {
            throw new IllegalArgumentException(
                    "Por seguridad, no se permite modificar "
                    + "los permisos del Administrador del Sistema."
            );
        }

        // Validar la lista de permisos
        if (permisos == null || permisos.isEmpty()) {
            throw new IllegalArgumentException(
                    "El rol debe conservar al menos un permiso."
            );
        }

        // Comprobar identificadores repetidos o inválidos
        java.util.Set<String> ids =
                new java.util.HashSet<>();

        for (Permiso permiso : permisos) {

            if (permiso == null
                    || permiso.getIdPermiso() == null
                    || permiso.getIdPermiso().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "La lista contiene un permiso inválido."
                );
            }

            String idPermiso =
                    permiso.getIdPermiso().trim();

            if (!ids.add(idPermiso)) {
                throw new IllegalArgumentException(
                        "La lista contiene permisos duplicados."
                );
            }
        }

        // Enviar los datos al DAO
        rolDAO.guardarPermisosRol(
                usuario.getIdUsuario(),
                idRol,
                permisos
        );
    }

    // Consultar el catálogo de permisos
    public List<Permiso> consultarPermisos()
            throws SQLException {

        // Verificar sesión y permiso de consulta
        validarPermiso("CONSULTAR_PERMISOS");

        // Obtener los permisos desde el DAO
        return rolDAO.listarPermisos();
    }




    // Validar sesión y permiso del usuario
    private Usuario validarPermiso(String permiso) {

        Usuario usuario = SesionUsuario.getUsuarioActual();

        if (usuario == null) {
            throw new SecurityException(
                    "No existe una sesión activa."
            );
        }

        if (!SesionUsuario.tienePermiso(permiso)) {
            throw new SecurityException(
                    "No tiene permiso para realizar esta operación."
            );
        }

        return usuario;
    }
}