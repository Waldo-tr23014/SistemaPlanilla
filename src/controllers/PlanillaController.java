/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;
import dao.PlanillaDAO;
import dao.RolDAO;
import models.Planilla;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import java.time.format.DateTimeFormatter;
import java.time.LocalDate;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author waldi
 */
public class PlanillaController {
    
    public int registrarPlanilla(
            Planilla planilla,
            String idUsuario,
            String idRol
    ) throws SQLException {

        // 1. Validar el objeto
        if (planilla == null) {
            throw new IllegalArgumentException(
                "Debe proporcionar los datos de la planilla."
            );
        }

        // 2. Validar ID
        if (planilla.getId_planilla() == null ||
            planilla.getId_planilla().isBlank()) {

            throw new IllegalArgumentException(
                "El ID de la planilla es obligatorio."
            );
        }

        if (planilla.getId_planilla().length() > 10) {
            throw new IllegalArgumentException(
                "El ID no puede superar 10 caracteres."
            );
        }

        // 3. Validar fechas
        if (planilla.getFecha_inicio() == null ||
            planilla.getFecha_fin() == null) {

            throw new IllegalArgumentException(
                "Debe ingresar ambas fechas."
            );
        }

        if (!planilla.getFecha_fin().isAfter(
                planilla.getFecha_inicio())) {

            throw new IllegalArgumentException(
                "La fecha de fin debe ser posterior "
                + "a la fecha de inicio."
            );
        }

        // 4. Validar periodo
        if (planilla.getPeriodo() == null ||
            planilla.getPeriodo().isBlank()) {

            throw new IllegalArgumentException(
                "El periodo es obligatorio."
            );
        }

        if (planilla.getPeriodo().length() > 50) {
            throw new IllegalArgumentException(
                "El periodo no puede superar 50 caracteres."
            );
        }

        // 5. Validar usuario y rol
        if (idUsuario == null || idUsuario.isBlank() ||
            idRol == null || idRol.isBlank()) {

            throw new IllegalArgumentException(
                "No hay una sesión de usuario válida."
            );
        }

        // 6. Ejecutar procedimiento almacenado
        try (Connection cn = Conexion.conectar()) {

            PlanillaDAO dao = new PlanillaDAO(cn);

            return dao.registrarPlanilla(
                planilla,
                idUsuario,
                idRol
            );
        }
    }
    //PAGAR PLANILLA
    public void pagarPlanilla(
            String idPlanilla,
            String idUsuario,
            String idRol
    ) throws SQLException {

        // 1. Validar que exista una planilla seleccionada
        if (idPlanilla == null ||
            idPlanilla.isBlank() ||
            idPlanilla.equalsIgnoreCase("Nada")) {

            throw new IllegalArgumentException(
                "Debe seleccionar una planilla para pagar."
            );
        }

        // 2. Validar usuario y rol
        if (idUsuario == null || idUsuario.isBlank() ||
            idRol == null || idRol.isBlank()) {

            throw new IllegalArgumentException(
                "No hay una sesión de usuario válida."
            );
        }

        // 3. Conectarse y ejecutar el DAO
        try (Connection cn = Conexion.conectar()) {

            PlanillaDAO dao = new PlanillaDAO(cn);

            dao.pagarPlanilla(
                idPlanilla,
                idUsuario,
                idRol
            );
        }
    }

    
    //ANULAR PLANILLA
    public void anularPlanilla(
            String idPlanilla,
            String idUsuario,
            String idRol
    ) throws SQLException {

        // Validar ID de planilla
        if (idPlanilla == null || idPlanilla.isBlank()) {
            throw new IllegalArgumentException(
                "Debe seleccionar una planilla para anular."
            );
        }

        // Validar usuario y rol
        if (idUsuario == null || idUsuario.isBlank() ||
            idRol == null || idRol.isBlank()) {

            throw new IllegalArgumentException(
                "No hay una sesión de usuario válida."
            );
        }

        // Ejecutar el procedimiento almacenado
        try (Connection cn = Conexion.conectar()) {

            PlanillaDAO dao = new PlanillaDAO(cn);

            dao.anularPlanilla(
                idPlanilla,
                idUsuario,
                idRol
            );
        }
    }

    //carga las planillas en la tabla
    public void cargarPlanillas(
            JTable tabla,
            String filtro
    ) throws SQLException {
        cargarPlanillas(tabla, filtro, null, null, null);
    }

    // permite cargar las planillas con filtros
    public void cargarPlanillas(
            JTable tabla,
            String idPlanilla,
            LocalDate desde,
            LocalDate hasta,
            String estado
    ) throws SQLException {
        
        // Verificar que exista una sesión activa
        if (SesionUsuario.getUsuarioActual() == null) {
            throw new SecurityException(
                    "No existe una sesión activa."
            );
        }
        
        List<Planilla> lista;

        try (Connection cn = Conexion.conectar()) {

            PlanillaDAO dao = new PlanillaDAO(cn);

            lista = dao.listarPlanillas(
                idPlanilla, desde, hasta, estado
            );
        }

        DefaultTableModel modelo =
                (DefaultTableModel) tabla.getModel();

        modelo.setRowCount(0);

        DateTimeFormatter formatoFecha =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        DateTimeFormatter formatoFechaHora =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        for (Planilla p : lista) {

            Object[] fila = {
                p.getId_planilla(),

                p.getFecha_inicio().format(formatoFecha),

                p.getFecha_fin().format(formatoFecha),

                p.getPeriodo(),

                p.getFecha_generacion() != null
                    ? p.getFecha_generacion()
                        .format(formatoFechaHora)
                    : "",

                p.getFecha_pago() != null
                    ? p.getFecha_pago().format(formatoFecha)
                    : "",

                p.getEstado(),

                p.getTotal_empleados(),

                p.getTotal_planilla()
            };

            modelo.addRow(fila);
        }
    }
    
    //BUSCAR PLANILLA
    
    public Planilla buscarPlanillaPorId(
            String idPlanilla
    ) throws SQLException {

        if (idPlanilla == null || idPlanilla.isBlank()) {
            throw new IllegalArgumentException(
                "Debe ingresar un ID de planilla."
            );
        }

        try (Connection cn = Conexion.conectar()) {

            PlanillaDAO dao = new PlanillaDAO(cn);

            List<Planilla> planillas =
                    dao.listarPlanillas(idPlanilla.trim());

            // Buscar coincidencia exacta
            for (Planilla p : planillas) {

                if (p.getId_planilla().equalsIgnoreCase(
                        idPlanilla.trim())) {

                    return p;
                }
            }
        }

        // No se encontró ninguna planilla
        return null;
    }
}
