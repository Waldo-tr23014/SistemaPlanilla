/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import models.Planilla;
/**
 *
 * @author waldir
 */
public class PlanillaDAO {
    
    private final Connection conexion;

    public PlanillaDAO(Connection conexion) {
        this.conexion = Objects.requireNonNull(
            conexion, "La conexión no puede ser null"
        );
    }

    // 1. REGISTRAR Y GENERAR PLANILLA

    public int registrarPlanilla(
            Planilla planilla,
            String idUsuario,
            String idRol
    ) throws SQLException {

        String sql =
            "{call dbo.sp_registrar_planilla(?, ?, ?, ?, ?, ?)}";

        try (CallableStatement cs =
                conexion.prepareCall(sql)) {

            cs.setString(1, idUsuario);
            cs.setString(2, idRol);
            cs.setString(3, planilla.getId_planilla());

            cs.setDate(4, Date.valueOf(
                planilla.getFecha_inicio()
            ));

            cs.setDate(5, Date.valueOf(
                planilla.getFecha_fin()
            ));

            cs.setString(6, planilla.getPeriodo());

            // El SP devuelve empleados_procesados
            boolean hayResultado = cs.execute();

            while (!hayResultado &&
                   cs.getUpdateCount() != -1) {
                hayResultado = cs.getMoreResults();
            }

            if (hayResultado) {
                try (ResultSet rs = cs.getResultSet()) {
                    if (rs.next()) {
                        return rs.getInt(
                            "empleados_procesados"
                        );
                    }
                }
            }

            throw new SQLException(
                "El SP no devolvió la cantidad de empleados."
            );
        }
    }

    // 2. PAGAR PLANILLA

    public void pagarPlanilla(
            String idPlanilla,
            String idUsuario,
            String idRol
    ) throws SQLException {

        String sql =
            "{call dbo.sp_pagar_planilla(?, ?, ?)}";

        try (CallableStatement cs =
                conexion.prepareCall(sql)) {

            cs.setString(1, idUsuario);
            cs.setString(2, idRol);
            cs.setString(3, idPlanilla);

            cs.execute();
        }
    }

    // 3. ANULAR PLANILLA

    public void anularPlanilla(
            String idPlanilla,
            String idUsuario,
            String idRol
    ) throws SQLException {

        String sql =
            "{call dbo.sp_anular_planilla(?, ?, ?)}";

        try (CallableStatement cs =
                conexion.prepareCall(sql)) {

            cs.setString(1, idUsuario);
            cs.setString(2, idRol);
            cs.setString(3, idPlanilla);

            cs.execute();
        }
    }

    // 4. CONSULTAR VISTA CON FILTRO OPCIONAL

    
    
    public List<Planilla> listarPlanillas(String busqueda)
            throws SQLException {

        return listarPlanillas(busqueda, null, null, null);
    }

    // Método con los cuatro filtros
    public List<Planilla> listarPlanillas(
            String idPlanilla,
            LocalDate desde,
            LocalDate hasta,
            String estado
    ) throws SQLException {

        List<Planilla> lista = new ArrayList<>();

        String idFiltro = idPlanilla == null
                ? "" : idPlanilla.trim();

        
        String estadoFiltro = estado == null
                ? "" : estado.trim();

        if (estadoFiltro.equalsIgnoreCase("Todas") ||
            estadoFiltro.equalsIgnoreCase("Todos") ||
            estadoFiltro.equalsIgnoreCase("Todos los estados")) {

            estadoFiltro = "";
        }


        StringBuilder sql = new StringBuilder("""
            SELECT
                id_planilla,
                fecha_inicio,
                fecha_fin,
                periodo,
                fecha_generacion,
                fecha_pago,
                estado,
                total_empleados,
                total_planilla
            FROM dbo.vw_ResumenPlanillas
            WHERE 1 = 1
            """);

        // Agregar únicamente los filtros utilizados
        if (!idFiltro.isEmpty()) {
            sql.append(" AND id_planilla LIKE ?");
        }

        if (desde != null) {
            sql.append(" AND fecha_inicio >= ?");
        }

        if (hasta != null) {
            sql.append(" AND fecha_fin <= ?");
        }

        if (!estadoFiltro.isEmpty()) {
            sql.append(" AND estado = ?");
        }

        sql.append(" ORDER BY id_planilla ASC");

        try (PreparedStatement ps =
                conexion.prepareStatement(sql.toString())) {

            int parametro = 1;

            if (!idFiltro.isEmpty()) {
                ps.setString(parametro++, "%" + idFiltro + "%");
            }

            if (desde != null) {
                ps.setDate(parametro++, Date.valueOf(desde));
            }

            if (hasta != null) {
                ps.setDate(parametro++, Date.valueOf(hasta));
            }

            if (!estadoFiltro.isEmpty()) {
                ps.setString(parametro++, estadoFiltro);
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Planilla p = new Planilla(
                        rs.getString("id_planilla"),
                        rs.getDate("fecha_inicio").toLocalDate(),
                        rs.getDate("fecha_fin").toLocalDate(),
                        rs.getString("periodo")
                    );

                    Timestamp generacion =
                            rs.getTimestamp("fecha_generacion");

                    if (generacion != null) {
                        p.setFecha_generacion(
                            generacion.toLocalDateTime()
                        );
                    }

                    Date pago = rs.getDate("fecha_pago");

                    if (pago != null) {
                        p.setFecha_pago(pago.toLocalDate());
                    }

                    p.setEstado(rs.getString("estado"));

                    p.setTotal_empleados(
                        rs.getInt("total_empleados")
                    );

                    p.setTotal_planilla(
                        rs.getDouble("total_planilla")
                    );

                    lista.add(p);
                }
            }
        }

        return lista;
    }
}
