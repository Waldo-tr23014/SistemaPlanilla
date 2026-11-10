/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import controllers.Conexion;
import models.Asistencia;
import java.sql.*;
import java.time.LocalDate;
import java.sql.SQLException;
import java.time.LocalDateTime;

/**
 *
 * @author hecto
 */
public class AsistenciaDAO {
    
    Connection con;
    private String ultimoError = "";

    public AsistenciaDAO() {
    try {
        con = Conexion.conectar();
    } catch (SQLException e) {
        ultimoError = e.getMessage();
    }
    }

    public String getUltimoError() { return ultimoError; }

    public boolean insertar(Asistencia a) {
        try {
            CallableStatement cs = con.prepareCall("{call sp_Asistencia_Registrar(?, ?, ?, ?, ?)}");
            cs.setString(1, a.getIdEmpleado());
            cs.setString(2, a.getIdTipoJornada());
            cs.setTimestamp(3, Timestamp.valueOf(a.getHoraEntrada()));
            cs.setTimestamp(4, Timestamp.valueOf(a.getHoraSalida()));
            cs.setString(5, a.getObservacion());
            cs.execute();
            return true;
        } catch (Exception e) {
            ultimoError = e.getMessage();
            System.out.println("ERROR INSERT: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Asistencia a, boolean tienePermiso) {
        try {
            CallableStatement cs = con.prepareCall("{call sp_Asistencia_Modificar(?, ?, ?, ?, ?, ?)}");
            cs.setString(1, a.getIdAsistencia());
            cs.setString(2, a.getIdTipoJornada());
            cs.setTimestamp(3, Timestamp.valueOf(a.getHoraEntrada()));
            cs.setTimestamp(4, Timestamp.valueOf(a.getHoraSalida()));
            cs.setString(5, a.getObservacion());
            cs.setBoolean(6, tienePermiso);
            cs.execute();
            return true;
        } catch (Exception e) {
            ultimoError = e.getMessage();
            System.out.println("ERROR ACTUALIZAR: " + e.getMessage());
            return false;
        }
    }

    public ResultSet listar(String busqueda, LocalDate desde, LocalDate hasta) {
        try {
            CallableStatement cs = con.prepareCall("{call sp_Asistencia_Consultar(?, ?, ?)}");
            cs.setString(1, busqueda);
            cs.setDate(2, java.sql.Date.valueOf(desde));
            cs.setDate(3, java.sql.Date.valueOf(hasta));
            return cs.executeQuery();
        } catch (Exception e) {
            ultimoError = e.getMessage();
            System.out.println("ERROR LISTAR ASISTENCIAS: " + e.getMessage());
            return null;
        }
    }

    public ResultSet obtener(String idAsistencia) {
        try {
            CallableStatement cs = con.prepareCall("{call sp_Asistencia_Obtener(?)}");
            cs.setString(1, idAsistencia);
            return cs.executeQuery();
        } catch (Exception e) {
            ultimoError = e.getMessage();
            return null;
        }
    }

    public ResultSet horasPlanilla(LocalDate desde, LocalDate hasta, String idEmpleado) {
        try {
            CallableStatement cs = con.prepareCall("{call sp_Asistencia_HorasPlanilla(?, ?, ?)}");
            cs.setDate(1, java.sql.Date.valueOf(desde));
            cs.setDate(2, java.sql.Date.valueOf(hasta));
            cs.setString(3, idEmpleado);
            return cs.executeQuery();
        } catch (Exception e) {
            ultimoError = e.getMessage();
            return null;
        }
    }

    public ResultSet listarEmpleados() {
        try {
            return con.prepareCall("{call sp_Empleado_Listar}").executeQuery();
        } catch (Exception e) {
            ultimoError = e.getMessage();
            return null;
        }
    }

    public ResultSet listarTiposJornada() {
        try {
            return con.prepareCall("{call sp_TipoJornada_Listar}").executeQuery();
        } catch (Exception e) {
            ultimoError = e.getMessage();
            return null;
        }
    }
}
