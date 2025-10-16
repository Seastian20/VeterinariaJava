/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import modelo.Veterinario;
import modelo.EnumTipoVeterinario;

/**
 *
 * @author Sebastian
 */
public class DaoPersonaVeterinario {
     private Connection cone;
    //crear constructor sin parametros
    public DaoPersonaVeterinario() {
        cone=new Conexion().getCone();
    }
    // metodos CRUD
    public boolean Grabar(Veterinario veterinario){
        try {
            String sql="insert into Veterinario values(?,?,?,?,?)";
            PreparedStatement pstm=cone.prepareCall(sql);
            pstm.setInt(1,  veterinario.getId_veterinario());
            pstm.setInt(2, veterinario.getRut());
            pstm.setString(3, veterinario.getNombre_completo());
            pstm.setInt(4, veterinario.getTelefono());
            pstm.setString(5, veterinario.getTipo_veterinario().toString());
            
            int afectadas = pstm.executeUpdate();
            return afectadas>0;
        } catch (Exception e) {
            System.out.println("Error Al Grabar:"+e.getMessage());
            return false;
        }
    }
    
    public boolean Eliminar(int id_veteriario){
        try {
            String sql="delete from Veterinario where id_veterinario=?";
            PreparedStatement pstm=cone.prepareCall(sql);
            pstm.setInt(1, id_veteriario);
            int afectadas = pstm.executeUpdate();
            return afectadas>0;
        } catch (Exception e) {
            System.out.println("error eliminar:"+e.getMessage());
            return false;
        }
    }
    
    public Veterinario Buscar(int id_veterinario){
        try {
            String sql="select * from Veterinario where id_veterinario=?";
            PreparedStatement pstm=cone.prepareCall(sql);
            pstm.setInt(1, id_veterinario);
            ResultSet reg = pstm.executeQuery();
           Veterinario vt=null;
            while (reg.next()) {                
                vt=new Veterinario();                
                vt.setId_veterinario(reg.getInt("id_veterinario"));
                vt.setRut(reg.getInt("Rut"));
                vt.setNombre_completo(reg.getString("Nombre_completo"));
                vt.setTelefono(reg.getInt("telefono"));
                vt.setTipo_veterinario(reg.getString("tipo_veterinario"));
                        
            }
            return vt;
        } catch (Exception e) {
            System.out.println("Error Buscar Intente Denuevo:"+e.getMessage());
            return null;
        }
    }

    public boolean Modificar(Veterinario veterinario){
        try {
            String sql="update Veterinario set "
                    + "rut=?,Nombre_completo=?"
                    + ",telefono=?,tipo_veterinario=?"
                    + "where  id_veterinario=?";
            PreparedStatement pstm=cone.prepareCall(sql);
            pstm.setInt(5, veterinario.getId_veterinario());
            pstm.setInt(1, veterinario.getRut());
            pstm.setString(2, veterinario.getNombre_completo());
            pstm.setInt(3, veterinario.getTelefono());
            pstm.setString(4,veterinario.getTipo_veterinario().toString());
          
            int afectadas = pstm.executeUpdate();
            return afectadas>0;
        } catch (Exception e) {
            System.out.println("Error Modificar:"+e.getMessage());
            return false;
        }
    }
    
    public ArrayList<Veterinario> Listar(){
        try {
            String sql="select * from Veterinario";
            PreparedStatement pstm=cone.prepareCall(sql);
            ArrayList<Veterinario> listado=new ArrayList<>();
            ResultSet reg = pstm.executeQuery();           
            while (reg.next()) {                
               Veterinario vt=new Veterinario();
                
                vt.setId_veterinario(reg.getInt("id_veterinario"));
                vt.setRut(reg.getInt("rut"));                
                vt.setNombre_completo(reg.getString("Nombre_completo"));
                vt.setTelefono(reg.getInt("telefono"));
                vt.setTipo_veterinario(reg.getString("tipo_veterinario"));
                  
                listado.add(vt);
            }
            return listado;
        } catch (Exception e) {
            System.out.println("Error Listar:"+e.getMessage());
            return null;
        }
    }
    
    
    
    
    
    
    
}

    
    
    
  
    

