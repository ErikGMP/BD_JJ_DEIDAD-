package abarrotes;

import java.sql.Connection;
import java.sql.DriverManager;

public class conexion {
    
  public conexion() {
      
  }
  public static Connection abrir_conexion() throws Exception{
    try{
        Connection coneccion=null;
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url="jdbc:mysql://localhost/abarrotes";
        String login = "root";
        String password = "ROOT";
        coneccion = DriverManager.getConnection(url,login,password);
        System.out.println("Conexion establecida");
        return coneccion;
    } catch (Exception e) {
        System.out.println(e.getMessage());
        throw e;
    }
    }
}