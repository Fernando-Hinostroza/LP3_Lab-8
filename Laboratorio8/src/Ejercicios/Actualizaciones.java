/*************************************************************************************************
ARCHIVO : Actualizaciones.java
FECHA : 31/10/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package Ejercicios;
import java.sql.Connection;
import java.sql.PreparedStatement;

import dao.ConexionSQLite;

public class Actualizaciones {

    public static void main(String[] args) {
        Actualizaciones admin = new Actualizaciones();

        System.out.println("--- 1. Actualizando estado de vehículo (de FlujoAlquiler) ---");
        admin.actualizacion1_MarcarVehiculoNoDisponible("ABC-123");
        
        System.out.println("\n--- 2. Aumentando precio de categoría 'Económico' ---");
        admin.actualizacion2_AumentarPrecioCategoria("Económico", 90.0);
        
        System.out.println("\n--- 3. Cambiando teléfono de cliente (DNI 12345678) ---");
        admin.actualizacion3_CambiarTelefonoCliente("12345678", "987654321");
    }

    public void actualizacion1_MarcarVehiculoNoDisponible(String placa) {
        String sql = "UPDATE vehiculos SET disponible = 0 WHERE placa = ?";
        
        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, placa);
            int filasAfectadas = ps.executeUpdate();
            System.out.println("Filas afectadas: " + filasAfectadas);

        } catch (Exception e) {
            System.out.println("Error en actualización 1: " + e.getMessage());
        }
    }

    public void actualizacion2_AumentarPrecioCategoria(String nombreCategoria, double nuevoPrecio) {
        String sql = "UPDATE categorias SET precio_diario = ? WHERE nombre = ?";
        
        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, nuevoPrecio);
            ps.setString(2, nombreCategoria);
            int filasAfectadas = ps.executeUpdate();
            System.out.println("Filas afectadas: " + filasAfectadas);

        } catch (Exception e) {
            System.out.println("Error en actualización 2: " + e.getMessage());
        }
    }

    public void actualizacion3_CambiarTelefonoCliente(String dni, String nuevoTelefono) {
        String sql = "UPDATE clientes SET telefono = ? WHERE dni = ?";
        
        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nuevoTelefono);
            ps.setString(2, dni);
            int filasAfectadas = ps.executeUpdate();
            System.out.println("Filas afectadas: " + filasAfectadas);

        } catch (Exception e) {
            System.out.println("Error en actualización 3: " + e.getMessage());
        }
    }
}
