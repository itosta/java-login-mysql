package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    public static Connection conectar(){
        try {
            // Cargar el driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Cambia usuario/contraseña si usas otro distinto a root
            Connection cn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/sistema_login?serverTimezone=UTC",
                "root",       // tu usuario de MySQL
                "T3awo123" // tu contraseña de MySQL
            );
            return cn;
        } catch (Exception e){
            System.out.println("Error en la conexión: " + e);
        }
        return null;
    }
}
