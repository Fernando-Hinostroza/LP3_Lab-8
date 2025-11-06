/*************************************************************************************************
ARCHIVO : Eliminaciones.java
FECHA : 31/10/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package Ejercicios;
import java.sql.Connection;
import java.sql.PreparedStatement;

import dao.ConexionSQLite;

public class Eliminaciones {

    public static void main(String[] args) {
        Eliminaciones admin = new Eliminaciones();
        
        System.out.println("--- 1. Eliminación SEGURA (Fallará por FOREIGN KEY) ---");
        System.out.println("Intentando eliminar categoría 'Económico' (ID 1) que tiene vehículos asociados...");
        admin.eliminacion1_CategoriaConVehiculos(1);

        System.out.println("\n--- 2. Eliminación simple (Empleado sin referencias) ---");
        System.out.println("Intentando eliminar empleado 'Luis Torres'...");
        admin.eliminacion2_EmpleadoSimple("Luis Torres");
        
        System.out.println("\n--- 3. Eliminación ordenada (Alquiler y su Detalle) ---");
        System.out.println("Eliminando alquiler con ID 1 (y sus detalles asociados) ...");
        admin.eliminacion3_AlquilerCompleto(1);
    }

    public void eliminacion1_CategoriaConVehiculos(int idCategoria) {
        String sql = "DELETE FROM categorias WHERE id_categoria = ?";
        
        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idCategoria);
            ps.executeUpdate();
            System.out.println("Categoría eliminada (Esto no debería pasar si PRAGMA foreign_keys=ON).");

        } catch (Exception e) {
            System.err.println("Error en eliminación 1: " + e.getMessage());
            System.out.println("(Resultado esperado: La eliminación falló debido a la restricción FOREIGN KEY)");
        }
    }

    public void eliminacion2_EmpleadoSimple(String nombreEmpleado) {
        String sql = "DELETE FROM empleados WHERE nombre = ?";
        
        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombreEmpleado);
            int filasAfectadas = ps.executeUpdate();
            System.out.println("Filas afectadas: " + filasAfectadas);

        } catch (Exception e) {
            System.err.println("Error en eliminación 2: " + e.getMessage());
            System.out.println("(Si falla, es porque el empleado tiene alquileres asociados)");
        }
    }

    public void eliminacion3_AlquilerCompleto(int idAlquiler) {
        String sqlDetalle = "DELETE FROM detalle_alquiler WHERE id_alquiler = ?";
        String sqlAlquiler = "DELETE FROM alquileres WHERE id_alquiler = ?";
        
        Connection con = null;
        try {
            con = ConexionSQLite.conectar();
            con.setAutoCommit(false);

            try(PreparedStatement psDetalle = con.prepareStatement(sqlDetalle)) {
                psDetalle.setInt(1, idAlquiler);
                int filasDetalle = psDetalle.executeUpdate();
                System.out.println("Filas de 'detalle_alquiler' eliminadas: " + filasDetalle);
            }
            
            try(PreparedStatement psAlquiler = con.prepareStatement(sqlAlquiler)) {
                psAlquiler.setInt(1, idAlquiler);
                int filasAlquiler = psAlquiler.executeUpdate();
                System.out.println("Filas de 'alquileres' eliminadas: " + filasAlquiler);
            }
            
            con.commit();
            System.out.println("Eliminación de alquiler completo exitosa.");

        } catch (Exception e) {
            System.err.println("Error en eliminación 3: " + e.getMessage());
            try {
                if (con != null) con.rollback();
            } catch (Exception e2) {
                System.err.println("Error en rollback: " + e2.getMessage());
            }
        } finally {
            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
