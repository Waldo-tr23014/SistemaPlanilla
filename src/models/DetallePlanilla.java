/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;
import java.math.BigDecimal;
import java.time.LocalDate;
/**
 *
 * @author waldir
 */
public class DetallePlanilla {
        // Atributos de la tabla Detalle_Planilla
    private String id_empleado;
    private String id_planilla;

    private int minutos_trabajados;
    private BigDecimal salario_devengado;

    private int minutos_extra;
    private BigDecimal pago_horas_extra;

    private int minutos_nocturnos;
    private BigDecimal pago_nocturnidad;

    private BigDecimal bonificaciones;
    private BigDecimal retencion_renta;
    private BigDecimal descuento_prestamo;
    private BigDecimal descuento_anticipo;
    private BigDecimal descuento_isss;
    private BigDecimal descuento_afp;
    private BigDecimal pago_incapacidad;
    private BigDecimal salario_neto;

    // Atributos adicionales de la vista
    private String nombre_empleado;
    private String periodo;
    private LocalDate fecha_inicio;
    private LocalDate fecha_fin;
    private String estado_planilla;

    // Constructor
    public DetallePlanilla(
            String id_empleado,
            String id_planilla) {

        setId_empleado(id_empleado);
        setId_planilla(id_planilla);
    }

    // ====================================
    // GETTERS Y SETTERS
    // ====================================

    public String getId_empleado() {
        return id_empleado;
    }

    public void setId_empleado(String id_empleado) {
        if (id_empleado == null || id_empleado.isBlank()) {
            throw new IllegalArgumentException(
                "El ID del empleado no puede estar vacío."
            );
        }
        this.id_empleado = id_empleado;
    }

    public String getId_planilla() {
        return id_planilla;
    }

    public void setId_planilla(String id_planilla) {
        if (id_planilla == null || id_planilla.isBlank()) {
            throw new IllegalArgumentException(
                "El ID de la planilla no puede estar vacío."
            );
        }
        this.id_planilla = id_planilla;
    }

    public int getMinutos_trabajados() {
        return minutos_trabajados;
    }

    public void setMinutos_trabajados(int minutos_trabajados) {
        this.minutos_trabajados = minutos_trabajados;
    }

    public BigDecimal getSalario_devengado() {
        return salario_devengado;
    }

    public void setSalario_devengado(BigDecimal salario_devengado) {
        this.salario_devengado = salario_devengado;
    }

    public int getMinutos_extra() {
        return minutos_extra;
    }

    public void setMinutos_extra(int minutos_extra) {
        this.minutos_extra = minutos_extra;
    }

    public BigDecimal getPago_horas_extra() {
        return pago_horas_extra;
    }

    public void setPago_horas_extra(BigDecimal pago_horas_extra) {
        this.pago_horas_extra = pago_horas_extra;
    }

    public int getMinutos_nocturnos() {
        return minutos_nocturnos;
    }

    public void setMinutos_nocturnos(int minutos_nocturnos) {
        this.minutos_nocturnos = minutos_nocturnos;
    }

    public BigDecimal getPago_nocturnidad() {
        return pago_nocturnidad;
    }

    public void setPago_nocturnidad(BigDecimal pago_nocturnidad) {
        this.pago_nocturnidad = pago_nocturnidad;
    }

    public BigDecimal getBonificaciones() {
        return bonificaciones;
    }

    public void setBonificaciones(BigDecimal bonificaciones) {
        this.bonificaciones = bonificaciones;
    }

    public BigDecimal getRetencion_renta() {
        return retencion_renta;
    }

    public void setRetencion_renta(BigDecimal retencion_renta) {
        this.retencion_renta = retencion_renta;
    }

    public BigDecimal getDescuento_prestamo() {
        return descuento_prestamo;
    }

    public void setDescuento_prestamo(BigDecimal descuento_prestamo) {
        this.descuento_prestamo = descuento_prestamo;
    }

    public BigDecimal getDescuento_anticipo() {
        return descuento_anticipo;
    }

    public void setDescuento_anticipo(BigDecimal descuento_anticipo) {
        this.descuento_anticipo = descuento_anticipo;
    }

    public BigDecimal getDescuento_isss() {
        return descuento_isss;
    }

    public void setDescuento_isss(BigDecimal descuento_isss) {
        this.descuento_isss = descuento_isss;
    }

    public BigDecimal getDescuento_afp() {
        return descuento_afp;
    }

    public void setDescuento_afp(BigDecimal descuento_afp) {
        this.descuento_afp = descuento_afp;
    }

    public BigDecimal getPago_incapacidad() {
        return pago_incapacidad;
    }

    public void setPago_incapacidad(BigDecimal pago_incapacidad) {
        this.pago_incapacidad = pago_incapacidad;
    }

    public BigDecimal getSalario_neto() {
        return salario_neto;
    }

    public void setSalario_neto(BigDecimal salario_neto) {
        this.salario_neto = salario_neto;
    }

    // ====================================
    // DATOS ADICIONALES DE LA VISTA
    // ====================================

    public String getNombre_empleado() {
        return nombre_empleado;
    }

    public void setNombre_empleado(String nombre_empleado) {
        this.nombre_empleado = nombre_empleado;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public LocalDate getFecha_inicio() {
        return fecha_inicio;
    }

    public void setFecha_inicio(LocalDate fecha_inicio) {
        this.fecha_inicio = fecha_inicio;
    }

    public LocalDate getFecha_fin() {
        return fecha_fin;
    }

    public void setFecha_fin(LocalDate fecha_fin) {
        this.fecha_fin = fecha_fin;
    }

    public String getEstado_planilla() {
        return estado_planilla;
    }

    public void setEstado_planilla(String estado_planilla) {
        this.estado_planilla = estado_planilla;
    }
}
