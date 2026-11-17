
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
            String nit,
            String numeroIsss,
            String numeroAfp,
            String idDepartamento,
            String idCargo,
            BigDecimal salarioBase,
            String telefono1,
            String telefono2,
            String usuario
    ) throws SQLException {

        String sql = "{CALL dbo.sp_registrar_empleado("
                + "?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia =
                     conexion.prepareCall(sql)) {

            sentencia.setString(1, nombre);
            sentencia.setString(2, direccion);
            sentencia.setString(3, municipio);
            sentencia.setDate(4, fechaNacimiento);
            sentencia.setString(5, dui);

            // Nuevos datos obligatorios
            sentencia.setString(6, nit);
            sentencia.setString(7, numeroIsss);
            sentencia.setString(8, numeroAfp);

            // IDs de los JComboBox
            sentencia.setString(9, idDepartamento);
            sentencia.setString(10, idCargo);

            sentencia.setBigDecimal(11, salarioBase);
            sentencia.setString(12, telefono1);

            if (telefono2 == null || telefono2.isBlank()) {
                sentencia.setNull(13, Types.VARCHAR);
            } else {
                sentencia.setString(13, telefono2.trim());
            }

            sentencia.setString(14, usuario);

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
                        resultado.getString("id empleado"),
                        resultado.getString("nombre"),
                        resultado.getString("dirección"),
                        resultado.getString("municipio"),
                        resultado.getDate("fecha de nacimiento"),
                        resultado.getString("dui"),
                        resultado.getString("nit"),
                        resultado.getString("número afp"),
                        resultado.getString("número isss"),
                        resultado.getString("cargo"),
                        resultado.getBigDecimal("salario base"),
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
