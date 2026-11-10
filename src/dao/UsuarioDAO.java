/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import controllers.Conexion;
/**
 *
 * @author ander
 */import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import models.Usuario;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;

public class UsuarioDAO {

    public Usuario obtenerUsuarioLogin(String nombreUsuario)
            throws SQLException {

        String sql = "{CALL sp_ObtenerUsuarioLogin(?)}";

        try (Connection cn = Conexion.conectar();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.setString(1, nombreUsuario);

            try (ResultSet rs = cs.executeQuery()) {

                if (rs.next()) {
                    Usuario usuario = new Usuario();

                    usuario.setIdUsuario(
                            rs.getString("id_usuario"));

                    usuario.setNombreUsuario(
                            rs.getString("nombre_usuario"));

                    usuario.setContrasenaHash(
                            rs.getString("contrasena_hash"));

                    usuario.setEstado(
                            rs.getBoolean("estado"));

                    usuario.setIdRol(
                            rs.getString("id_rol"));

                    usuario.setNombreRol(
                            rs.getString("nombre_rol"));

                    return usuario;
                }
            }
        }

        return null;
    }
    
    
    
    
public Set<String> obtenerPermisosUsuario(String idUsuario)
        throws SQLException {

    Set<String> permisos = new HashSet<>();

    String sql = "{CALL sp_ObtenerPermisosUsuario(?)}";

    try (Connection cn = Conexion.conectar();
         CallableStatement cs = cn.prepareCall(sql)) {

        cs.setString(1, idUsuario);

        try (ResultSet rs = cs.executeQuery()) {

            while (rs.next()) {
                permisos.add(
                    rs.getString("nombre_permiso")
                );
            }
        }
    }

    return permisos;
}

    // Obtener todos los usuarios registrados
    public List<Usuario> listarUsuarios() throws SQLException {

        List<Usuario> usuarios = new ArrayList<>();

        String sql = "{CALL sp_ListarUsuarios}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia =
                     conexion.prepareCall(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                Usuario usuario = new Usuario();

                usuario.setIdUsuario(
                        resultado.getString("id_usuario")
                );

                usuario.setNombreUsuario(
                        resultado.getString("nombre_usuario")
                );

                usuario.setNombreRol(
                        resultado.getString("nombre_rol")
                );

                usuario.setEstado(
                        resultado.getBoolean("estado")
                );

                usuarios.add(usuario);
            }
        }

        return usuarios;
    }
    
    
    
// Buscar usuarios por identificador o nombre
public List<Usuario> buscarUsuarios(String textoBusqueda)
        throws SQLException {

    List<Usuario> usuarios = new ArrayList<>();

    String sql = "{CALL sp_BuscarUsuarios(?)}";

    try (Connection conexion = Conexion.conectar();
         CallableStatement sentencia =
                 conexion.prepareCall(sql)) {

        sentencia.setString(1, textoBusqueda);

        try (ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                Usuario usuario = new Usuario();

                usuario.setIdUsuario(
                        resultado.getString("id_usuario")
                );

                usuario.setNombreUsuario(
                        resultado.getString("nombre_usuario")
                );

                usuario.setNombreRol(
                        resultado.getString("nombre_rol")
                );

                usuario.setEstado(
                        resultado.getBoolean("estado")
                );

                usuarios.add(usuario);
            }
        }
    }

    return usuarios;
}

    // Registrar un nuevo usuario
    public String registrarUsuario(
            String idUsuarioActual,
            String nombreUsuario,
            String contrasenaHash,
            String idRol) throws SQLException {

        String sql = "{CALL sp_RegistrarUsuario(?, ?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia =
                     conexion.prepareCall(sql)) {

            sentencia.setString(1, idUsuarioActual);
            sentencia.setString(2, nombreUsuario);
            sentencia.setString(3, contrasenaHash);
            sentencia.setString(4, idRol);

            try (ResultSet resultado = sentencia.executeQuery()) {

                if (resultado.next()) {
                    return resultado.getString("id_usuario");
                }
            }
        }

        throw new SQLException(
                "No se obtuvo el identificador del usuario registrado."
        );
    }
    
    
// Asignar un nuevo rol a un usuario
public void asignarRolUsuario(
        String idUsuarioActual,
        String idUsuario,
        String idRol) throws SQLException {

    String sql = "{CALL sp_AsignarRolUsuario(?, ?, ?)}";

    try (Connection conexion = Conexion.conectar();
         CallableStatement sentencia = conexion.prepareCall(sql)) {

        sentencia.setString(1, idUsuarioActual);
        sentencia.setString(2, idUsuario);
        sentencia.setString(3, idRol);

        sentencia.execute();
    }
}

    // Modificar el nombre de un usuario
    public void modificarUsuario(
            String idUsuarioActual,
            String idUsuario,
            String nombreUsuario) throws SQLException {

        String sql = "{CALL sp_ModificarUsuario(?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia =
                     conexion.prepareCall(sql)) {

            sentencia.setString(1, idUsuarioActual);
            sentencia.setString(2, idUsuario);
            sentencia.setString(3, nombreUsuario);

            sentencia.execute();
        }
    }

    
    // Activar o desactivar un usuario
    public boolean cambiarEstadoUsuario(
            String idUsuarioActual,
            String idUsuario) throws SQLException {

        String sql = "{CALL sp_CambiarEstadoUsuario(?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia =
                     conexion.prepareCall(sql)) {

            sentencia.setString(1, idUsuarioActual);
            sentencia.setString(2, idUsuario);

            try (ResultSet resultado = sentencia.executeQuery()) {

                if (resultado.next()) {
                    return resultado.getBoolean("estado");
                }
            }
        }

        throw new SQLException(
                "No se pudo obtener el nuevo estado del usuario."
        );
    }

    
public void restablecerContrasena(
        String idUsuarioActual,
        String idUsuario,
        String contrasenaHash) throws SQLException {

    String sql = "{CALL sp_RestablecerContrasena(?, ?, ?)}";

    try (Connection conexion = Conexion.conectar();
         CallableStatement sentencia =
                 conexion.prepareCall(sql)) {

        // Usuario que realiza el restablecimiento
        sentencia.setString(1, idUsuarioActual);

        // Usuario cuya contraseña se modificará
        sentencia.setString(2, idUsuario);

        // Hash BCrypt generado por el controlador
        sentencia.setString(3, contrasenaHash);

        sentencia.execute();
    }
}





}