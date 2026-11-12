/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;
import dao.DetallePlanillaDAO;
import models.DetallePlanilla;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.time.format.DateTimeFormatter;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author waldi
 */
public class DetallePlanillaController {
    
    // 1. CARGAR TODOS LOS DETALLES

    public void cargarDetalles(
            JTable tabla
    ) throws SQLException {

        List<DetallePlanilla> lista;

        try (Connection cn = Conexion.conectar()) {

            DetallePlanillaDAO dao =
                new DetallePlanillaDAO(cn);

            lista = dao.listarDetalles();
        }

        llenarTabla(tabla, lista);
    }

    // 2. CARGAR DETALLES POR ID DE PLANILLA

    public void cargarDetalles(
            JTable tabla,
            String idPlanilla
    ) throws SQLException {

        if (idPlanilla == null ||
            idPlanilla.isBlank()) {

            throw new IllegalArgumentException(
                "Debe proporcionar un ID de planilla."
            );
        }

        List<DetallePlanilla> lista;

        try (Connection cn = Conexion.conectar()) {

            DetallePlanillaDAO dao =
                new DetallePlanillaDAO(cn);

            lista = dao.listarDetalles(
                idPlanilla.trim()
            );
        }

        llenarTabla(tabla, lista);
    }

    // 3. LLENAR EL JTABLE

    private void llenarTabla(
        JTable tabla,
        List<DetallePlanilla> lista
    ) {

        // Obtener el modelo existente de NetBeans
        DefaultTableModel modelo =
            (DefaultTableModel) tabla.getModel();

        // Verificar cantidad de columnas
        if (modelo.getColumnCount() != 16) {
            throw new IllegalStateException(
                "La tabla debe tener 16 columnas."
            );
        }

        // Limpiar registros anteriores
        modelo.setRowCount(0);

        // Recorrer todos los detalles
        for (DetallePlanilla d : lista) {

            Object[] fila = {

                // Identificación del empleado
                d.getId_empleado(),
                d.getNombre_empleado(),

                // Salario devengado
                d.getMinutos_trabajados(),
                d.getSalario_devengado().doubleValue(),

                // Horas extraordinarias
                d.getMinutos_extra(),
                d.getPago_horas_extra().doubleValue(),

                // Horas nocturnas
                d.getMinutos_nocturnos(),
                d.getPago_nocturnidad().doubleValue(),

                // Bonificaciones
                d.getBonificaciones().doubleValue(),

                // Descuentos
                d.getRetencion_renta().doubleValue(),
                d.getDescuento_prestamo().doubleValue(),
                d.getDescuento_anticipo().doubleValue(),
                d.getDescuento_isss().doubleValue(),
                d.getDescuento_afp().doubleValue(),

                // Pago por incapacidad
                d.getPago_incapacidad().doubleValue(),

                // Salario neto
                d.getSalario_neto().doubleValue()
            };

            // Agregar detalle a la tabla
            modelo.addRow(fila);
        }
    }
}
