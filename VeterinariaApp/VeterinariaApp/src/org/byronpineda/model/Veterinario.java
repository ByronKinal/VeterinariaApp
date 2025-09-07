package org.byronpineda.model;

import java.sql.Date;
import java.time.LocalDate;

/**
 *
 * @author klopez
 */
public class Veterinario extends Personas{
    private int id;
    private String especialidad;
    private LocalDate fechaIngreso;
    private String estado;

    public Veterinario(int id,String nombre, String apellido, String especialidad, String telefono, String correo, LocalDate fechaIngreso, String estado) {
        super(nombre, apellido, telefono, correo);
        this.id = id;
        this.especialidad = especialidad;
        this.fechaIngreso = fechaIngreso;
        this.estado = estado;
    }

    public Veterinario(String nombre, String apellido, String especialidad, String telefono, String correo, LocalDate fechaIngreso, String estado) {
        super(nombre, apellido, telefono, correo);
        this.especialidad = especialidad;
        this.fechaIngreso = fechaIngreso;
        this.estado = estado;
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

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return id +" "+ especialidad + " " + estado;
    }
    
    
}

