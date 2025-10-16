/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Sebastian
 */
public class Dueno extends Persona {
  private int id_dueno;
  private String ComunaDueno;

    public Dueno() {
    }

    public Dueno(int id_dueno, String ComunaDueno, int rut, String Nombre_completo, int telefono) {
        super(rut, Nombre_completo, telefono);
        this.id_dueno = id_dueno;
        this.ComunaDueno = ComunaDueno;
    }

    public Dueno(int id_dueno, String ComunaDueno, int rut, int Nombre_completo, int telefono) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public int getId_dueno() {
        return id_dueno;
    }

    public void setId_dueno(int id_dueno) {
        this.id_dueno = id_dueno;
    }

    public String getComunaDueno() {
        return ComunaDueno;
    }

    public void setComunaDueno(String ComunaDueno) {
        this.ComunaDueno = ComunaDueno;
    }

    @Override
    public String toString() {
        return super.toString()+"Dueno{" + "id_dueno=" + id_dueno + ", ComunaDueno=" + ComunaDueno + '}';
    }
 
  
  
}

    