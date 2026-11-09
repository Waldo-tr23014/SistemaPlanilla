/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package views;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author hecto
 */
public class Tablas {
    public static DefaultTableModel armar(ResultSet rs, String[] titulos, String[] campos)
            throws SQLException {
        DefaultTableModel m = new DefaultTableModel(null, titulos) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        while (rs != null && rs.next()) {
            Object[] fila = new Object[campos.length];
            for (int i = 0; i < campos.length; i++) fila[i] = rs.getObject(campos[i]);
            m.addRow(fila);
        }
        return m;
    }
}
