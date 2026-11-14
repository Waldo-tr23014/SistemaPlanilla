
package controllers;

import dao.PrestamoDAO;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
import models.Sesion;
import models.Usuario;

public class PrestamoController {

    private final PrestamoDAO prestamoDAO = new PrestamoDAO();

    private Usuario validarSesion(String permiso) {

        Usuario usuarioActual = SesionUsuario.getUsuarioActual();

        if (usuarioActual == null) {
            throw new SecurityException("No hay una sesión activa.");
        }

        if (!SesionUsuario.tienePermiso(permiso)) {
            throw new SecurityException("No tienes permiso para realizar esta operación.");
        }

        return usuarioActual;
    }

    public void registrarPrestamo(String nombre, String dui, BigDecimal monto,
            BigDecimal tasa, Date fechaSolicitud, Date fechaDesembolso)
            throws SQLException {

        Usuario usuario = validarSesion("ADMINISTRAR_PRESTAMOS");

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Debes ingresar el nombre del empleado.");
        }

        if (dui == null || dui.trim().isEmpty()) {
            throw new IllegalArgumentException("Debes ingresar el DUI del empleado.");
        }

        if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El monto del préstamo debe ser mayor a cero.");
        }

        if (tasa == null || tasa.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("La tasa de interés no puede ser negativa.");
        }

        if (fechaSolicitud == null || fechaDesembolso == null) {
            throw new IllegalArgumentException("Debes seleccionar ambas fechas.");
        }

        if (!fechaSolicitud.before(fechaDesembolso)) {
            throw new IllegalArgumentException("La fecha de solicitud debe ser anterior a la fecha de desembolso.");
        }

        prestamoDAO.registrarPrestamo(
                nombre.trim(),
                dui.trim(),
                monto,
                tasa,
                fechaSolicitud,
                fechaDesembolso,
                usuario.getNombreUsuario()
        );
    }

    public List<Object[]> listarPrestamos(String dui, String nombre,
            String estado) throws SQLException {

        validarSesion("CONSULTAR_PRESTAMOS");

        if (dui == null || dui.trim().isEmpty()) {
            throw new IllegalArgumentException("Debes ingresar el DUI del empleado.");
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Debes ingresar el nombre del empleado.");
        }

        return prestamoDAO.listarPrestamos(
                dui.trim(),
                nombre.trim(),
                estado
        );
    }

    public List<Object[]> listarCuotas(String idPrestamo) throws SQLException {

        validarSesion("CONSULTAR_PRESTAMOS");

        if (idPrestamo == null || idPrestamo.trim().isEmpty()) {
            throw new IllegalArgumentException("No se recibió el ID del préstamo.");
        }

        return prestamoDAO.listarCuotas(idPrestamo.trim());
    }
}
