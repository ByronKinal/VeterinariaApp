package org.byronpineda.model;

/**
 *
 * @author Klopez
 */
public class Recetas {
    private int id;
    private String dosis;
    private String frecuencia;
    private int duracionDias;
    private String indicaciones;
    private int idConsulta;
    private int idMedicamento;

    public Recetas(String dosis, String frecuencia, int duracionDias, String indicaciones, int idConsulta, int idMedicamento) {
        this.dosis = dosis;
        this.frecuencia = frecuencia;
        this.duracionDias = duracionDias;
        this.indicaciones = indicaciones;
        this.idConsulta = idConsulta;
        this.idMedicamento = idMedicamento;
    }

    public Recetas(int id, String dosis, String frecuencia, int duracionDias, String indicaciones, int idConsulta, int idMedicamento) {
        this.id = id;
        this.dosis = dosis;
        this.frecuencia = frecuencia;
        this.duracionDias = duracionDias;
        this.indicaciones = indicaciones;
        this.idConsulta = idConsulta;
        this.idMedicamento = idMedicamento;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDosis() {
        return dosis;
    }

    public void setDosis(String dosis) {
        this.dosis = dosis;
    }

    public String getFrecuencia() {
        return frecuencia;
    }

    public void setFrecuencia(String frecuencia) {
        this.frecuencia = frecuencia;
    }

    public int getDuracionDias() {
        return duracionDias;
    }

    public void setDuracionDias(int duracionDias) {
        this.duracionDias = duracionDias;
    }

    public String getIndicaciones() {
        return indicaciones;
    }

    public void setIndicaciones(String indicaciones) {
        this.indicaciones = indicaciones;
    }

    public int getIdConsulta() {
        return idConsulta;
    }

    public void setIdConsulta(int idConsulta) {
        this.idConsulta = idConsulta;
    }

    public int getIdMedicamento() {
        return idMedicamento;
    }

    public void setIdMedicamento(int idMedicamento) {
        this.idMedicamento = idMedicamento;
    }

    @Override
    public String toString() {
        return "Recetas{" + "id=" + id + ", frecuencia=" + frecuencia + ", idConsulta=" + idConsulta + ", idMedicamento=" + idMedicamento + '}';
    }
    
    
}

