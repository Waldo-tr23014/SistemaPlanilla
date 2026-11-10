/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author hecto
 */
public class Capacitacion {
    private String idCapacitacion;
    private String nombre;
    private String descripcion;
    private int duracion;
    private String institucion;

    public Capacitacion() {
    }

    public Capacitacion(String idCapacitacion, String nombre, String descripcion,
                        int duracion, String institucion) {
        this.idCapacitacion = idCapacitacion;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.duracion = duracion;
        this.institucion = institucion;
    }

    public String getIdCapacitacion() {
        return idCapacitacion;
    }

    public void setIdCapacitacion(String idCapacitacion) {
        this.idCapacitacion = idCapacitacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getInstitucion() {
        return institucion;
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }
    
    
}
