
package controllers;

import dao.AnticipoDAO;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import models.Sesion;
import models.Usuario;

public class AnticipoController {

    private final AnticipoDAO anticipoDAO = new AnticipoDAO();


    public List<Object[]> consultarAnticipos(
            String dui,
            String nombre
    ) throws SQLException {

        validarSesion();

        if (!SesionUsuario.tienePermiso("CONSULTAR_ANTICIPOS")) {
            throw new SecurityException(
                "No tienes permisos para consultar anticipos."
            );
        }

        String filtroDui =
                dui == null ? "" : dui.trim();

        String filtroNombre =
                nombre == null ? "" : nombre.trim();

        // Validar longitudes
        if (filtroDui.length() > 20) {
            throw new IllegalArgumentException(
                "El DUI no puede superar 20 caracteres."
            );
        }

        if (filtroNombre.length() > 100) {
            throw new IllegalArgumentException(
                "El nombre no puede superar 100 caracteres."
            );
        }

        return anticipoDAO.listarAnticipos(
            filtroDui,
            filtroNombre
        );
    }
    
    
    public void cargarAnticipos(
            JTable tabla,
            String dui,
            String nombre
    ) throws SQLException {

        // 1. Obtener datos desde el DAO
        List<Object[]> lista =
                consultarAnticipos(dui, nombre);

        // 2. Obtener modelo del JTable
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();

        if (modelo.getColumnCount() != 5) {
            throw new IllegalStateException(
                "La tabla de anticipos debe tener 5 columnas."
            );
        }

        // 3. Limpiar filas anteriores
        modelo.setRowCount(0);

        // 4. Llenar tabla
        for (Object[] anticipo : lista) {
            modelo.addRow(anticipo);
        }
    }

    public void modificarAnticipo(String idAnticipo, String estado) throws SQLException {
        Usuario usuarioActual = validarSesion();

        if (!SesionUsuario.tienePermiso("ADMINISTRAR_ANTICIPOS")) {
            throw new SecurityException("No tienes permisos para modificar anticipos.");
        }

        validarTexto(idAnticipo, "El ID del anticipo", 10);

        if (estado == null || !estado.matches("Aprobado|Denegado|Rechazado")) {
            throw new IllegalArgumentException("Selecciona un estado válido.");
        }

        anticipoDAO.modificarAnticipo(
            idAnticipo.trim(),
            estado,
            usuarioActual.getNombreUsuario()
        );
    }

    public void registrarAnticipo(String dui, String nombre, BigDecimal monto) throws SQLException {
        Usuario usuarioActual = validarSesion();

        if (!SesionUsuario.tienePermiso("ADMINISTRAR_ANTICIPOS")) {
            throw new SecurityException("No tienes permisos para registrar anticipos.");
        }

        validarTexto(dui, "El DUI", 20);
        validarTexto(nombre, "El nombre del empleado", 100);

        if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a cero.");
        }

        anticipoDAO.registrarAnticipo(
            dui.trim(),
            nombre.trim(),
            monto,
            usuarioActual.getNombreUsuario()
        );
    }

    private Usuario validarSesion() {
        Usuario usuarioActual = SesionUsuario.getUsuarioActual();

        if (usuarioActual == null) {
            throw new SecurityException("No hay una sesión activa.");
        }

        return usuarioActual;
    }

    private void validarTexto(String valor, String campo, int limite) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " es obligatorio.");
        }

        if (valor.trim().length() > limite) {
            throw new IllegalArgumentException(campo + " no puede superar los " + limite + " caracteres.");
        }
    }
}
