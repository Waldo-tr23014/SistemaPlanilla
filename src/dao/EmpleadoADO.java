
package dao;

import controllers.Conexion;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoADO {

    public void registrarEmpleado(
            String nombre,
            String direccion,
            String municipio,
            Date fechaNacimiento,
            String dui,
            String tipoJornada,
            String tipoContrato,
            String departamento,
            String cargo,
            BigDecimal salarioBase,
            String telefono1,
            String telefono2,
            String usuario) throws SQLException {

        String sql = "{CALL dbo.sp_registrar_empleado(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql)) {

            sentencia.setString(1, nombre);
            sentencia.setString(2, direccion);
            sentencia.setString(3, municipio);
            sentencia.setDate(4, fechaNacimiento);
            sentencia.setString(5, dui);
            sentencia.setString(6, tipoJornada);
            sentencia.setString(7, tipoContrato);
            sentencia.setString(8, departamento);
            sentencia.setString(9, cargo);
            sentencia.setBigDecimal(10, salarioBase);
            sentencia.setString(11, telefono1);

            if (telefono2 == null || telefono2.trim().isEmpty()) {
                sentencia.setNull(12, Types.VARCHAR);
            } else {
                sentencia.setString(12, telefono2);
            }

            sentencia.setString(13, usuario);
            sentencia.execute();
        }
    }

    public List<Object[]> listarEmpleados(
            String idDepartamento,
            String estadoContrato,
            String tipoContrato) throws SQLException {

        List<Object[]> empleados = new ArrayList<>();
        String sql = "{CALL dbo.sp_listar_empleados(?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql)) {

            if (idDepartamento == null || idDepartamento.trim().isEmpty()) {
                sentencia.setNull(1, Types.VARCHAR);
            } else {
                sentencia.setString(1, idDepartamento.trim());
            }

            if (estadoContrato == null || estadoContrato.trim().isEmpty()) {
                sentencia.setNull(2, Types.VARCHAR);
            } else {
                sentencia.setString(2, estadoContrato.trim());
            }

            if (tipoContrato == null || tipoContrato.trim().isEmpty()) {
                sentencia.setNull(3, Types.VARCHAR);
            } else {
                sentencia.setString(3, tipoContrato.trim());
            }

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    Object[] empleado = {
                        resultado.getString("ID"),
                        resultado.getString("Nombre"),
                        resultado.getString("Dirección"),
                        resultado.getString("Municipio"),
                        resultado.getDate("Fecha de nacimiento"),
                        resultado.getString("Dui"),
                        resultado.getString("Nit"),
                        resultado.getString("Número AFP"),
                        resultado.getString("Número ISS"),
                        resultado.getString("Cargo"),
                        resultado.getBigDecimal("Salario base"),
                        resultado.getString("Teléfono principal"),
                        resultado.getString("Teléfono de emergencia")
                    };

                    empleados.add(empleado);
                }
            }
        }

        return empleados;
    }

    public void modificarEmpleado(
            String idEmpleado,
            String nombre,
            String direccion,
            String municipio,
            BigDecimal salarioBase,
            String usuario) throws SQLException {

        String sql = "{CALL dbo.sp_modificar_empleado(?, ?, ?, ?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql)) {

            sentencia.setString(1, idEmpleado);
            sentencia.setString(2, nombre);
            sentencia.setString(3, direccion);
            sentencia.setString(4, municipio);
            sentencia.setBigDecimal(5, salarioBase);
            sentencia.setString(6, usuario);

            sentencia.execute();
        }
    }
}
