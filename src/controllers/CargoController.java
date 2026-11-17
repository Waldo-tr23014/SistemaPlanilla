
package controllers;

import dao.CargoDAO;
import java.sql.SQLException;
import java.util.List;
import models.Usuario;

public class CargoController {

    private final CargoDAO cargo = new CargoDAO();

    public String agregarCargo(String nombreCar, double salarioMin,
            double salarioMax, String cargoPadre) throws SQLException {

        Usuario usuarioActual = SesionUsuario.getUsuarioActual();

        if (usuarioActual == null) {
            throw new SecurityException("No existe una sesión activa.");
        }

        if (!SesionUsuario.tienePermiso("ADMINISTRAR_CARGOS")) {
            throw new SecurityException("No tiene permiso para registrar cargos.");
        }

        validarDatos(nombreCar, salarioMin, salarioMax);

        return cargo.agregarCargos(
                usuarioActual.getNombreUsuario(),
                nombreCar.trim(),
                salarioMin,
                salarioMax,
                cargoPadre
        );
    }

    public List<Object[]> listarCargos() throws SQLException {
        Usuario usuarioActual = SesionUsuario.getUsuarioActual();

        if (usuarioActual == null) {
            throw new SecurityException("No existe una sesión activa.");
        }

        /*if (!SesionUsuario.tienePermiso("ADMINISTRAR_CARGOS")) {
            throw new SecurityException("No tiene permiso para consultar cargos.");
        }*/

        return cargo.listarCargos();
    }

    public void modificarCargo(String idCargo, String nombreCar,
            double salarioMin, double salarioMax, String cargoPadre)
            throws SQLException {

        Usuario usuarioActual = SesionUsuario.getUsuarioActual();

        if (usuarioActual == null) {
            throw new SecurityException("No existe una sesión activa.");
        }

        if (!SesionUsuario.tienePermiso("ADMINISTRAR_CARGOS")) {
            throw new SecurityException("No tiene permiso para modificar cargos.");
        }

        if (idCargo == null || idCargo.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe seleccionar un cargo.");
        }

        validarDatos(nombreCar, salarioMin, salarioMax);

        cargo.modificarCargo(
                idCargo,
                nombreCar.trim(),
                salarioMin,
                salarioMax,
                cargoPadre,
                usuarioActual.getNombreUsuario()
        );
    }

    private void validarDatos(String nombreCar, double salarioMin,
            double salarioMax) {

        if (nombreCar == null || nombreCar.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar un nombre.");
        }

        if (salarioMin <= 0 || salarioMax <= 0 || salarioMin > salarioMax) {
            throw new IllegalArgumentException(
                    "Debe ingresar valores válidos para los salarios."
            );
        }
    }
}
