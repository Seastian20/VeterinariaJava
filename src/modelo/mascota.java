
package modelo;

// vendria siendo este como si fuera el cliente, del ejercicio . ()
public class mascota {
   
  private int id_mascota;
  private String raza;
  private String primer_nombre;
  private String segundo_nombre;
  private String tipo_mascota;

    public mascota() {
    }

    public mascota(int id_mascota, String raza, String primer_nombre, String segundo_nombre, String tipo_mascota) {
        this.id_mascota = id_mascota;
        this.raza = raza;
        this.primer_nombre = primer_nombre;
        this.segundo_nombre = segundo_nombre;
        this.tipo_mascota = tipo_mascota;
    }

    public int getId_mascota() {
        return id_mascota;
    }

    public void setId_mascota(int id_mascota) {
        this.id_mascota = id_mascota;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getPrimer_nombre() {
        return primer_nombre;
    }

    public void setPrimer_nombre(String primer_nombre) {
        this.primer_nombre = primer_nombre;
    }

    public String getSegundo_nombre() {
        return segundo_nombre;
    }

    public void setSegundo_nombre(String segundo_nombre) {
        this.segundo_nombre = segundo_nombre;
    }

    public String getTipo_mascota() {
        return tipo_mascota;
    }

    public void setTipo_mascota(String tipo_mascota) {
        this.tipo_mascota = tipo_mascota;
    }

    @Override
    public String toString() {
        return "mascota{" + "id_mascota=" + id_mascota + ", raza=" + raza + ", primer_nombre=" + primer_nombre + ", segundo_nombre=" + segundo_nombre + ", tipo_mascota=" + tipo_mascota + '}';
    }

   
  
}

 