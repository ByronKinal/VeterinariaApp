/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.byronpineda.model;

import java.time.LocalDate;

/**
 *
 * @author informatica
 */
public class Cliente extends Personas{
    //idCliente, Nombre, apellido, telefono, correo, fechaRegistro
    private int id;
    private String direccion;
    private LocalDate fechaRegistro;

    public Cliente(int id,String nombre, String apellido, String telefono, String direccion, String correo, LocalDate fechaRegistro) {
        super(nombre, apellido, telefono, correo);
        this.id = id;
        this.direccion = direccion;
        this.fechaRegistro = fechaRegistro;
    }

    public Cliente(String nombre, String apellido, String telefono, String direccion, String correo, LocalDate fechaRegistro) {
        super(nombre, apellido, telefono, correo);
        this.direccion = direccion;
        this.fechaRegistro = fechaRegistro;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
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

    @Override
    public String toString() {
        return  id +") "+nombre +" "+apellido+" , "+ telefono;
    }



    
}
