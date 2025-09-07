package org.byronpineda.model;

import java.time.LocalDate;

/**
 *
 * @author Klopez
 */
public class Mascotas {
    private int id;
    private String nombre;
    private String especie;
    private String raza;
    private String sexo;
    private LocalDate fechaNacimiento;
    private String color;
    private double pesoActualKG;
    private int idCliente;

    public Mascotas(String nombre, String especie, String raza, String sexo, LocalDate fechaNacimiento, String color, double pesoActualKG, int idCliente) {
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.sexo = sexo;
        this.fechaNacimiento = fechaNacimiento;
        this.color = color;
        this.pesoActualKG = pesoActualKG;
        this.idCliente = idCliente;
    }

    public Mascotas(int id, String nombre, String especie, String raza, String sexo, LocalDate fechaNacimiento, String color, double pesoActualKG, int idCliente) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.sexo = sexo;
        this.fechaNacimiento = fechaNacimiento;
        this.color = color;
        this.pesoActualKG = pesoActualKG;
        this.idCliente = idCliente;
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

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPesoActualKG() {
        return pesoActualKG;
    }

    public void setPesoActualKG(double pesoActualKG) {
        this.pesoActualKG = pesoActualKG;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    @Override
    public String toString() {
        return  id +" " + nombre +" "+ especie +" " + sexo ;
    }
    
    
    
}
