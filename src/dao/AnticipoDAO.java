
package dao;

import controllers.Conexion;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AnticipoDAO {

    public List<Object[]> listarAnticipos(String dui, String nombre) throws SQLException {
        List<Object[]> anticipos = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             CallableStatement cs = conexion.prepareCall("{CALL dbo.sp_listar_anticipos(?, ?)}")) {

            cs.setString(1, dui);
            cs.setString(2, nombre);

            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    Object[] anticipo = {
                        rs.getString("ID"),
                        rs.getBigDecimal("Monto anticipo"),
                        rs.getObject("Fecha de solicitud"),
                        rs.getString("Estado")
                    };

                    anticipos.add(anticipo);
                }
            }
        }

        return anticipos;
    }

    public void modificarAnticipo(String idAnticipo, String estado, String usuario) throws SQLException {
        try (Connection conexion = Conexion.conectar();
             CallableStatement cs = conexion.prepareCall("{CALL dbo.sp_modificar_anticipos(?, ?, ?)}")) {

            cs.setString(1, idAnticipo);
            cs.setString(2, estado);
            cs.setString(3, usuario);

            cs.execute();
        }
    }

    public void registrarAnticipo(String dui, String nombre, BigDecimal monto, String usuario) throws SQLException {
        try (Connection conexion = Conexion.conectar();
             CallableStatement cs = conexion.prepareCall("{CALL dbo.sp_registrar_anticipo(?, ?, ?, ?)}")) {

            cs.setString(1, dui);
            cs.setString(2, nombre);
            cs.setBigDecimal(3, monto);
            cs.setString(4, usuario);

            cs.execute();
        }
    }
}
