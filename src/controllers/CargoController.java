/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;
import dao.CargoDAO;
import java.sql.SQLException;
import models.Usuario;
/**
 *
 * @author ricardo
 */
public class CargoController {
    private final CargoDAO cargo = new CargoDAO();
    
    public String agregarCargo(String nombreCar,  double salarioMin, double salarioMax, String cargoPadre) throws SQLException{
        Usuario usuarioActual = SesionUsuario.getUsuarioActual();
        
        if (usuarioActual == null) {
            throw new SecurityException(
                    "No existe una sesión activa."
            );
        }
        if (!SesionUsuario.tienePermiso("ADMINISTRAR_CARGOS")) {
            throw new SecurityException(
                    "No tiene permiso para registrar contratos."
            );
        }
        
        if (nombreCar == null) {
            throw new IllegalArgumentException(
                    "Debe ingresar un nombre."
            );
        }

        if ((salarioMin<=0 || salarioMax<=0) || salarioMin>=salarioMax){
            throw new IllegalArgumentException("Debe ingresar un valor admitible para los salarios");
        }

        return cargo.agregarCargos(usuarioActual.getNombreUsuario(), nombreCar, salarioMin, salarioMax, cargoPadre);
    }
    
}
