package org.byronpineda.model;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
/**
 *
 * @author Klopez
 */
public class Citas {
    private int id;
    private LocalDate fechaCita;
    private LocalTime hora;
    private String motivo;
    private int idMascota;
    private int idVeterinario;
    private String estado;

    public Citas(LocalDate fechaCita, LocalTime hora, String motivo, int idMascota, int idVeterinario, String estado) {
        this.fechaCita = fechaCita;
        this.hora = hora;
        this.motivo = motivo;
        this.idMascota = idMascota;
        this.idVeterinario = idVeterinario;
        this.estado = estado;
    }

    public Citas(int id, LocalDate fechaCita, LocalTime hora, String motivo, int idMascota, int idVeterinario, String estado) {
        this.id = id;
        this.fechaCita = fechaCita;
        this.hora = hora;
        this.motivo = motivo;
        this.idMascota = idMascota;
        this.idVeterinario = idVeterinario;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getFechaCita() {
        return fechaCita;
    }

    public void setFechaCita(LocalDate fechaCita) {
        this.fechaCita = fechaCita;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public int getIdMascota() {
        return idMascota;
    }

    public void setIdMascota(int idMascota) {
        this.idMascota = idMascota;
    }

    public int getIdVeterinario() {
        return idVeterinario;
    }

    public void setIdVeterinario(int idVeterinario) {
        this.idVeterinario = idVeterinario;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return  id + ") " + motivo +" idMascota "+ idMascota +" idVeterinario "+  idVeterinario ;
    }
    
    
    
}
