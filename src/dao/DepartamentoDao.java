package dao;

import controllers.Conexion;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DepartamentoDao {

    public void agregarDepartamento(String nombre, String descripcion, String usuario) throws SQLException {
        String sql = "{CALL dbo.agregarDepartamento(?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql)) {

            sentencia.setString(1, nombre);
            sentencia.setString(2, descripcion);
            sentencia.setString(3, usuario);

            sentencia.execute();
        }
    }

    public List<Object[]> listarDepartamentos() throws SQLException {
        String sql = "{CALL dbo.sp_listar_departamentos()}";
        List<Object[]> departamentos = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                departamentos.add(new Object[]{
                    resultado.getString("id_departamento"),
                    resultado.getString("nombre_departamento"),
                    resultado.getString("descripcion")
                });
            }
        }

        return departamentos;
    }

    public void modificarDepartamento(String idDepartamento, String nombre, String descripcion, String usuario) throws SQLException {
        String sql = "{CALL dbo.sp_modificar_departamento(?, ?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql)) {

            sentencia.setString(1, idDepartamento);
            sentencia.setString(2, nombre);
            sentencia.setString(3, descripcion);
            sentencia.setString(4, usuario);

            sentencia.execute();
        }
    }
}
