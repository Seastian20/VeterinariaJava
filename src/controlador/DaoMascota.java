/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import modelo.EnumTipoMascota;
import modelo.mascota;

/**
 *
 * @author Sebastian
 */
public class DaoMascota {
    private Connection cone;

    public DaoMascota() {
        cone = new Conexion().getCone();
    }

    
    public boolean Grabar(mascota mascot) {
        try {
            String sql="insert into mascota values(?,?,?,?,?)";
            PreparedStatement pstm=cone.prepareCall(sql);
            pstm.setInt(1, mascot.getId_mascota());
            pstm.setString(2, mascot.getRaza());
            pstm.setString(3, mascot.getPrimer_nombre());
            pstm.setString(4, mascot.getSegundo_nombre());
            pstm.setString(5, mascot.getTipo_mascota());
            int afectadas=pstm.executeUpdate();
            return afectadas>0;
        } catch (Exception e) {
            System.out.println("Error Grabar Mascota:"+e.getMessage());
            return false;
        }
    }

   
    public mascota Buscar(int Id_mascota) {
        try {
            String sql="select * from mascota where id_mascota=?";
            PreparedStatement pstm=cone.prepareCall(sql);
            pstm.setInt(1, Id_mascota);
            ResultSet reg=pstm.executeQuery();
            mascota mascot=null;
            while (reg.next()) {                
                mascot=new mascota();
                mascot.setId_mascota(reg.getInt("id_mascota"));
                mascot.setRaza(reg.getString("raza"));
                mascot.setPrimer_nombre(reg.getString("Primer_nombre"));
                mascot.setSegundo_nombre(reg.getString("Segundo_nombre"));
                mascot.setTipo_mascota(reg.getString("tipo_mascota"));
                
            }
            return mascot;
        } catch (Exception e) {
            System.out.println("error buscar Mascota:"+e.getMessage());
            return null;
        }
    }

   
    public ArrayList<mascota> Listar() {
     
        
         try {
            String sql="select * from mascota";
            PreparedStatement pstm=cone.prepareCall(sql);
            ArrayList<mascota> listado=new ArrayList<>();
            ResultSet reg=pstm.executeQuery();

            while (reg.next()) {                
                mascota mascot=new mascota();
                mascot.setId_mascota(reg.getInt("id_mascota"));
                mascot.setRaza(reg.getString("raza"));
                mascot.setPrimer_nombre(reg.getString("Primer_nombre"));
                mascot.setSegundo_nombre(reg.getString("Segundo_nombre"));
                mascot.setTipo_mascota(reg.getString("tipo_mascota"));
                listado.add(mascot);
            }
            return listado;
        } catch (Exception e) {
            System.out.println("error buscar Mascota:"+e.getMessage());
            return null;
        }
        
        
        
    }
        public boolean Eliminar(int id_mascota){
        try {
            String sql="delete from Mascota where id_mascota=?";
            PreparedStatement pstm=cone.prepareCall(sql);
            pstm.setInt(1, id_mascota);
            int afectadas = pstm.executeUpdate();
            return afectadas>0;
        } catch (Exception e) {
            System.out.println("error eliminar:"+e.getMessage());
            return false;
        }
    
    }
        
        public boolean Modificar( mascota mascota) {
         try {
            String sql="update mascota set raza =?,"                          
                    + "primer_nombre=?,"
                    + "segundo_nombre=?,"
                    +"tipo_mascota=? where id_mascota=?"
                    ;
            PreparedStatement pstm=cone.prepareCall(sql);
            pstm.setInt(5, mascota.getId_mascota());
            pstm.setString(1, mascota.getRaza());
            pstm.setString(2, mascota.getPrimer_nombre());
            pstm.setString(3, mascota.getSegundo_nombre());
            pstm.setString(4, mascota.getTipo_mascota().toString());
            int afect = pstm.executeUpdate();
            return afect>0;            
        } catch (Exception e) {
            System.out.println("Error Modificar Mascota:"+e.getMessage());
            return false;
        }
    }
        
        
        
        
        
        
    }
       