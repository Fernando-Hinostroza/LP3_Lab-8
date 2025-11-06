/*************************************************************************************************
ARCHIVO : ConexionSQLite.java
FECHA : 31/10/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package conexion;
import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionSQLite {
    private static Connection con = null;

    public static Connection conectar() {
        try {
            Class.forName("org.sqlite.JDBC");
            con = DriverManager.getConnection("jdbc:sqlite:sistema_alquiler.db");
            System.out.println("Conectado a SQLite correctamente.");
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return con;
    }

    public static void cerrar() {
        try {
            if (con != null) con.close();
        } catch (Exception e) {
            System.out.println("Error al cerrar conexión: " + e.getMessage());
        }
    }
}
