package controllers;

import dao.DepartamentoDao;
import java.sql.SQLException;
import java.util.List;
import models.Usuario;

public class DepartamentoController {

    private final DepartamentoDao departamento = new DepartamentoDao();

    public void agregarDepartamento(String nombre, String descripcion) throws SQLException {
        Usuario usuarioActual = SesionUsuario.getUsuarioActual();

        if (usuarioActual == null) {
            throw new SecurityException("No existe una sesión activa.");
        }

        if (!SesionUsuario.tienePermiso("ADMINISTRAR_DEPARTAMENTOS")) {
            throw new SecurityException("No tiene permiso para administrar departamentos.");
        }

        validarDatos(nombre, descripcion);

        departamento.agregarDepartamento(
            nombre.trim(),
            descripcion.trim(),
            usuarioActual.getNombreUsuario()
        );
    }

    public List<Object[]> listarDepartamentos() throws SQLException {
        Usuario usuarioActual = SesionUsuario.getUsuarioActual();

        if (usuarioActual == null) {
            throw new SecurityException("No existe una sesión activa.");
        }

        if (!SesionUsuario.tienePermiso("ADMINISTRAR_DEPARTAMENTOS")) {
            throw new SecurityException("No tiene permiso para consultar departamentos.");
        }

        return departamento.listarDepartamentos();
    }

    public void modificarDepartamento(String idDepartamento, String nombre, String descripcion) throws SQLException {
        Usuario usuarioActual = SesionUsuario.getUsuarioActual();

        if (usuarioActual == null) {
            throw new SecurityException("No existe una sesión activa.");
        }

        if (!SesionUsuario.tienePermiso("ADMINISTRAR_DEPARTAMENTOS")) {
            throw new SecurityException("No tiene permiso para modificar departamentos.");
        }

        if (idDepartamento == null || idDepartamento.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe seleccionar un departamento.");
        }

        validarDatos(nombre, descripcion);

        departamento.modificarDepartamento(
            idDepartamento,
            nombre.trim(),
            descripcion.trim(),
            usuarioActual.getNombreUsuario()
        );
    }

    private void validarDatos(String nombre, String descripcion) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar el nombre del departamento.");
        }

        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar la descripción del departamento.");
        }

        if (nombre.trim().length() > 100) {
            throw new IllegalArgumentException("El nombre no puede superar los 100 caracteres.");
        }

        if (descripcion.trim().length() > 100) {
            throw new IllegalArgumentException("La descripción no puede superar los 100 caracteres.");
        }
    }
}
