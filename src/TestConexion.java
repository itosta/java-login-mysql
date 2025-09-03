import java.sql.Connection;
import java.sql.DriverManager;

public class TestConexion {
    public static void main(String[] args) {
        try {
            // Cargar el driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Intentar conexión
            Connection cn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/sistema_login?serverTimezone=UTC",
                "root",         // tu usuario MySQL
                "T3awo123" // tu contraseña MySQL
            );
            
            System.out.println("✅ Conexión exitosa a la base de datos.");
            cn.close();
        } catch (Exception e) {
            System.out.println("❌ Error de conexión: " + e);
        }
    }
}
