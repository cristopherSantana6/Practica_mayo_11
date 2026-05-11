package ni.edu.uam.config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    public static Connection conectar(){
        Connection con = null;
        try{
            String url = "jdcb:sqlserver://localhost:1433;" +
                    "databaseName=tienda; encrypt=true; trustServerCertificate=true;";
            String user = "sa";
            String pw ="123";

            con = DriveManager.getConnection(url, user, pw);
            System.out.println("Conexion exitosa");


        }
        catch (java.sql.SQLException e) {
            System.out.println("SQLSTATE (%s): %\n", e.getSQLState(), e.getMessage());

        }
        catch(Exception e){
            System.out.println("Error al conectar: " + e.getMessage());

        }
        return con;
        }
}
