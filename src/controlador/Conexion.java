/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author Sebastian
 */
public class Conexion {
   
     //atributo de conexion
    private Connection cone;
    //crear constructor sin parametros

    public Conexion() {
        try {
           Class.forName("oracle.jdbc.OracleDriver");
           cone=DriverManager
                   .getConnection("jdbc:oracle:thin:@localhost:1521:xe",
                           "OLA", "OLA"); 
        } catch (Exception e) {
            System.out.println("Error Conexion:"+e.getMessage());
        }
    }
    //crear el getter al atributo
    public Connection getCone() {
        return cone;
    }
    
    
    
   
}
