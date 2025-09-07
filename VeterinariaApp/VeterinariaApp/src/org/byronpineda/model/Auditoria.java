/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.byronpineda.model;

import java.time.LocalDate;
import java.util.Date;

public class Auditoria {
    private int idAuditoria;
    private String accion;
    private int idCliente;
    private LocalDate fecha;
    private String usuario;

    public Auditoria() {
    }

    public Auditoria(int idAuditoria,  int idCliente, LocalDate fecha, String usuario,String accion) {
        this.idAuditoria = idAuditoria;
        this.accion = accion;
        this.idCliente = idCliente;
        this.fecha = fecha;
        this.usuario = usuario;
    }

    public Auditoria(String accion, int idCliente, LocalDate fecha, String usuario) {
        this.accion = accion;
        this.idCliente = idCliente;
        this.fecha = fecha;
        this.usuario = usuario;
    }
    
    

    // Getters y Setters
    public int getIdAuditoria() {
        return idAuditoria;
    }

    public void setIdAuditoria(int idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
}
