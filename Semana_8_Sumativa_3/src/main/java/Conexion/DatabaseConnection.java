/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author faxin
 */
public class DatabaseConnection {
    private static final String URL="jdbc:mysql://localhost:3306/speedfast_db?useSSL=false&serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String PASS = "0000";
    
    private DatabaseConnection() {};
    
    public static Connection connect() throws SQLException{
        try{
            return DriverManager.getConnection(URL,USUARIO,PASS);
            
        }catch(SQLException e){
            throw new RuntimeException("Error al conectar con la base de datos", e);
        }
    }
}
