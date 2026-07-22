
package com.mycompany.proyectocrud.conexion;

//importar librerias y clases
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    //url para conectar a la base de datos
    private static final String URL = "jdbc:mysql://localhost:3306/prueba1";
    
    //usuario de msql
    private static final String USER = "root";
    
    //clave de msql
    private static final String PASWORD = "1234";
    
    
    //metodo para obtener la conexxion de la bd
    public static Connection obtenerConexion() throws SQLException{
    return DriverManager.getConnection(URL, USER, PASWORD);
    }
    
}
