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
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;


/**
 *
 * @author ander
 */
public class ContratoDAO {
     public String registrarContrato(
            String idUsuarioActual,
            String idEmpleado,
            String tipoContrato,
            LocalDate fechaInicio,
            LocalDate fechaFin) throws SQLException {

        String sql = "{CALL dbo.sp_RegistrarContrato(?, ?, ?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia =
                     conexion.prepareCall(sql)) {

            sentencia.setString(1, idUsuarioActual);
            sentencia.setString(2, idEmpleado);
            sentencia.setString(3, tipoContrato);

            sentencia.setTimestamp(
                    4,
                    Timestamp.valueOf(fechaInicio.atStartOfDay())
            );

            if (fechaFin != null) {
                sentencia.setTimestamp(
                        5,
                        Timestamp.valueOf(fechaFin.atStartOfDay())
                );
            } else {
                sentencia.setNull(5, java.sql.Types.TIMESTAMP);
            }

            try (ResultSet resultado = sentencia.executeQuery()) {

                if (resultado.next()) {
                    return resultado.getString("id_contrato");
                }
            }
        }

        throw new SQLException(
                "No se pudo obtener el identificador del contrato."
        );
    }
    
     
public List<String[]> listarEmpleadosParaContrato(
        String idUsuarioActual) throws SQLException {

    List<String[]> empleados = new ArrayList<>();

    String sql = "{CALL dbo.sp_ListarEmpleadosParaContrato(?)}";

    try (Connection conexion = Conexion.conectar();
         CallableStatement sentencia =
                 conexion.prepareCall(sql)) {

        sentencia.setString(1, idUsuarioActual);

        try (ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                String idEmpleado =
                        resultado.getString("id_empleado");

                String nombre =
                        resultado.getString("nombre");

                String dui =
                        resultado.getString("dui");

                empleados.add(new String[]{
                    idEmpleado,
                    nombre,
                    dui
                });
            }
        }
    }

    return empleados;
}

public List<String[]> listarContratos(
        String idUsuarioActual) throws SQLException {

    List<String[]> contratos = new ArrayList<>();

    String sql = "{CALL dbo.sp_ListarContratos(?)}";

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

                String tipoContrato =
                        resultado.getString("tipo_contrato");

                String fechaInicio =
                        resultado.getString("fecha_inicio");

                String fechaFin =
                        resultado.getString("fecha_fin");

                String estadoContrato =
                        resultado.getString("estado_contrato");

                String fechaFinalizacionReal =
                        resultado.getString("fecha_finalizacion_real");

                contratos.add(new String[]{
                    idContrato,
                    idEmpleado,
                    nombreEmpleado,
                    tipoContrato,
                    fechaInicio,
                    fechaFin,
                    estadoContrato,
                    fechaFinalizacionReal
                });
            }
        }
    }

    return contratos;
}


public List<String[]> buscarContratos(
        String idUsuarioActual,
        String textoBusqueda) throws SQLException {

    List<String[]> contratos = new ArrayList<>();

    String sql = "{CALL dbo.sp_BuscarContratos(?, ?)}";

    try (Connection conexion = Conexion.conectar();
         CallableStatement sentencia = conexion.prepareCall(sql)) {

        sentencia.setString(1, idUsuarioActual);
        sentencia.setString(2, textoBusqueda);

        try (ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                String idContrato =
                        resultado.getString("id_contrato");

                String idEmpleado =
                        resultado.getString("id_empleado");

                String nombreEmpleado =
                        resultado.getString("nombre_empleado");

                String tipoContrato =
                        resultado.getString("tipo_contrato");

                String fechaInicio =
                        resultado.getString("fecha_inicio");

                String fechaFin =
                        resultado.getString("fecha_fin");

                String estadoContrato =
                        resultado.getString("estado_contrato");

                String fechaFinalizacionReal =
                        resultado.getString("fecha_finalizacion_real");

                contratos.add(new String[]{
                    idContrato,
                    idEmpleado,
                    nombreEmpleado,
                    tipoContrato,
                    fechaInicio,
                    fechaFin,
                    estadoContrato,
                    fechaFinalizacionReal
                });
            }
        }
    }

    return contratos;
}

public void modificarContrato(
        String idUsuarioActual,
        String idContrato,
        String tipoContrato,
        LocalDate fechaInicio,
        LocalDate fechaFin) throws SQLException {

    String sql = "{CALL dbo.sp_ModificarContrato(?, ?, ?, ?, ?)}";

    try (Connection conexion = Conexion.conectar();
         CallableStatement sentencia =
                 conexion.prepareCall(sql)) {

        // Usuario que realiza la modificación
        sentencia.setString(1, idUsuarioActual);

        // Identificador del contrato seleccionado
        sentencia.setString(2, idContrato);

        // Nuevo tipo de contrato
        sentencia.setString(3, tipoContrato);

        // Fecha de inicio
        sentencia.setTimestamp(
                4,
                Timestamp.valueOf(fechaInicio.atStartOfDay())
        );

        // Fecha de finalización prevista
        if (fechaFin != null) {
            sentencia.setTimestamp(
                    5,
                    Timestamp.valueOf(fechaFin.atStartOfDay())
            );
        } else {
            sentencia.setNull(
                    5,
                    java.sql.Types.TIMESTAMP
            );
        }

        // Ejecutar el procedimiento almacenado
        sentencia.execute();
    }
}

public void terminarContrato(
        String idUsuarioActual,
        String idContrato,
        String motivo,
        LocalDate fechaTerminacion) throws SQLException {

    String sql = "{CALL dbo.sp_TerminarContrato(?, ?, ?, ?)}";

    try (Connection conexion = Conexion.conectar();
         CallableStatement sentencia =
                 conexion.prepareCall(sql)) {

        // Usuario que realiza la operación
        sentencia.setString(1, idUsuarioActual);

        // Contrato seleccionado
        sentencia.setString(2, idContrato);

        // Motivo de terminación
        sentencia.setString(3, motivo);

        // Fecha efectiva de terminación
        sentencia.setDate(
                4,
                java.sql.Date.valueOf(fechaTerminacion)
        );

        // Ejecutar procedimiento almacenado
        sentencia.execute();
    }
}



}
