/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author ander
 */
public class RolPermiso {
    private String idRol;
    private String idPermiso;

    public RolPermiso() {
    }

    public RolPermiso(String idRol, String idPermiso) {
        this.idRol = idRol;
        this.idPermiso = idPermiso;
    }

    public String getIdRol() {
        return idRol;
    }

    public void setIdRol(String idRol) {
        this.idRol = idRol;
    }

    public String getIdPermiso() {
        return idPermiso;
    }

    public void setIdPermiso(String idPermiso) {
        this.idPermiso = idPermiso;
    }
    
}
