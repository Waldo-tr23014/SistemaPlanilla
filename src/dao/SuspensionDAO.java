/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package dao;

import controllers.Conexion;

import java.util.ArrayList;
import java.util.List;
import java.sql.Timestamp;
import java.sql.Types;
import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class SuspensionDAO {

    public List<String[]> listarSuspensiones(
            String idUsuarioActual) throws SQLException {

        List<String[]> suspensiones = new ArrayList<>();

        String sql = "{CALL dbo.sp_ListarSuspensiones(?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia =
                     conexion.prepareCall(sql)) {

            sentencia.setString(1, idUsuarioActual);

            try (ResultSet resultado = sentencia.executeQuery()) {

                while (resultado.next()) {
                    suspensiones.add(new String[]{
                        resultado.getString("id_suspension"),
                        resultado.getString("id_contrato"),
                        resultado.getString("id_empleado"),
                        resultado.getString("nombre_empleado"),
                        resultado.getString("id_tipo_suspension"),
                        resultado.getString("tipo_suspension"),
                        resultado.getString("fecha_inicio"),
                        resultado.getString("fecha_fin"),
                        resultado.getString("observaciones"),
                        resultado.getString("estado_contrato")
                    });
                }
            }
        }

        return suspensiones;
    }
    
public String registrarSuspension(
        String idUsuarioActual,
        String idContrato,
        String idTipoSuspension,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        String observaciones) throws SQLException {

    String sql = "{CALL dbo.sp_RegistrarSuspension(?, ?, ?, ?, ?, ?)}";

    try (Connection conexion = Conexion.conectar();
         CallableStatement sentencia =
                 conexion.prepareCall(sql)) {

        // Usuario que realiza el registro
        sentencia.setString(1, idUsuarioActual);

        // Contrato seleccionado
        sentencia.setString(2, idContrato);

        // Tipo de suspensión
        sentencia.setString(3, idTipoSuspension);

        // Fecha de inicio
        sentencia.setTimestamp(
                4,
                Timestamp.valueOf(fechaInicio.atStartOfDay())
        );

        // Fecha de finalización (opcional)
        if (fechaFin != null) {
            sentencia.setTimestamp(
                    5,
                    Timestamp.valueOf(fechaFin.atStartOfDay())
            );
        } else {
            sentencia.setNull(5, Types.TIMESTAMP);
        }

        // Observaciones (opcionales)
        if (observaciones != null
                && !observaciones.trim().isEmpty()) {

            sentencia.setString(6, observaciones.trim());

        } else {
            sentencia.setNull(6, Types.VARCHAR);
        }

        // Recuperar el ID generado por SQL Server
        try (ResultSet resultado = sentencia.executeQuery()) {

            if (resultado.next()) {
                return resultado.getString("id_suspension");
            }
        }
    }

    throw new SQLException(
            "No se pudo obtener el identificador de la suspensión."
    );
}

public List<String[]> listarTiposSuspension(
        String idUsuarioActual) throws SQLException {

    List<String[]> tipos = new ArrayList<>();

    String sql = "{CALL dbo.sp_ListarTiposSuspension(?)}";

    try (Connection conexion = Conexion.conectar();
         CallableStatement sentencia =
                 conexion.prepareCall(sql)) {

        sentencia.setString(1, idUsuarioActual);

        try (ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                String idTipo =
                        resultado.getString("id_tipo_suspension");

                String nombre =
                        resultado.getString("nombre");

                tipos.add(new String[]{
                    idTipo,
                    nombre
                });
            }
        }
    }

    return tipos;
}

public List<String[]> listarContratosActivosParaSuspension(
        String idUsuarioActual) throws SQLException {

    List<String[]> contratos = new ArrayList<>();

    String sql =
            "{CALL dbo.sp_ListarContratosActivosParaSuspension(?)}";

    try (Connection conexion = Conexion.conectar();
         CallableStatement sentencia =
                 conexion.prepareCall(sql)) {

        sentencia.setString(1, idUsuarioActual);

        try (ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                String idContrato =
                        resultado.getString("id_contrato");

                String idEmpleado =
                        resultado.getString("id_empleado");

                String nombreEmpleado =
                        resultado.getString("nombre_empleado");

                contratos.add(new String[]{
                    idContrato,
                    idEmpleado,
                    nombreEmpleado
                });
            }
        }
    }

    return contratos;
}

public List<String[]> buscarSuspensiones(
        String idUsuarioActual,
        String textoBusqueda) throws SQLException {

    List<String[]> suspensiones = new ArrayList<>();

    String sql = "{CALL dbo.sp_BuscarSuspensiones(?, ?)}";

    try (Connection conexion = Conexion.conectar();
         CallableStatement sentencia =
                 conexion.prepareCall(sql)) {

        sentencia.setString(1, idUsuarioActual);
        sentencia.setString(2, textoBusqueda);

        try (ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                suspensiones.add(new String[]{
                    resultado.getString("id_suspension"),
                    resultado.getString("id_contrato"),
                    resultado.getString("id_empleado"),
                    resultado.getString("nombre_empleado"),
                    resultado.getString("id_tipo_suspension"),
                    resultado.getString("tipo_suspension"),
                    resultado.getString("fecha_inicio"),
                    resultado.getString("fecha_fin"),
                    resultado.getString("observaciones"),
                    resultado.getString("estado_contrato")
                });
            }
        }
    }

    return suspensiones;
}

public String modificarSuspension(
        String idUsuarioActual,
        String idSuspension,
        String idTipoSuspension,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        String observaciones) throws SQLException {

    String sql = "{CALL dbo.sp_ModificarSuspension(?, ?, ?, ?, ?, ?)}";

    try (Connection conexion = Conexion.conectar();
         CallableStatement sentencia = conexion.prepareCall(sql)) {

        sentencia.setString(1, idUsuarioActual);
        sentencia.setString(2, idSuspension);
        sentencia.setString(3, idTipoSuspension);

        sentencia.setTimestamp(
                4,
                java.sql.Timestamp.valueOf(
                        fechaInicio.atStartOfDay()
                )
        );

        if (fechaFin != null) {
            sentencia.setTimestamp(
                    5,
                    java.sql.Timestamp.valueOf(
                            fechaFin.atStartOfDay()
                    )
            );
        } else {
            sentencia.setNull(5, java.sql.Types.TIMESTAMP);
        }

        if (observaciones == null || observaciones.isBlank()) {
            sentencia.setNull(6, java.sql.Types.VARCHAR);
        } else {
            sentencia.setString(6, observaciones.trim());
        }

        try (ResultSet resultado = sentencia.executeQuery()) {

            if (resultado.next()) {
                return resultado.getString("id_suspension");
            }
        }
    }

    throw new SQLException(
            "No se recibió confirmación de la modificación."
    );
}


public void sincronizarEstadosSuspension() throws SQLException {

    String sql = "{CALL dbo.sp_SincronizarEstadosSuspension}";

    try (Connection conexion = Conexion.conectar();
         CallableStatement sentencia =
                 conexion.prepareCall(sql)) {

        sentencia.execute();
    }
}


}
