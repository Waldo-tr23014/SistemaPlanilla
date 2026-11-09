/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 *
 * @author hecto
 */
public class EmpleadoCapacitacion {
    private String idEmpleadoCapacitacion;
    private String idCapacitacion;
    private String idEmpleado;
    private LocalDate fechaComienzo;
    private LocalDate fechaFinalizacion;
    private BigDecimal calificacion;
    private String resultado;
    private String observaciones;

    public EmpleadoCapacitacion() {
    }

    public EmpleadoCapacitacion(String idEmpleadoCapacitacion, String idCapacitacion,
                                String idEmpleado, LocalDate fechaComienzo,
                                LocalDate fechaFinalizacion, BigDecimal calificacion,
                                String resultado, String observaciones) {
        this.idEmpleadoCapacitacion = idEmpleadoCapacitacion;
        this.idCapacitacion = idCapacitacion;
        this.idEmpleado = idEmpleado;
        this.fechaComienzo = fechaComienzo;
        this.fechaFinalizacion = fechaFinalizacion;
        this.calificacion = calificacion;
        this.resultado = resultado;
        this.observaciones = observaciones;
    }

    public String getIdEmpleadoCapacitacion() {
        return idEmpleadoCapacitacion;
    }

    public void setIdEmpleadoCapacitacion(String idEmpleadoCapacitacion) {
        this.idEmpleadoCapacitacion = idEmpleadoCapacitacion;
    }

    public String getIdCapacitacion() {
        return idCapacitacion;
    }

    public void setIdCapacitacion(String idCapacitacion) {
        this.idCapacitacion = idCapacitacion;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public LocalDate getFechaComienzo() {
        return fechaComienzo;
    }

    public void setFechaComienzo(LocalDate fechaComienzo) {
        this.fechaComienzo = fechaComienzo;
    }

    public LocalDate getFechaFinalizacion() {
        return fechaFinalizacion;
    }

    public void setFechaFinalizacion(LocalDate fechaFinalizacion) {
        this.fechaFinalizacion = fechaFinalizacion;
    }

    public BigDecimal getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(BigDecimal calificacion) {
        this.calificacion = calificacion;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    
}
