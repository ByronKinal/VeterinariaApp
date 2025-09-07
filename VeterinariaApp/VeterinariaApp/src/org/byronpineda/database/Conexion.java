/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.byronpineda.database;


// jdbc java database connector libreria
// con clases e interfaces para comunicarnos a MySQL
// connection drivermanager sqlException
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author informatica
 */
public class Conexion {
    // singleto, getConexion, getIntance getClass
    private static Conexion instancia;
    
    
    
          
    

    



     private Connection conexion;
    
    private static String url = "jdbc:mysql://127.0.0.1:3306/veterinariaDB?useSSL=false";
    private static String user = "quintov";
    private static String password = "admin";
    private static String driver = "com.mysql.jdbc.Driver";

    private Conexion(){
        conectar();
    }
    
    public void conectar(){
        try {
            Class.forName(driver).newInstance(); //Versiones menores a 8
            conexion = DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException|InstantiationException|
                IllegalAccessException|SQLException ex) { 
        }
    }
    
    public static Conexion getInstancia() {
        if (instancia == null) {
            instancia = new Conexion();
        }
        return instancia;
    }

    public Connection getConexion() {
        try{
            if (conexion != null || conexion.isClosed()) {
                conectar();
            }
        }catch(SQLException e){
            System.out.println("Error al reconectar: " + e.getSQLState());
        }
        return conexion;
    }
            
}

