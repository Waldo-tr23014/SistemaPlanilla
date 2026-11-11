/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author ander
 */

package dao;

import controllers.Conexion;
import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class BitacoraDAO {

    
public List<String[]> listarBitacora(
        String idUsuarioActual,
        String textoBusqueda) throws SQLException {

    return listarBitacora(
            idUsuarioActual,
            textoBusqueda,
            null,
            null,
            null,
            null
    );
}

public List<String[]> listarBitacora(
        String idUsuarioActual,
        String textoBusqueda,
        String usuarioFiltro,
        String accionFiltro,
        LocalDate fechaInicio,
        LocalDate fechaFin) throws SQLException {

    List<String[]> registros = new ArrayList<>();

    String sql = "{CALL dbo.sp_ListarBitacora(?, ?, ?, ?, ?, ?)}";

    try (Connection conexion = Conexion.conectar();
         CallableStatement sentencia =
                 conexion.prepareCall(sql)) {

        sentencia.setString(1, idUsuarioActual);
        sentencia.setString(2, textoBusqueda);

        if (usuarioFiltro == null || usuarioFiltro.isBlank()) {
            sentencia.setNull(3, java.sql.Types.VARCHAR);
        } else {
            sentencia.setString(3, usuarioFiltro);
        }

        if (accionFiltro == null || accionFiltro.isBlank()) {
            sentencia.setNull(4, java.sql.Types.VARCHAR);
        } else {
            sentencia.setString(4, accionFiltro);
        }

        if (fechaInicio == null) {
            sentencia.setNull(5, java.sql.Types.DATE);
        } else {
            sentencia.setDate(
                    5, java.sql.Date.valueOf(fechaInicio)
            );
        }

        if (fechaFin == null) {
            sentencia.setNull(6, java.sql.Types.DATE);
        } else {
            sentencia.setDate(
                    6, java.sql.Date.valueOf(fechaFin)
            );
        }

        try (ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                registros.add(new String[]{
                    resultado.getString("id_bitacora"),
                    resultado.getString("id_usuario"),
                    resultado.getString("accion"),
                    resultado.getString("objeto_afectado"),
                    resultado.getString("id_registro_afectado"),
                    resultado.getString("fecha_hora"),
                    resultado.getString("resultado"),
                    resultado.getString("descripcion"),
                    resultado.getString("datos_anteriores"),
                    resultado.getString("datos_nuevos")
                });
            }
        }
    }

    return registros;
}

public String registrarBitacora(
        String idUsuario,
        String accion,
        String objetoAfectado,
        String idRegistroAfectado,
        String resultado,
        String descripcion,
        String datosAnteriores,
        String datosNuevos) throws SQLException {

    String sql = "{CALL dbo.sp_RegistrarBitacora(?, ?, ?, ?, ?, ?, ?, ?)}";

    try (Connection conexion = Conexion.conectar();
         CallableStatement sentencia =
                 conexion.prepareCall(sql)) {

        sentencia.setString(1, idUsuario);
        // Comprobar el valor real enviado a SQL Server
System.out.println("ACCION BITACORA = [" + accion + "]");
        sentencia.setString(2, accion);
        sentencia.setString(3, objetoAfectado);
        sentencia.setString(4, idRegistroAfectado);
        sentencia.setString(5, resultado);
        sentencia.setString(6, descripcion);
        sentencia.setString(7, datosAnteriores);
        sentencia.setString(8, datosNuevos);

        try (ResultSet resultadoConsulta =
                     sentencia.executeQuery()) {

            if (resultadoConsulta.next()) {
                return resultadoConsulta.getString("id_bitacora");
            }
        }
    }

    throw new SQLException(
            "No se recibió confirmación del registro en bitácora."
    );
}

}
