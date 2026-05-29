
package main;

// IMPORTA DriverManager
// PERMITE ESTABLECE LA CONEXION CON LA BASE DE DATOS
import java.sql.DriverManager;
// REPRESENTA LA CONCCION ACTIVA ENTRE JAVA Y MYSQL
import java.sql.Connection;
// PERMITE MANEJAR ERRORES RELACIONADOS CON LA BASE DE DATOS 
import java.sql.SQLException;

// DECLARACION DE LA CLASE CONEXION
// ESTA CLASE SE ENCARGARA DE CONECTAR JAVA CON MYSQL
public class Conexion {
    // VARIABLE QUE ALMACENA EL USUARIO DE MYSQL
    // NUESTRO GESTOR TIENE EL USUARIO ROOT
    private static String User ="root";
    // VARIABLE QUE ALMACENA LA CONTRASEÑA DEL USUARIO DEL MYSQL
    private static String Password ="123456789";
    /*
    VARIABLE QUE ALMACENA LA URL de conexion a la base de datos 
    jdbc:mysql:// INDICA QUE SE USARA MYSQL
    localhost: INDICA QUE MYSQL ESTA EN LA MISMA COMPUTADORA
    3306 ES EL PUERTO POR DEFECTO DE MYSQL
    ejemplo1 ES EL NOMBRE DE LA BASE DE DATOS 
    */
    private static String Url ="jdbc:mysql://localhost:3306/ejemplo1";
          
    /* METODO PUBLICO LLAMADO GETCONNCECIION
    DEVUELVE UN OBJETO DE TIPO CONNCECTION
    ESTE METODO INTENTA CONCECTARSE A LA BASE DE DATOS
    */
    public Connection getConnection(){
    Connection conx = null;
    try{
        conx=(Connection)DriverManager.getConnection(Url, User, Password);
        System.out.println("Conexion Establecida");
    }catch(SQLException e){
        System.out.println("Error en la Conexion");
    }
    return conx;
} 
}


