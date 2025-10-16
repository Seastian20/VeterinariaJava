/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import modelo.Dueno;
import modelo.EnumComunaDueno;

/**
 *
 * @author Sebastian
 */
public class DaoPersonaDueno {
    //crear un atributo de tipo conexion
    private Connection cone;
    //crear constructor sin parametros
    public DaoPersonaDueno() {
        cone=new Conexion().getCone();
    }
    // metodos CRUD
    public boolean Grabar(Dueno dueno){
        try {
            String sql="insert into Dueno values(?,?,?,?,?)";
            PreparedStatement pstm=cone.prepareCall(sql);
            pstm.setInt(1,  dueno.getId_dueno());
            pstm.setInt(2, dueno.getRut());
            pstm.setString(3, dueno.getNombre_completo());
            pstm.setInt(4, dueno.getTelefono());
            pstm.setString(5, dueno.getComunaDueno());
            
            int afectadas = pstm.executeUpdate();
            return afectadas>0;
        } catch (Exception e) {
            System.out.println("Error Al Grabar:"+e.getMessage());
            return false;
        }
    }
    
    public boolean Eliminar(int id_dueno){
        try {
            String sql="delete from Dueno where id_dueno=?";
            PreparedStatement pstm=cone.prepareCall(sql);
            pstm.setInt(1, id_dueno);
            int afectadas = pstm.executeUpdate();
            return afectadas>0;
        } catch (Exception e) {
            System.out.println("error eliminar:"+e.getMessage());
            return false;
        }
    }
    
    public Dueno Buscar(int id_dueno){
        try {
            String sql="select * from Dueno where id_dueno=?";
            PreparedStatement pstm=cone.prepareCall(sql);
            pstm.setInt(1, id_dueno);
            ResultSet reg = pstm.executeQuery();
            Dueno dn=null;
            while (reg.next()) {                
                dn=new Dueno();                
                dn.setId_dueno(reg.getInt("id_dueno"));
                dn.setRut(reg.getInt("Rut"));
                dn.setNombre_completo(reg.getString("Nombre_completo"));
                dn.setTelefono(reg.getInt("telefono"));
                dn.setComunaDueno(reg.getString("ComunaDueno"));
            }
            return dn;
        } catch (Exception e) {
            System.out.println("Error Buscar Intente Denuevo:"+e.getMessage());
            return null;
        }
    }

    public boolean Modificar(Dueno dueno){
        try {
            String sql="update Dueno set "
                    + "rut=?,Nombre_completo=?"
                    + ",telefono=?,ComunaDueno=?"
                    + "where  id_dueno=?";
            PreparedStatement pstm=cone.prepareCall(sql);
            pstm.setInt(5, dueno.getId_dueno());
            pstm.setInt(1, dueno.getRut());
            pstm.setString(2, dueno.getNombre_completo());
            pstm.setInt(3, dueno.getTelefono());
            pstm.setString(4,dueno.getComunaDueno().toString());
          
            int afectadas = pstm.executeUpdate();
            return afectadas>0;
        } catch (Exception e) {
            System.out.println("Error Modificar:"+e.getMessage());
            return false;
        }
    }

    public ArrayList<Dueno> Listar(){
        try {
            String sql="select * from Dueno";
            PreparedStatement pstm=cone.prepareCall(sql);
            ArrayList<Dueno> listado=new ArrayList<>();
            ResultSet reg = pstm.executeQuery();           
            while (reg.next()) {                
               Dueno dn=new Dueno();
                
                dn.setId_dueno(reg.getInt("id_dueno"));
                dn.setRut(reg.getInt("rut"));                
                dn.setNombre_completo(reg.getString("Nombre_completo"));
                dn.setTelefono(reg.getInt("telefono"));
                dn.setComunaDueno(reg.getString("ComunaDueno"));
                listado.add(dn);
            }
            return listado;
        } catch (Exception e) {
            System.out.println("Error Listar:"+e.getMessage());
            return null;
        }
    }
    
    
    
    
    
    
    
}
