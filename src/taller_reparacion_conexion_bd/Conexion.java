package taller_reparacion_conexion_bd;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author User
 */
public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/taller_reparacion?useSSL=false&serverTimezone=America/Argentina/Buenos_Aires";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "melchus13";
    
    public static Connection conectar(){
        Connection con = null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USUARIO, PASSWORD);
        }catch(ClassNotFoundException | SQLException e){
            System.err.println("Error de conexion: " + e.getMessage());
        }
        return con;
    }
}
