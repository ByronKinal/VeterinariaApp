package org.byronpineda.model;
import java.sql.Date;

/**
 *
 * @author klopez
 */
public class Vacunaciones {
    private int id;
    private Date fechaAplicacion;
    private String observaciones;
    private int idMascota;
    private int idVacuna;
    private int idVeterinario;

    public Vacunaciones(Date fechaAplicacion, String observaciones, int idMascota, int idVacuna, int idVeterinario) {
        this.fechaAplicacion = fechaAplicacion;
        this.observaciones = observaciones;
        this.idMascota = idMascota;
        this.idVacuna = idVacuna;
        this.idVeterinario = idVeterinario;
    }

    public Vacunaciones(int id, Date fechaAplicacion, String observaciones, int idMascota, int idVacuna, int idVeterinario) {
        this.id = id;
        this.fechaAplicacion = fechaAplicacion;
        this.observaciones = observaciones;
        this.idMascota = idMascota;
        this.idVacuna = idVacuna;
        this.idVeterinario = idVeterinario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getFechaAplicacion() {
        return fechaAplicacion;
    }

    public void setFechaAplicacion(Date fechaAplicacion) {
        this.fechaAplicacion = fechaAplicacion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public int getIdMascota() {
        return idMascota;
    }

    public void setIdMascota(int idMascota) {
        this.idMascota = idMascota;
    }

    public int getIdVacuna() {
        return idVacuna;
    }

    public void setIdVacuna(int idVacuna) {
        this.idVacuna = idVacuna;
    }

    public int getIdVeterinario() {
        return idVeterinario;
    }

    public void setIdVeterinario(int idVeterinario) {
        this.idVeterinario = idVeterinario;
    }

    @Override
    public String toString() {
        return "Vacunaciones{" + "id=" + id + ", observaciones=" + observaciones + ", idMascota=" + idMascota + ", idVacuna=" + idVacuna + ", idVeterinario=" + idVeterinario + '}';
    }
    
    
    
}

