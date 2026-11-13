/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 *
 * @author waldir
 */
public class Conexion {
    
    // Datos de conexion a SQL Server
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=SistemaPlanilla;encrypt=true;trustServerCertificate=true";
    private static final String user = "planilla_app";
    private static final String password = "andersito07!";


    // Metodo para establecer la conexion
    public static Connection conectar()
            throws SQLException {

        return DriverManager.getConnection(URL,user,password);
    }

    // Prueba de conexion
    public static void main(String[] args) {

        String sql = "SELECT * FROM Departamento";

        try (
            Connection cn = conectar();
            PreparedStatement ps =
                    cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            System.out.println("Conexion exitosa!");

            while (rs.next()) {
                System.out.println(
                    "ID: " + rs.getString("id_departamento")
                );

                System.out.println(
                    "Nombre: " + rs.getString("nombre_departamento")
                );
                
                System.out.println(
                    "Descripcion" + rs.getString("descripcion")
                );
            }

        } catch (SQLException e) {

            System.out.println("Error de conexion:");
            System.out.println(e.getMessage());
        }
    }
}

