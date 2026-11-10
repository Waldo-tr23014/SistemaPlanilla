/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

/**
 *
 * @author ander
 */
import controllers.LoginController;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import models.Usuario;
import controllers.SesionUsuario;

public class PruebaLogin {

    public static void main(String[] args) {

        LoginController controller = new LoginController();

        JPasswordField campoContrasena = new JPasswordField();

        String nombreUsuario = JOptionPane.showInputDialog(
                null,
                "Nombre de usuario:",
                "Prueba de autenticación CTS",
                JOptionPane.QUESTION_MESSAGE
        );

        if (nombreUsuario == null) {
            return;
        }

        int opcion = JOptionPane.showConfirmDialog(
                null,
                campoContrasena,
                "Contraseña:",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (opcion != JOptionPane.OK_OPTION) {
            return;
        }

        char[] caracteres = campoContrasena.getPassword();

        try {
            String contrasena = new String(caracteres);

            Usuario usuario = controller.iniciarSesion(
                    nombreUsuario,
                    contrasena
            );

            if (usuario != null) {

    System.out.println("AUTENTICACIÓN EXITOSA");

    System.out.println(
            "Usuario: " + usuario.getNombreUsuario()
    );

    System.out.println(
            "Rol: " + usuario.getNombreRol()
    );

    System.out.println("\nVERIFICACIÓN DE PERMISOS:");

    System.out.println(
            "Consultar usuarios: "
            + SesionUsuario.tienePermiso("CONSULTAR_USUARIOS")
    );

    System.out.println(
            "Consultar bitácora: "
            + SesionUsuario.tienePermiso("CONSULTAR_BITACORA")
    );

    System.out.println(
            "Registrar contratos: "
            + SesionUsuario.tienePermiso("REGISTRAR_CONTRATO")
    );
}
            else {
                System.out.println(
                        "Usuario o contraseña incorrectos, o cuenta inactiva."
                );
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al consultar SQL Server: " + e.getMessage()
            );
        } finally {
            java.util.Arrays.fill(caracteres, '\0');
            campoContrasena.setText("");
        }
    }
}