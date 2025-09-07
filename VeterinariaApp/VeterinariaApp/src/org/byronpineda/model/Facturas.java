package org.byronpineda.model;

import java.sql.Date;
import java.time.LocalDate;

/**
 *
 * @author Klopez
 */
public class Facturas {
    private int id;
    private LocalDate fechaEmision;
    private double total;
    private String metodoPago;
    private int idCliente;
    private int idEmpleado;

    public Facturas(LocalDate fechaEmision, double total, String metodoPago, int idCliente, int idEmpleado) {
        this.fechaEmision = fechaEmision;
        this.total = total;
        this.metodoPago = metodoPago;
        this.idCliente = idCliente;
        this.idEmpleado = idEmpleado;
    }

    public Facturas(int id, LocalDate fechaEmision, double total, String metodoPago, int idCliente, int idEmpleado) {
        this.id = id;
        this.fechaEmision = fechaEmision;
        this.total = total;
        this.metodoPago = metodoPago;
        this.idCliente = idCliente;
        this.idEmpleado = idEmpleado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    @Override
    public String toString() {
        return  id + " " + fechaEmision + " total = " + total + " " + metodoPago + " idCliente " + idCliente + " idEmpleado " + idEmpleado ;
    }
    
    
}
