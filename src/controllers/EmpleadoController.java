
package controllers;

import dao.EmpleadoADO;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.SQLException;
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
            String tipoJornada,
            String tipoContrato,
            String departamento,
            String cargo,
            BigDecimal salarioBase,
            String telefono1,
            String telefono2) throws SQLException {

        Usuario usuario = validarSesion("ADMINISTRAR_EMPLEADOS");

        validarTexto(nombre, "El nombre");
        validarTexto(direccion, "La dirección");
        validarTexto(municipio, "El municipio");
        validarTexto(dui, "El DUI");
        validarTexto(tipoJornada, "El tipo de jornada");
        validarTexto(tipoContrato, "El tipo de contrato");
        validarTexto(departamento, "El departamento");
        validarTexto(cargo, "El cargo");

        if (fechaNacimiento == null) {
            throw new IllegalArgumentException("Debes seleccionar la fecha de nacimiento.");
        }

        if (salarioBase == null || salarioBase.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El salario debe ser mayor que cero.");
        }

        validarTexto(telefono1, "El teléfono principal");

        empleadoDAO.registrarEmpleado(
                nombre.trim(),
                direccion.trim(),
                municipio.trim(),
                fechaNacimiento,
                dui.trim(),
                tipoJornada.trim(),
                tipoContrato.trim(),
                departamento.trim(),
                cargo.trim(),
                salarioBase,
                telefono1.trim(),
                telefono2,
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

        Usuario usuario = validarSesion("ADMINISTRAR_EMPLEADOS");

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

