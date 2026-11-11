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
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DashboardDAO {

    private int contar(String sql) throws SQLException {

        try (
            Connection cn = Conexion.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 0;
    }

    // Total de empleados registrados
    public int contarEmpleados() throws SQLException {

        return contar(
            "SELECT COUNT(*) FROM dbo.Empleado"
        );
    }

    // Contratos activos y vigentes actualmente
    public int contarContratosActivos() throws SQLException {

        return contar(
            "SELECT COUNT(*) FROM dbo.Contrato " +
            "WHERE estado_contrato = 'Activo' " +
            "AND fecha_inicio < DATEADD(DAY, 1, CAST(GETDATE() AS DATE)) " +
            "AND (fecha_fin IS NULL " +
            "OR fecha_fin >= CAST(GETDATE() AS DATE))"
        );
    }

    // Total de asistencias registradas
    public int contarAsistencias() throws SQLException {

        return contar(
            "SELECT COUNT(*) FROM dbo.Asistencia"
        );
    }

    // Planillas procesadas
    public int contarPlanillasProcesadas() throws SQLException {

        return contar(
            "SELECT COUNT(*) FROM dbo.Planilla " +
            "WHERE estado IN ('Procesada', 'Pagada')"
        );
    }
}
