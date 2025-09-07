package org.byronpineda.model;

/**
 *
 * @author Klopez
 */
public class Proveedores extends Personas {
    private int id;
    private String direccion;

    public Proveedores(int id, String nombre, String direccion, String telefono, String correo) {
        super(nombre, telefono, correo);
        this.id = id;
        this.direccion = direccion;
    }

    public Proveedores( String nombre, String direccion, String telefono, String correo) {
        super(nombre, telefono, correo);
        this.direccion = direccion;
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

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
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
        return  id +") "+nombre +" , "+ telefono;
    }
}
