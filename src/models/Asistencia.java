/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.time.LocalDateTime;

/**
 *
 * @author hecto
 */
public class Asistencia {
    private String idAsistencia;
    private String idEmpleado;
    private String idTipoJornada;
    private LocalDateTime horaEntrada;
    private LocalDateTime horaSalida;
    private String observacion;

    public Asistencia() {
    }

    public Asistencia(String idAsistencia, String idEmpleado, String idTipoJornada, LocalDateTime horaEntrada, LocalDateTime horaSalida, String observacion) {
        this.idAsistencia = idAsistencia;
        this.idEmpleado = idEmpleado;
        this.idTipoJornada = idTipoJornada;
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
        this.observacion = observacion;
    }

      public String getIdAsistencia() {
        return idAsistencia;
    }

    public void setIdAsistencia(String idAsistencia) {
        this.idAsistencia = idAsistencia;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getIdTipoJornada() {
        return idTipoJornada;
    }

    public void setIdTipoJornada(String idTipoJornada) {
        this.idTipoJornada = idTipoJornada;
    }

    public LocalDateTime getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(LocalDateTime horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public LocalDateTime getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(LocalDateTime horaSalida) {
        this.horaSalida = horaSalida;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
}
