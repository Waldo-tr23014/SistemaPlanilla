/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import models.DetallePlanilla;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author waldi
 */
public class DetallePlanillaDAO {
        private final Connection conexion;

    // Recibimos la conexión por constructor
    public DetallePlanillaDAO(Connection conexion) {
        this.conexion = java.util.Objects.requireNonNull(
            conexion, "La conexión no puede ser null"
        );
    }

    // 1. LISTAR TODOS LOS DETALLES

    public List<DetallePlanilla> listarDetalles()
            throws SQLException {

        List<DetallePlanilla> lista = new ArrayList<>();

        String sql = """
            SELECT *
            FROM dbo.vw_DetallePlanillas
            ORDER BY id_planilla ASC, id_empleado ASC
            """;

        try (PreparedStatement ps =
                conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(convertirDetalle(rs));
            }
        }

        return lista;
    }

    // 2. LISTAR DETALLES POR ID DE PLANILLA

    public List<DetallePlanilla> listarDetalles(
            String idPlanilla
    ) throws SQLException {

        if (idPlanilla == null ||
            idPlanilla.isBlank()) {

            throw new IllegalArgumentException(
                "Debe proporcionar un ID de planilla."
            );
        }

        List<DetallePlanilla> lista = new ArrayList<>();

        String sql = """
            SELECT *
            FROM dbo.vw_DetallePlanillas
            WHERE id_planilla = ?
            ORDER BY id_empleado ASC
            """;

        try (PreparedStatement ps =
                conexion.prepareStatement(sql)) {

            ps.setString(1, idPlanilla.trim());

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    lista.add(convertirDetalle(rs));
                }
            }
        }

        return lista;
    }

    // 3. CONVERTIR RESULTSET EN DETALLEPLANILLA

    private DetallePlanilla convertirDetalle(
            ResultSet rs
    ) throws SQLException {

        // Crear objeto con sus dos claves primarias
        DetallePlanilla detalle = new DetallePlanilla(
            rs.getString("id_empleado"),
            rs.getString("id_planilla")
        );

        // Datos adicionales de la vista
        detalle.setNombre_empleado(
            rs.getString("nombre_empleado")
        );

        detalle.setPeriodo(
            rs.getString("periodo")
        );

        detalle.setFecha_inicio(
            rs.getDate("fecha_inicio").toLocalDate()
        );

        detalle.setFecha_fin(
            rs.getDate("fecha_fin").toLocalDate()
        );

        detalle.setEstado_planilla(
            rs.getString("estado_planilla")
        );

        // Minutos ordinarios y salario devengado
        detalle.setMinutos_trabajados(
            rs.getInt("minutos_trabajados")
        );

        detalle.setSalario_devengado(
            rs.getBigDecimal("salario_devengado")
        );

        // Horas extraordinarias
        detalle.setMinutos_extra(
            rs.getInt("minutos_extra")
        );

        detalle.setPago_horas_extra(
            rs.getBigDecimal("pago_horas_extra")
        );

        // Nocturnidad
        detalle.setMinutos_nocturnos(
            rs.getInt("minutos_nocturnos")
        );

        detalle.setPago_nocturnidad(
            rs.getBigDecimal("pago_nocturnidad")
        );

        // Bonificaciones e incapacidad
        detalle.setBonificaciones(
            rs.getBigDecimal("bonificaciones")
        );

        detalle.setPago_incapacidad(
            rs.getBigDecimal("pago_incapacidad")
        );

        // Descuentos
        detalle.setRetencion_renta(
            rs.getBigDecimal("retencion_renta")
        );

        detalle.setDescuento_prestamo(
            rs.getBigDecimal("descuento_prestamo")
        );

        detalle.setDescuento_anticipo(
            rs.getBigDecimal("descuento_anticipo")
        );

        detalle.setDescuento_isss(
            rs.getBigDecimal("descuento_isss")
        );

        detalle.setDescuento_afp(
            rs.getBigDecimal("descuento_afp")
        );

        // Salario neto
        detalle.setSalario_neto(
            rs.getBigDecimal("salario_neto")
        );

        return detalle;
    }
}
