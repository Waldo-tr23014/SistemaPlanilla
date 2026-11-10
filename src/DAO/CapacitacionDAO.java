/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import controllers.Conexion;
import models.Capacitacion;
import java.sql.*;
/**
 *
 * @author hecto
 */
public class CapacitacionDAO {
    Connection con;
    private String ultimoError = "";

    public CapacitacionDAO() {
     try {
        con = Conexion.conectar();
    } catch (SQLException e) {
        ultimoError = e.getMessage();
    }
    }

    public String getUltimoError() { return ultimoError; }

    public boolean insertar(Capacitacion c) {
        try {
            CallableStatement cs = con.prepareCall("{call sp_Capacitacion_Registrar(?, ?, ?, ?)}");
            cs.setString(1, c.getNombre());
            cs.setString(2, c.getDescripcion());
            cs.setInt(3, c.getDuracion());
            cs.setString(4, c.getInstitucion());
            cs.execute();
            return true;
        } catch (Exception e) {
            ultimoError = e.getMessage();
            System.out.println("ERROR INSERT: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Capacitacion c) {
        try {
            CallableStatement cs = con.prepareCall("{call sp_Capacitacion_Modificar(?, ?, ?, ?, ?)}");
            cs.setString(1, c.getIdCapacitacion());
            cs.setString(2, c.getNombre());
            cs.setString(3, c.getDescripcion());
            cs.setInt(4, c.getDuracion());
            cs.setString(5, c.getInstitucion());
            cs.execute();
            return true;
        } catch (Exception e) {
            ultimoError = e.getMessage();
            System.out.println("ERROR ACTUALIZAR: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String id) {
        try {
            CallableStatement cs = con.prepareCall("{call sp_Capacitacion_Eliminar(?)}");
            cs.setString(1, id);
            cs.execute();
            return true;
        } catch (Exception e) {
            ultimoError = e.getMessage();
            System.out.println("ERROR ELIMINAR: " + e.getMessage());
            return false;
        }
    }

    public ResultSet listar(String busqueda) {
        try {
            CallableStatement cs = con.prepareCall("{call sp_Capacitacion_Consultar(?)}");
            cs.setString(1, busqueda);
            return cs.executeQuery();
        } catch (Exception e) {
            ultimoError = e.getMessage();
            System.out.println("ERROR LISTAR CAPACITACIONES: " + e.getMessage());
            return null;
        }
    }

    public ResultSet obtener(String id) {
        try {
            CallableStatement cs = con.prepareCall("{call sp_Capacitacion_Obtener(?)}");
            cs.setString(1, id);
            return cs.executeQuery();
        } catch (Exception e) {
            ultimoError = e.getMessage();
            return null;
        }
    }

    public ResultSet listarCombo() {
        try {
            return con.prepareCall("{call sp_Capacitacion_Listar}").executeQuery();
        } catch (Exception e) {
            ultimoError = e.getMessage();
            return null;
        }
    }
}
