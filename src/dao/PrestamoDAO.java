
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

public class PrestamoDAO {

    public void registrarPrestamo(String nombre, String dui, BigDecimal monto,
            BigDecimal tasa, Date fechaSolicitud, Date fechaDesembolso,
            String usuario) throws SQLException {

        String sql = "{CALL dbo.sp_registrar_prestamo(?, ?, ?, ?, ?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement cs = conexion.prepareCall(sql)) {

            cs.setString(1, nombre);
            cs.setString(2, dui);
            cs.setBigDecimal(3, monto);
            cs.setBigDecimal(4, tasa);
            cs.setDate(5, fechaSolicitud);
            cs.setDate(6, fechaDesembolso);
            cs.setString(7, usuario);

            cs.execute();
        }
    }

    public List<Object[]> listarPrestamos(String dui, String nombre,
            String estado) throws SQLException {

        List<Object[]> prestamos = new ArrayList<>();
        String sql = "{CALL dbo.sp_listar_prestamos(?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement cs = conexion.prepareCall(sql)) {

            cs.setString(1, dui);
            cs.setString(2, nombre);

            if (estado == null || estado.trim().isEmpty()) {
                cs.setNull(3, Types.VARCHAR);
            } else {
                cs.setString(3, estado);
            }

            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    Object[] fila = {
                        rs.getString("ID"),
                        rs.getBigDecimal("Monto prestado"),
                        rs.getBigDecimal("Monto pagado"),
                        rs.getBigDecimal("Saldo pendiente"),
                        rs.getBigDecimal("Tasa de interés"),
                        rs.getInt("Cuotas faltantes"),
                        rs.getBigDecimal("Cuota minima"),
                        rs.getDate("Febra de aprobación")
                    };

                    prestamos.add(fila);
                }
            }
        }

        return prestamos;
    }

    public List<Object[]> listarCuotas(String idPrestamo) throws SQLException {

        List<Object[]> cuotas = new ArrayList<>();
        String sql = "{CALL dbo.sp_listar_cuotas_por_prestamo(?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement cs = conexion.prepareCall(sql)) {

            cs.setString(1, idPrestamo);

            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    Object[] fila = {
                        rs.getInt("Número cuota"),
                        rs.getBigDecimal("Monto mínimo"),
                        rs.getDate("Fecha de vencimiento"),
                        rs.getString("Estado cuota")
                    };

                    cuotas.add(fila);
                }
            }
        }

        return cuotas;
    }
}
