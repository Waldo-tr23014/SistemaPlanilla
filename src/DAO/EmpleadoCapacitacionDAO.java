/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import controllers.Conexion;
import models.EmpleadoCapacitacion;
import java.sql.*;
import java.time.LocalDate;
/**
 *
 * @author hecto
 */
public class EmpleadoCapacitacionDAO {
    Connection con;
    private String ultimoError = "";

    public EmpleadoCapacitacionDAO() {
     try {
        con = Conexion.conectar();
    } catch (SQLException e) {
        ultimoError = e.getMessage();
    }
    }

    public String getUltimoError() { return ultimoError; }

    private void setFecha(CallableStatement cs, int pos, LocalDate f) throws SQLException {
        if (f == null) cs.setNull(pos, Types.DATE);
        else cs.setDate(pos, java.sql.Date.valueOf(f));
    }

    private void setNota(CallableStatement cs, int pos, java.math.BigDecimal n) throws SQLException {
        if (n == null) cs.setNull(pos, Types.DECIMAL);
        else cs.setBigDecimal(pos, n);
    }

    public boolean asignar(EmpleadoCapacitacion ec) {
        try {
            CallableStatement cs = con.prepareCall(
                "{call sp_CapacitacionEmpleado_Asignar(?, ?, ?, ?, ?, ?, ?)}");
            cs.setString(1, ec.getIdCapacitacion());
            cs.setString(2, ec.getIdEmpleado());
            setFecha(cs, 3, ec.getFechaComienzo());
            setFecha(cs, 4, ec.getFechaFinalizacion());
            setNota(cs, 5, ec.getCalificacion());
            cs.setString(6, ec.getResultado());
            cs.setString(7, ec.getObservaciones());
            cs.execute();
            return true;
        } catch (Exception e) {
            ultimoError = e.getMessage();
            System.out.println("ERROR ASIGNAR: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(EmpleadoCapacitacion ec) {
        try {
            CallableStatement cs = con.prepareCall(
                "{call sp_CapacitacionEmpleado_Modificar(?, ?, ?, ?, ?, ?)}");
            cs.setString(1, ec.getIdEmpleadoCapacitacion());
            setFecha(cs, 2, ec.getFechaComienzo());
            setFecha(cs, 3, ec.getFechaFinalizacion());
            setNota(cs, 4, ec.getCalificacion());
            cs.setString(5, ec.getResultado());
            cs.setString(6, ec.getObservaciones());
            cs.execute();
            return true;
        } catch (Exception e) {
            ultimoError = e.getMessage();
            System.out.println("ERROR ACTUALIZAR ASIGNACION: " + e.getMessage());
            return false;
        }
    }

    public ResultSet listarPorCapacitacion(String idCapacitacion) {
        try {
            CallableStatement cs = con.prepareCall("{call sp_CapacitacionEmpleado_PorCapacitacion(?)}");
            cs.setString(1, idCapacitacion);
            return cs.executeQuery();
        } catch (Exception e) {
            ultimoError = e.getMessage();
            return null;
        }
    }

    public ResultSet historial(String idEmpleado) {
        try {
            CallableStatement cs = con.prepareCall("{call sp_CapacitacionEmpleado_Historial(?)}");
            cs.setString(1, idEmpleado);
            return cs.executeQuery();
        } catch (Exception e) {
            ultimoError = e.getMessage();
            return null;
        }
    }

    public ResultSet buscarEmpleados(String busqueda) {
        try {
            CallableStatement cs = con.prepareCall("{call sp_Empleado_Buscar(?)}");
            cs.setString(1, busqueda);
            return cs.executeQuery();
        } catch (Exception e) {
            ultimoError = e.getMessage();
            return null;
        }
    }
}
