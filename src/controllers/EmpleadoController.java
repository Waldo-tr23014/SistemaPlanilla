
package controllers;

import dao.EmpleadoADO;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import models.Sesion;
import models.Usuario;

public class EmpleadoController {

    private final EmpleadoADO empleadoDAO;

    public EmpleadoController() {
        this.empleadoDAO = new EmpleadoADO();
    }

    private Usuario validarSesion(String permiso) {
        Usuario usuarioActual = SesionUsuario.getUsuarioActual();

        if (usuarioActual == null) {
            throw new SecurityException("No existe una sesión activa.");
        }

        if (!SesionUsuario.tienePermiso(permiso)) {
            throw new SecurityException("No tienes permiso para realizar esta operación.");
        }

        return usuarioActual;
    }

    public void registrarEmpleado(
            String nombre,
            String direccion,
            String municipio,
            Date fechaNacimiento,
            String dui,
            String nit,
            String numeroIsss,
            String numeroAfp,
            String idDepartamento,
            String idCargo,
            BigDecimal salarioBase,
            String telefono1,
            String telefono2
    ) throws SQLException {

        // Validar sesión y permiso
        Usuario usuario =
                validarSesion("REGISTRAR_EMPLEADO");

        // Datos personales
        validarTexto(nombre, "El nombre");
        validarTexto(direccion, "La dirección");
        validarTexto(municipio, "El municipio");
        validarTexto(dui, "El DUI");

        // Nuevos identificadores obligatorios
        validarTexto(nit, "El NIT");
        validarTexto(numeroIsss, "El número ISSS");
        validarTexto(numeroAfp, "El número AFP");

        // Departamento y cargo
        validarTexto(idDepartamento, "El departamento");
        validarTexto(idCargo, "El cargo");

        // Teléfono principal
        validarTexto(telefono1, "El teléfono principal");

        // Validar longitudes de identificadores
        if (dui.trim().length() > 20 ||
            nit.trim().length() > 20 ||
            numeroIsss.trim().length() > 30 ||
            numeroAfp.trim().length() > 30) {

            throw new IllegalArgumentException(
                "Uno de los identificadores supera "
                + "la longitud permitida."
            );
        }

        // Validar fecha de nacimiento
        if (fechaNacimiento == null) {
            throw new IllegalArgumentException(
                "Debes seleccionar la fecha de nacimiento."
            );
        }

        if (fechaNacimiento.toLocalDate()
                .plusYears(18).isAfter(LocalDate.now())) {

            throw new IllegalArgumentException(
                "El empleado debe tener al menos 18 años."
            );
        }

        // Validar salario
        if (salarioBase == null ||
            salarioBase.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                "El salario debe ser mayor que cero."
            );
        }

        if (salarioBase.scale() > 2) {
            throw new IllegalArgumentException(
                "El salario no puede tener más de dos decimales."
            );
        }

        // Validar teléfonos
        if (telefono2 != null &&
            !telefono2.isBlank() &&
            telefono1.trim().equals(telefono2.trim())) {

            throw new IllegalArgumentException(
                "Los teléfonos no pueden ser iguales."
            );
        }

        // Registrar mediante DAO
        empleadoDAO.registrarEmpleado(
            nombre.trim(),
            direccion.trim(),
            municipio.trim(),
            fechaNacimiento,
            dui.trim(),
            nit.trim(),
            numeroIsss.trim(),
            numeroAfp.trim(),
            idDepartamento.trim(),
            idCargo.trim(),
            salarioBase,
            telefono1.trim(),
            telefono2 == null ? null : telefono2.trim(),
            usuario.getNombreUsuario()
        );
    }

    public List<Object[]> listarEmpleados(
            String idDepartamento,
            String estadoContrato,
            String tipoContrato) throws SQLException {

        validarSesion("CONSULTAR_EMPLEADOS");

        return empleadoDAO.listarEmpleados(
                idDepartamento,
                estadoContrato,
                tipoContrato
        );
    }

    public void modificarEmpleado(
            String idEmpleado,
            String nombre,
            String direccion,
            String municipio,
            BigDecimal salarioBase) throws SQLException {

        Usuario usuario = validarSesion("MODIFICAR_EMPLEADO");

        validarTexto(idEmpleado, "El ID del empleado");
        validarTexto(nombre, "El nombre");
        validarTexto(direccion, "La dirección");
        validarTexto(municipio, "El municipio");

        if (salarioBase == null || salarioBase.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El salario debe ser mayor que cero.");
        }

        empleadoDAO.modificarEmpleado(
                idEmpleado.trim(),
                nombre.trim(),
                direccion.trim(),
                municipio.trim(),
                salarioBase,
                usuario.getNombreUsuario()
        );
    }

    private void validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " es obligatorio.");
        }
    }
}

