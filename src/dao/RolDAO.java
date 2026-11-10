/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import controllers.Conexion;
import models.Rol;
import models.Permiso;
import java.sql.SQLXML;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ander
 */
public class RolDAO {
      
    
    // Listar todos los roles registrados
    public List<Rol> listarRoles() throws SQLException {

        List<Rol> roles = new ArrayList<>();

        String sql = "{CALL sp_ListarRoles}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia =
                     conexion.prepareCall(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                Rol rol = new Rol();

                rol.setIdRol(
                        resultado.getString("id_rol")
                );

                rol.setNombreRol(
                        resultado.getString("nombre_rol")
                );

                rol.setDescripcion(
                        resultado.getString("descripcion")
                );

                roles.add(rol);
            }
        }

        return roles;
    }

    // Buscar roles por identificador o nombre
    public List<Rol> buscarRoles(String textoBusqueda) throws SQLException {

        List<Rol> roles = new ArrayList<>();

        String sql = "{CALL sp_BuscarRoles(?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia =
                     conexion.prepareCall(sql)) {

            sentencia.setString(1, textoBusqueda);

            try (ResultSet resultado = sentencia.executeQuery()) {

                while (resultado.next()) {

                    Rol rol = new Rol();

                    rol.setIdRol(
                            resultado.getString("id_rol")
                    );

                    rol.setNombreRol(
                            resultado.getString("nombre_rol")
                    );

                    rol.setDescripcion(
                            resultado.getString("descripcion")
                    );

                    roles.add(rol);
                }
            }
        }

        return roles;
    }

    // Registrar un nuevo rol
    public String registrarRol(
            String idUsuario,
            String nombreRol,
            String descripcion) throws SQLException {

        String sql = "{CALL sp_RegistrarRol(?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia =
                     conexion.prepareCall(sql)) {

            sentencia.setString(1, idUsuario);
            sentencia.setString(2, nombreRol);
            sentencia.setString(3, descripcion);

            try (ResultSet resultado = sentencia.executeQuery()) {

                if (resultado.next()) {
                    return resultado.getString("id_rol");
                }
            }
        }

        throw new SQLException(
                "No se obtuvo el identificador del rol registrado."
        );
    }
    
    // Modificar un rol existente
    public void modificarRol(
            String idUsuario,
            String idRol,
            String nombreRol,
            String descripcion) throws SQLException {

        String sql = "{CALL sp_ModificarRol(?, ?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia =
                     conexion.prepareCall(sql)) {

            sentencia.setString(1, idUsuario);
            sentencia.setString(2, idRol);
            sentencia.setString(3, nombreRol);
            sentencia.setString(4, descripcion);

            sentencia.execute();
        }
    }
    
    // Obtener todos los permisos registrados
    public List<Permiso> listarPermisos() throws SQLException {

        List<Permiso> permisos = new ArrayList<>();

        String sql = "{CALL sp_ListarPermisos}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia =
                     conexion.prepareCall(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                Permiso permiso = new Permiso();

                permiso.setIdPermiso(
                        resultado.getString("id_permiso")
                );

                permiso.setNombrePermiso(
                        resultado.getString("nombre_permiso")
                );

                permiso.setDescripcion(
                        resultado.getString("descripcion")
                );

                permisos.add(permiso);
            }
        }

        return permisos;
    }

    // Obtener los permisos asignados a un rol
    public List<Permiso> obtenerPermisosRol(String idRol)
            throws SQLException {

        List<Permiso> permisos = new ArrayList<>();

        String sql = "{CALL sp_ObtenerPermisosRol(?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia =
                     conexion.prepareCall(sql)) {

            sentencia.setString(1, idRol);

            try (ResultSet resultado = sentencia.executeQuery()) {

                while (resultado.next()) {

                    Permiso permiso = new Permiso();

                    permiso.setIdPermiso(
                            resultado.getString("id_permiso")
                    );

                    permiso.setNombrePermiso(
                            resultado.getString("nombre_permiso")
                    );

                    permiso.setDescripcion(
                            resultado.getString("descripcion")
                    );

                    permisos.add(permiso);
                }
            }
        }

        return permisos;
    }
    
    // Guardar los permisos asignados a un rol
    public void guardarPermisosRol(
            String idUsuario,
            String idRol,
            List<Permiso> permisos) throws SQLException {

        String sql = "{CALL sp_GuardarPermisosRol(?, ?, ?)}";

        // Construir el XML con los identificadores de permisos
        StringBuilder xml = new StringBuilder();
        xml.append("<permisos>");

        for (Permiso permiso : permisos) {
            xml.append("<permiso>")
               .append(permiso.getIdPermiso())
               .append("</permiso>");
        }

        xml.append("</permisos>");

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia =
                     conexion.prepareCall(sql)) {

            sentencia.setString(1, idUsuario);
            sentencia.setString(2, idRol);
            sentencia.setSQLXML(3, crearSQLXML(conexion, xml.toString()));

            sentencia.execute();
        }
    }

    // Crear un valor SQLXML para enviarlo a SQL Server
    private SQLXML crearSQLXML(
            Connection conexion,
            String contenido) throws SQLException {

        SQLXML sqlxml = conexion.createSQLXML();
        sqlxml.setString(contenido);

        return sqlxml;
    }



}