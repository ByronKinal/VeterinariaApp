package org.byronpineda.model;

import java.time.LocalDateTime;
/**
 *
 * @author Klopez
 */
public class Consultas {
    private int id;
    private LocalDateTime fechaConsulta;
    private String motivo;
    private String diagnostico;
    private String observaciones;
    private int idMascota;
    private int idVeterinario;

    public Consultas(LocalDateTime fechaConsulta, String motivo, String diagnostico, String observaciones, int idMascota, int idVeterinario) {
        this.fechaConsulta = fechaConsulta;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
        this.observaciones = observaciones;
        this.idMascota = idMascota;
        this.idVeterinario = idVeterinario;
    }

    public Consultas(int id, LocalDateTime fechaConsulta, String motivo, String diagnostico, String observaciones, int idMascota, int idVeterinario) {
        this.id = id;
        this.fechaConsulta = fechaConsulta;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
        this.observaciones = observaciones;
        this.idMascota = idMascota;
        this.idVeterinario = idVeterinario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getFechaConsulta() {
        return fechaConsulta;
    }

    public void setFechaConsulta(LocalDateTime fechaConsulta) {
        this.fechaConsulta = fechaConsulta;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public int getIdMascota() {
        return idMascota;
    }

    public void setIdMascota(int idMascota) {
        this.idMascota = idMascota;
    }

    public int getIdVeterinario() {
        return idVeterinario;
    }

    public void setIdVeterinario(int idVeterinario) {
        this.idVeterinario = idVeterinario;
    }

    @Override
    public String toString() {
        return id + ") " + fechaConsulta.toLocalDate() + " " + fechaConsulta.toLocalTime().withSecond(0) + " - Motivo: " + motivo;
    }
}


