
package dao;

import controllers.Conexion;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class PrestamoDAO {

 
    public void registrarPrestamo(
            String nombre,
            String dui,
            BigDecimal monto,
            BigDecimal tasa,
            int numeroCuotas,
            Date fechaSolicitud,
            Date fechaDesembolso,
            String usuario
    ) throws SQLException {

        String sql = "{CALL dbo.sp_registrar_prestamo(?, ?, ?, ?, ?, ?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement cs = conexion.prepareCall(sql)) {

            cs.setString(1, nombre);
            cs.setString(2, dui);
            cs.setBigDecimal(3, monto);
            cs.setBigDecimal(4, tasa);
            cs.setInt(5, numeroCuotas);
            cs.setDate(6, fechaSolicitud);
            cs.setDate(7, fechaDesembolso);
            cs.setString(8, usuario);

            cs.execute();
        }
    }

 
    public List<Object[]> listarPrestamos(
            String dui,
            String nombre,
            String estado
    ) throws SQLException {

        List<Object[]> prestamos = new ArrayList<>();

        String sql =
            "{CALL dbo.sp_listar_prestamos(?, ?, ?)}";

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try (Connection conexion = Conexion.conectar();
             CallableStatement cs = conexion.prepareCall(sql)) {

            // Filtro DUI
            if (dui == null || dui.isBlank()) {
                cs.setNull(1, Types.VARCHAR);
            } else {
                cs.setString(1, dui.trim());
            }

            // Filtro nombre
            if (nombre == null || nombre.isBlank()) {
                cs.setNull(2, Types.VARCHAR);
            } else {
                cs.setString(2, nombre.trim());
            }

            // Filtro estado
            if (estado == null || estado.isBlank()
                    || estado.equalsIgnoreCase("Todos")) {

                cs.setNull(3, Types.VARCHAR);
            } else {
                cs.setString(3, estado.trim());
            }

            try (ResultSet rs = cs.executeQuery()) {

                while (rs.next()) {

                    Date fechaSolicitud =
                        rs.getDate("fecha_solicitud");

                    Date fechaAprobacion =
                        rs.getDate("fecha_aprobacion");

                    Date fechaDesembolso =
                        rs.getDate("fecha_desembolso");

                    Object[] fila = {

                        rs.getString("id_prestamo"),

                        rs.getString("id_empleado"),

                        rs.getBigDecimal("monto_prestado")
                            .doubleValue(),

                        rs.getInt("numero_cuotas"),

                        fechaSolicitud == null ? ""
                            : fechaSolicitud.toLocalDate()
                                .format(formato),

                        rs.getString("estado"),

                        fechaAprobacion == null ? ""
                            : fechaAprobacion.toLocalDate()
                                .format(formato),

                        fechaDesembolso == null ? ""
                            : fechaDesembolso.toLocalDate()
                                .format(formato),

                        rs.getBigDecimal("tasa_interes")
                            .doubleValue()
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
