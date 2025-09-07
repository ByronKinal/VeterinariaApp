package org.byronpineda.model;

 import java.time.LocalDate;

/**
 *
 * @author Klopez
 */
public class Medicamentos {
    private int id;
    private String nombre;
    private String descripcion;
    private int stock;
    private float precioUnitario;
    private LocalDate fechaVencimiento;
    private int idProveedor;

    public Medicamentos(String nombre, String descripcion, int stock, float precioUnitario, LocalDate fechaVencimiento, int idProveedor) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.stock = stock;
        this.precioUnitario = precioUnitario;
        this.fechaVencimiento = fechaVencimiento;
        this.idProveedor = idProveedor;
    }

    public Medicamentos(int id, String nombre, String descripcion, int stock, float precioUnitario, LocalDate fechaVencimiento, int idProveedor) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.stock = stock;
        this.precioUnitario = precioUnitario;
        this.fechaVencimiento = fechaVencimiento;
        this.idProveedor = idProveedor;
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

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public float getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(float precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }

    @Override
    public String toString() {
        return  + id + ") " + nombre + " ," + stock ;
    }
    
    
}

