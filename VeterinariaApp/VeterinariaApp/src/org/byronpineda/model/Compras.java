package org.byronpineda.model;

import java.sql.Date;
import java.time.LocalDate;

/**
 *
 * @author Klopez
 */
public class Compras {
    private int id;
    private LocalDate fechaCompra;
    private double total;
    private String detalle;
    private int idProveedor;

    public Compras(LocalDate fechaCompra, double total, String detalle, int idProveedor) {
        this.fechaCompra = fechaCompra;
        this.total = total;
        this.detalle = detalle;
        this.idProveedor = idProveedor;
    }

    public Compras(int id, LocalDate fechaCompra, double total, String detalle, int idProveedor) {
        this.id = id;
        this.fechaCompra = fechaCompra;
        this.total = total;
        this.detalle = detalle;
        this.idProveedor = idProveedor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(LocalDate fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }

    @Override
    public String toString() {
        return id + " total = " + total + " detalle = " + detalle + " idProveedor = " + idProveedor;
    }
    
    
}

