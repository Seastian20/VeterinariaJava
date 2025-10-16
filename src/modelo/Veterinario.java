/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Sebastian
 */
public class Veterinario extends Persona {
    private int id_veterinario;
    private String tipo_veterinario;

    public Veterinario() {
    }

    public Veterinario(int id_veterinario, String tipo_veterinario, int rut, String Nombre_completo, int telefono) {
        super(rut, Nombre_completo, telefono);
        this.id_veterinario = id_veterinario;
        this.tipo_veterinario = tipo_veterinario;
    }

    public Veterinario(int id_veterinario, String tipo_veterinario, int rut, int Nombre_completo, int telefono) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public int getId_veterinario() {
        return id_veterinario;
    }

    public void setId_veterinario(int id_veterinario) {
        this.id_veterinario = id_veterinario;
    }

    public String getTipo_veterinario() {
        return tipo_veterinario;
    }

    public void setTipo_veterinario(String tipo_veterinario) {
        this.tipo_veterinario = tipo_veterinario;
    }

    @Override
    public String toString() {
        return super.toString()+"Veterinario{" + "id_veterinario=" + id_veterinario + ", tipo_veterinario=" + tipo_veterinario + '}';
    }
    
    
    

    
}
