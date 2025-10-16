/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import modelo.Control;

import modelo.EnumTipoControl;

public class DaoControl{
    private Connection cone;

    public DaoControl() {
        cone=new Conexion().getCone();
    }

    
    public boolean Grabar(Control control) {
        try {
            String sql="insert into Control values(?,?,?,?,?,?,?,?,?)";
            PreparedStatement pstm=cone.prepareCall(sql);
            pstm.setInt(1, control.getId_control());
            pstm.setInt(2, control.getDueno().getId_dueno());
           
          
            pstm.setInt(3, control.getVeterinario().getId_veterinario());
            pstm.setInt(4, control.getMascota().getId_mascota());
            
            pstm.setString(5, control.getDescripcion());
            pstm.setInt(6, control.getCosto_visita());
            pstm.setString(7, control.getTipo_control().toString());
            java.sql.Date fecha=new java.sql.Date(control.getFecha_control().getTime());
            pstm.setDate(8, fecha);
            pstm.setString(9, control.isServicio_domicilio()?"S":"N");
            
            int afect = pstm.executeUpdate();
            return afect>0;            
        } catch (Exception e) {
            System.out.println("error grabar CONTROL:"+e.getMessage());
            return false;
        }
    }

    
    public boolean Eliminar(int id_control) {
         try {
            String sql="delete from Control where id_control=?";
            PreparedStatement pstm=cone.prepareCall(sql);
            pstm.setInt(1, id_control);            
            int afect = pstm.executeUpdate();
            return afect>0;            
        } catch (Exception e) {
            System.out.println("error eliminar control:"+e.getMessage());
            return false;
        }
    }

    
    public Control Buscar(int id_control) {
        try {
            String sql="select * from Control where id_control=?";
            PreparedStatement pstm=cone.prepareCall(sql);
            pstm.setInt(1, id_control);
            ResultSet reg=pstm.executeQuery();
            Control control=null;
            while (reg.next()) {                
                control=new Control();
                control.setId_control(reg.getInt("Id_control"));
                control.setMascota(new DaoMascota().Buscar(reg.getInt("id_mascota")));
                control.setDueno(new DaoPersonaDueno().Buscar(reg.getInt("id_dueno")));
                control.setVeterinario(new DaoPersonaVeterinario().Buscar(reg.getInt("id_veterinario")));
                
                
                
                control.setDescripcion(reg.getNString("Descripcion"));  
                control.setCosto_visita(reg.getInt("Costo_visita"));
                
                control.setTipo_control(reg.getString("tipo_control"));

                control.setFecha_control(new java.util.Date(reg.getDate("fecha_control").getTime()));
                control.setServicio_domicilio(reg.getString("servicio_domicilio").equals("S")?true:false);
                
            }
            return control;
        } catch (Exception e) {
            System.out.println("error buscar Control:"+e.getMessage());
            return null;
        }
    }

    
    public ArrayList<Control> Listar() {
       try {
            String sql="select * from Control ";
            PreparedStatement pstm=cone.prepareCall(sql);
            ArrayList<Control> listado=new ArrayList<>();
            ResultSet reg=pstm.executeQuery();
           
            while (reg.next()) {                
                Control control=new Control();
                control.setId_control(reg.getInt("id_control"));
                
                control.setMascota(new DaoMascota().Buscar(reg.getInt("id_mascota")));
                control.setDueno(new DaoPersonaDueno().Buscar(reg.getInt("id_dueno")));
                control.setVeterinario(new DaoPersonaVeterinario().Buscar(reg.getInt("id_veterinario")));
                
                
                
                control.setDescripcion(reg.getString("descripcion"));  
                control.setCosto_visita(reg.getInt("costo_visita"));
                control.setTipo_control((reg.getString("tipo_control")));
                

                control.setFecha_control(new java.util.Date(reg.getDate("fecha_control").getTime()));
                control.setServicio_domicilio(reg.getString("servicio_domicilio").equals("S")?true:false);
                
               listado.add(control);
            }
            
            return listado;
        } catch (Exception e) {
            System.out.println("error buscar Control:"+e.getMessage());
            return null;
        }
    }

  
    public boolean Modificar(Control control) {
         try {
            String sql="update Control set id_dueno=?,"
                    + "id_veterinario=?,"
                    + "id_mascota=?,"
                    + "descripcion=?,"
                    + "Costo_visita=?,"
                    +"Tipo_control=?,"
                    + "fecha_control=?,"
                    + "servicio_domicilio=? where Id_control=?";
            PreparedStatement pstm=cone.prepareCall(sql);
            pstm.setInt(9, control.getId_control());
            
            
            pstm.setInt(1, control.getDueno().getId_dueno());
            pstm.setInt(2, control.getVeterinario().getId_veterinario());
            pstm.setInt(3, control.getMascota().getId_mascota());
            
            pstm.setString(4, control.getDescripcion());
            pstm.setInt(5, control.getCosto_visita());
            pstm.setString(6, control.getTipo_control().toString());
            
            java.sql.Date fecha=new java.sql.Date(control.getFecha_control().getTime());
            pstm.setDate(7, fecha);
            
            pstm.setString(8, control.isServicio_domicilio()?"S":"N");
            
            
            
            
            int afect = pstm.executeUpdate();
            return afect>0;            
        } catch (Exception e) {
            System.out.println("error modificar Control:"+e.getMessage());
            return false;
        }
    }
    
    
    
}
