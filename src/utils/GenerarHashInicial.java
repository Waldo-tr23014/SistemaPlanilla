/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;


import javax.swing.JPasswordField;
import javax.swing.JOptionPane;
import java.util.Arrays;

public class GenerarHashInicial {

    public static void main(String[] args) {

        JPasswordField campo = new JPasswordField();

        int opcion = JOptionPane.showConfirmDialog(
                null,
                campo,
                "Contraseña del administrador CTS",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (opcion != JOptionPane.OK_OPTION) {
            return;
        }

        char[] caracteres = campo.getPassword();

        try {
            if (caracteres.length < 12) {
                JOptionPane.showMessageDialog(
                        null,
                        "La contraseña debe tener al menos 12 caracteres."
                );
                return;
            }

            String contrasena = new String(caracteres);

            String hash = SeguridadContrasena.generarHash(
                    contrasena
            );

            System.out.println("HASH GENERADO:");
            System.out.println(hash);

        } finally {
            Arrays.fill(caracteres, '\0');
            campo.setText("");
        }
    }
}
