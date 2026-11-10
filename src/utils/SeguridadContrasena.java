/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author ander
 */
public class SeguridadContrasena {
// Genera un hash BCrypt de la contraseña.
    public static String generarHash(String contrasena) {

        if (contrasena == null || contrasena.isEmpty()) {
            throw new IllegalArgumentException(
                "La contraseña no puede estar vacía."
            );
        }

        return BCrypt.hashpw(contrasena, BCrypt.gensalt(12));
    }

    // Verifica si la contraseña coincide con el hash almacenado.
    public static boolean verificarContrasena(
            String contrasena, String hash) {

        if (contrasena == null || hash == null) {
            return false;
        }

        try {
            return BCrypt.checkpw(contrasena, hash);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
    
    
}
