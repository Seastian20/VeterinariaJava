
package modelo;


public abstract class Persona {
    private int rut ;
    private String Nombre_completo;
    private int telefono;

    public Persona() {
    }

    public Persona(int rut, String Nombre_completo, int telefono) {
      
        this.rut = rut;
        this.Nombre_completo = Nombre_completo;
        this.telefono = telefono;
    }

    public int getRut() {
        return rut;
    }

    public void setRut(int rut) {
        this.rut = rut;
    }

    public String getNombre_completo() {
        return Nombre_completo;
    }

    public void setNombre_completo(String Nombre_completo) {
        this.Nombre_completo = Nombre_completo;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Persona{" + "id_persona=" + ", rut=" + rut + ", Nombre_completo=" + Nombre_completo + ", telefono=" + telefono + '}';
    }
    
    
    
    
}
