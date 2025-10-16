/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package modelo;

import java.util.Date;

/**
 *
 * @author Sebastian
 */
public class Control {
    private int id_control;
    
    private mascota mascota;
    private Dueno dueno;
    private Veterinario veterinario;
    
    private String descripcion;
    private int costo_visita;
    private String tipo_control;
    private Date fecha_control;
    private boolean servicio_domicilio;

    public Control() {
    }

    public Control(int id_control, mascota mascota, Dueno dueno, Veterinario veterinario, String descripcion, int costo_visita, String tipo_control, Date fecha_control, boolean servicio_domicilio) {
        this.id_control = id_control;
        this.mascota = mascota;
        this.dueno = dueno;
        this.veterinario = veterinario;
        this.descripcion = descripcion;
        this.costo_visita = costo_visita;
        this.tipo_control = tipo_control;
        this.fecha_control = fecha_control;
        this.servicio_domicilio = servicio_domicilio;
    }

    public int getId_control() {
        return id_control;
    }

    public void setId_control(int id_control) {
        this.id_control = id_control;
    }

    public mascota getMascota() {
        return mascota;
    }

    public void setMascota(mascota mascota) {
        this.mascota = mascota;
    }

    public Dueno getDueno() {
        return dueno;
    }

    public void setDueno(Dueno dueno) {
        this.dueno = dueno;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(Veterinario veterinario) {
        this.veterinario = veterinario;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCosto_visita() {
        return costo_visita;
    }

    public void setCosto_visita(int costo_visita) {
        this.costo_visita = costo_visita;
    }

    public String getTipo_control() {
        return tipo_control;
    }

    public void setTipo_control(String tipo_control) {
        this.tipo_control = tipo_control;
    }

    public Date getFecha_control() {
        return fecha_control;
    }

    public void setFecha_control(Date fecha_control) {
        this.fecha_control = fecha_control;
    }

    public boolean isServicio_domicilio() {
        return servicio_domicilio;
    }

    public void setServicio_domicilio(boolean servicio_domicilio) {
        this.servicio_domicilio = servicio_domicilio;
    }

    @Override
    public String toString() {
        return "Control{" + "id_control=" + id_control + ", mascota=" + mascota + ", dueno=" + dueno + ", veterinario=" + veterinario + ", descripcion=" + descripcion + ", costo_visita=" + costo_visita + ", tipo_control=" + tipo_control + ", fecha_control=" + fecha_control + ", servicio_domicilio=" + servicio_domicilio + '}';
    }

    
    
    
    
    
}
