/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 *
 * @author waldir
 */
public class Planilla {
    private String id_planilla;
    private LocalDate fecha_inicio;
    private LocalDate fecha_fin;
    private String periodo;
    private LocalDateTime fecha_generacion;
    private LocalDate fecha_pago;
    private String estado;
    //atributos de consulta
    private int total_empleados;
    private double total_planilla;

    public Planilla(String id_planilla, LocalDate fecha_inicio, LocalDate fecha_fin, String periodo) {
        setId_planilla(id_planilla);
        setFecha_inicio(fecha_inicio);
        setFecha_fin(fecha_fin);
        setPeriodo(periodo);
    }

    public String getId_planilla() {
        return id_planilla;
    }

    public void setId_planilla(String id_planilla) {
        if(id_planilla == null){
            throw new IllegalArgumentException("La planilla no puede ser vacía");
        }else{
            this.id_planilla = id_planilla;
        }
    }

    public LocalDate getFecha_inicio() {
        return fecha_inicio;
    }

    public void setFecha_inicio(LocalDate fecha_inicio) {
        if(fecha_inicio == null){
            throw new IllegalArgumentException("La fecha de inicio no puede ser vacío");
        }else{
            this.fecha_inicio = fecha_inicio;
        }
    }

    public LocalDate getFecha_fin() {
        return fecha_fin;
    }

    public void setFecha_fin(LocalDate fecha_fin) {
        if(fecha_fin == null){
            throw new IllegalArgumentException("LA fecha fin no puede ser vacío");
        }else{
            this.fecha_fin = fecha_fin;
        }
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        if(periodo == null){
            throw new IllegalArgumentException("El periodo no puede ser vacío");
        }else{
            this.periodo = periodo;
        }
    }

    public LocalDateTime getFecha_generacion() {
        return fecha_generacion;
    }

    public void setFecha_generacion(LocalDateTime fecha_generacion) {
        this.fecha_generacion = fecha_generacion;
    }

    public LocalDate getFecha_pago() {
        return fecha_pago;
    }

    public void setFecha_pago(LocalDate fecha_pago) {
        this.fecha_pago = fecha_pago;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getTotal_empleados() {
        return total_empleados;
    }

    public void setTotal_empleados(int total_empleados) {
        this.total_empleados = total_empleados;
    }

    public double getTotal_planilla() {
        return total_planilla;
    }

    public void setTotal_planilla(double total_planilla) {
        this.total_planilla = total_planilla;
    }
    
    
}
