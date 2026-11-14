/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import controllers.Conexion;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
/**
 *
 * @author ricardo
 */
public class CargoDAO {
    public String agregarCargos(String nombreUsuarioActual, String nombreCar, double salarioMin, double salarioMax, String cargoPadre) throws SQLException{
        String sql = "{CALL dbo.sp_registrar_cargo(?, ?, ?, ?, ?)}";
        
        try (Connection conexion = Conexion.conectar(); CallableStatement sentencia = conexion.prepareCall(sql)){
            sentencia.setString(1, nombreCar);
            sentencia.setDouble(2, salarioMin);
            sentencia.setDouble(3, salarioMax);
            sentencia.setString(4, cargoPadre);
            sentencia.setString(5, nombreUsuarioActual);
            
            try (ResultSet resultado = sentencia.executeQuery()) {

                if (resultado.next()) {
                    return resultado.getString("Se ha ingreado un cargo");
                }
            }
        }
        throw new SQLException("No se pudo obtener el identificador de cargos");
    }
}
