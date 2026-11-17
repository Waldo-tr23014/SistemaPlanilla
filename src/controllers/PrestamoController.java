
package controllers;

import dao.PrestamoDAO;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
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

 
    public void registrarPrestamo(
            String nombre,
            String dui,
            BigDecimal monto,
            BigDecimal tasa,
            int numeroCuotas,
            Date fechaSolicitud,
            Date fechaDesembolso
    ) throws SQLException {

        Usuario usuario = validarSesion("ADMINISTRAR_PRESTAMOS");

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debes ingresar el nombre del empleado."
            );
        }

        if (dui == null || dui.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debes ingresar el DUI del empleado."
            );
        }

        if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "El monto del préstamo debe ser mayor a cero."
            );
        }

        if (tasa == null || tasa.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "La tasa de interés no puede ser negativa."
            );
        }

        if (numeroCuotas <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad de cuotas debe ser mayor que cero."
            );
        }

        if (fechaSolicitud == null || fechaDesembolso == null) {
            throw new IllegalArgumentException(
                    "Debes seleccionar ambas fechas."
            );
        }

        if (!fechaSolicitud.before(fechaDesembolso)) {
            throw new IllegalArgumentException(
                    "La fecha de solicitud debe ser anterior a la fecha de desembolso."
            );
        }

        prestamoDAO.registrarPrestamo(
                nombre.trim(),
                dui.trim(),
                monto,
                tasa,
                numeroCuotas,
                fechaSolicitud,
                fechaDesembolso,
                usuario.getNombreUsuario()
        );
    }

 
    public List<Object[]> listarPrestamos(
            String dui,
            String nombre,
            String estado
    ) throws SQLException {

        // Validar sesión y permisos
        validarSesion("CONSULTAR_PRESTAMOS");

        // Preparar los filtros opcionales
        String filtroDui =
            dui == null || dui.isBlank()
                ? null : dui.trim();

        String filtroNombre =
            nombre == null || nombre.isBlank()
                ? null : nombre.trim();

        String filtroEstado =
            estado == null || estado.isBlank()
                ? null : estado.trim();

        if (filtroEstado != null &&
            (filtroEstado.equalsIgnoreCase("Todos") ||
             filtroEstado.equalsIgnoreCase("Todas"))) {

            filtroEstado = null;
        }

        // Llamar al DAO
        return prestamoDAO.listarPrestamos(
            filtroDui,
            filtroNombre,
            filtroEstado
        );
    }

    
    public void cargarPrestamos(
            JTable tabla,
            String dui,
            String nombre,
            String estado
    ) throws SQLException {

        // 1. Consultar préstamos
        List<Object[]> lista =
            listarPrestamos(dui, nombre, estado);

        // 2. Obtener el modelo existente
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();

        // 3. Validar las columnas
        if (modelo.getColumnCount() != 9) {
            throw new IllegalStateException(
                "La tabla de préstamos debe tener 9 columnas."
            );
        }

        // 4. Limpiar registros anteriores
        modelo.setRowCount(0);

        // 5. Agregar los préstamos
        for (Object[] prestamo : lista) {
            modelo.addRow(prestamo);
        }
    }

    public List<Object[]> listarCuotas(String idPrestamo) throws SQLException {

        validarSesion("CONSULTAR_PRESTAMOS");

        if (idPrestamo == null || idPrestamo.trim().isEmpty()) {
            throw new IllegalArgumentException("No se recibió el ID del préstamo.");
        }

        return prestamoDAO.listarCuotas(idPrestamo.trim());
    }
}
