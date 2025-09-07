package org.byronpineda.model;

/**
 *
 * @author klopez
 */
public class Vacunas {
    private int id;
    private String nombre;
    private String descripcion;
    private String dosis;
    private int frecuenciaMeses;

    public Vacunas(String nombre, String descripcion, String dosis, int frecuenciaMeses) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.dosis = dosis;
        this.frecuenciaMeses = frecuenciaMeses;
    }

    public Vacunas(int id, String nombre, String descripcion, String dosis, int frecuenciaMeses) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.dosis = dosis;
        this.frecuenciaMeses = frecuenciaMeses;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getDosis() {
        return dosis;
    }

    public void setDosis(String dosis) {
        this.dosis = dosis;
    }

    public int getFrecuenciaMeses() {
        return frecuenciaMeses;
    }

    public void setFrecuenciaMeses(int frecuenciaMeses) {
        this.frecuenciaMeses = frecuenciaMeses;
    }

    @Override
    public String toString() {
        return  id + " "+nombre ;
    }
    
    
    
}

