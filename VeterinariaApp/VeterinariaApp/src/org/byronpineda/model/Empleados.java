package org.byronpineda.model;

/**
 *
 * @author Klopez
 */
public class Empleados extends Personas {
    private int id;
    private String cargo;

    public Empleados(int id, String nombre, String apellido, String cargo, String telefono, String correo) {
        super(nombre, apellido, telefono, correo);
        this.id = id;
        this.cargo = cargo;
    }

    public Empleados(String nombre, String apellido, String cargo, String telefono, String correo) {
        super(nombre, apellido, telefono, correo);
        this.cargo = cargo;
    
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

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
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
        return id + ") "+nombre+" ,"+apellido +" ,"+ cargo ;
    }


    
    
}
