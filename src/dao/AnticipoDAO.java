
package dao;

import controllers.Conexion;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.Date;
import java.sql.Types;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;

public class AnticipoDAO {


    public List<Object[]> listarAnticipos(
            String dui,
            String nombre
    ) throws SQLException {

        List<Object[]> anticipos = new ArrayList<>();

        String sql = "{CALL dbo.sp_listar_anticipos(?, ?)}";

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try (Connection conexion = Conexion.conectar();
             CallableStatement cs = conexion.prepareCall(sql)) {

            // DUI opcional
            if (dui == null || dui.isBlank()) {
                cs.setNull(1, Types.VARCHAR);
            } else {
                cs.setString(1, dui.trim());
            }

            // Nombre opcional
            if (nombre == null || nombre.isBlank()) {
                cs.setNull(2, Types.VARCHAR);
            } else {
                cs.setString(2, nombre.trim());
            }

            try (ResultSet rs = cs.executeQuery()) {

                while (rs.next()) {

                    Date fechaSolicitud =
                            rs.getDate("fecha_solicitud");

                    BigDecimal monto =
                            rs.getBigDecimal("monto");

                    Object[] anticipo = {
                        rs.getString("id_anticipo"),
                        rs.getString("id_empleado"),

                        monto == null
                            ? null : monto.doubleValue(),

                        fechaSolicitud == null
                            ? "" : fechaSolicitud.toLocalDate()
                                  .format(formato),

                        rs.getString("estado")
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
