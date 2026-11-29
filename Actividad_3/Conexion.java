/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bancomexicano;
import java.sql.Connection;
import java.sql.DriverManager;


/**
 *
 * @author Alan_Gastelum
 */
public class Conexion {

    public Connection getConnection() {

        Connection con = null;

        String base = "bancobd";
        String url = "jdbc:mysql://localhost:3306/" + base;
        String user = "root";
        String password = "";

        try {
            
            con = (Connection) DriverManager.getConnection(url, user, password);
            
        } catch (Exception e) {
            System.err.println("error: " + e);
        }

        return con;
        
    }
    
}