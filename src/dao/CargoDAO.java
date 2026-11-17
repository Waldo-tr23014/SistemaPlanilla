
package dao;

import controllers.Conexion;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.List;
import java.util.ArrayList;

public class CargoDAO {

    public String agregarCargos(String nombreUsuarioActual, String nombreCar, double salarioMin, double salarioMax, String cargoPadre) throws SQLException {
        String sql = "{CALL dbo.sp_registrar_cargo(?, ?, ?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql)) {

            sentencia.setString(1, nombreCar);
            sentencia.setDouble(2, salarioMin);
            sentencia.setDouble(3, salarioMax);

            if (cargoPadre == null || cargoPadre.trim().isEmpty()) {
                sentencia.setNull(4, Types.VARCHAR);
            } else {
                sentencia.setString(4, cargoPadre);
            }

            sentencia.setString(5, nombreUsuarioActual);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return resultado.getString(1);
                }
            }
        }

        return "Cargo registrado correctamente";
    }

    public List<Object[]> listarCargos() throws SQLException {
        String sql = "{CALL dbo.sp_listar_cargos()}";
        List<Object[]> cargos = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                Object[] cargo = new Object[5];

                cargo[0] = resultado.getString("id cargo");
                cargo[1] = resultado.getString("nombre cargo");
                cargo[2] = resultado.getBigDecimal("salario mínimo");
                cargo[3] = resultado.getBigDecimal("salario máximo");
                cargo[4] = resultado.getString("cargo padre");

                cargos.add(cargo);
            }
        }

        return cargos;
    }

    public void modificarCargo(String idCargo, String nombreCargo,
            double salarioMin, double salarioMax, String idCargoPadre,
            String nombreUsuario) throws SQLException {

        String sql = "{CALL dbo.sp_modificar_cargo(?, ?, ?, ?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql)) {

            sentencia.setString(1, idCargo);
            sentencia.setString(2, nombreCargo);
            sentencia.setBigDecimal(3, java.math.BigDecimal.valueOf(salarioMin));
            sentencia.setBigDecimal(4, java.math.BigDecimal.valueOf(salarioMax));

            if (idCargoPadre == null || idCargoPadre.trim().isEmpty()) {
                sentencia.setNull(5, Types.VARCHAR);
            } else {
                sentencia.setString(5, idCargoPadre);
            }

            sentencia.setString(6, nombreUsuario);
            sentencia.execute();
        }
    }
}
