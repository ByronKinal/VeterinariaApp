package org.byronpineda.model;

import java.sql.Date;
import java.time.LocalDate;

/**
 *
 * @author klopez
 */
public class Tratamiento {
    private int id;
    private String descripcion;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String medicamentosIndicados;
    private int idConsulta;

    public Tratamiento(String descripcion, LocalDate fechaInicio, LocalDate fechaFin, String medicamentosIndicados, int idConsulta) {
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.medicamentosIndicados = medicamentosIndicados;
        this.idConsulta = idConsulta;
    }

    public Tratamiento(int id, String descripcion, LocalDate fechaInicio, LocalDate fechaFin, String medicamentosIndicados, int idConsulta) {
        this.id = id;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.medicamentosIndicados = medicamentosIndicados;
        this.idConsulta = idConsulta;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getMedicamentosIndicados() {
        return medicamentosIndicados;
    }

    public void setMedicamentosIndicados(String medicamentosIndicados) {
        this.medicamentosIndicados = medicamentosIndicados;
    }

    public int getIdConsulta() {
        return idConsulta;
    }

    public void setIdConsulta(int idConsulta) {
        this.idConsulta = idConsulta;
    }

    @Override
    public String toString() {
        return "Tratamiento{" + "id=" + id + ", medicamentosIndicados=" + medicamentosIndicados + ", idConsulta=" + idConsulta + '}';
    }
    
    
}

