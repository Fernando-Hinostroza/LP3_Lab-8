/*************************************************************************************************
ARCHIVO : Consultas.java
FECHA : 31/10/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package Ejercicios;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import dao.ConexionSQLite;


public class Consultas {

    public static void main(String[] args) {
        Consultas consultas = new Consultas();
        
        System.out.println("--- 1. Vehículos disponibles (de FlujoAlquiler) ---");
        consultas.consulta1_VehiculosDisponibles();
        
        System.out.println("\n--- 2. Total gastado por cada cliente ---");
        consultas.consulta2_TotalGastadoPorCliente();
        
        System.out.println("\n--- 3. Alquileres por Empleado (Carlos Ramos) ---");
        consultas.consulta3_AlquileresPorEmpleado("Carlos Ramos");
        
        System.out.println("\n--- 4. Vehículos (SUV o Pickup) ---");
        consultas.consulta4_VehiculosPorCategorias();

        System.out.println("\n--- 5. Clientes por DNI (que empieza con '123') ---");
        consultas.consulta5_ClientesPorDNI("123%");
        
        System.out.println("\n--- 6. Alquileres por Rango de Total (200 a 300) ---");
        consultas.consulta6_AlquileresPorRangoDeTotal(200, 300);
        
        System.out.println("\n--- 7. Vehículos NUNCA alquilados ---");
        consultas.consulta7_VehiculosNuncaAlquilados();
    }

    public void consulta1_VehiculosDisponibles() {
        String sql = """
            SELECT v.placa, v.modelo, c.nombre AS categoria, c.precio_diario
            FROM vehiculos v
            JOIN categorias c ON v.id_categoria = c.id_categoria
            WHERE v.disponible = 1
        """;
        try (Connection con = ConexionSQLite.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                System.out.println(
                    rs.getString("placa") + " | " + 
                    rs.getString("modelo") + " | " + 
                    rs.getString("categoria") + " | S/ " + 
                    rs.getDouble("precio_diario")
                );
            }
        } catch (Exception e) {
            System.out.println("Error en consulta 1: " + e.getMessage());
        }
    }

    public void consulta2_TotalGastadoPorCliente() {
        String sql = """
            SELECT c.nombre, SUM(da.total) as TotalGastado
            FROM clientes c
            JOIN alquileres a ON c.id_cliente = a.id_cliente
            JOIN detalle_alquiler da ON a.id_alquiler = da.id_alquiler
            GROUP BY c.nombre
            ORDER BY TotalGastado DESC
        """;
        try (Connection con = ConexionSQLite.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                System.out.println(
                    rs.getString("nombre") + " | Total: S/ " + 
                    rs.getDouble("TotalGastado")
                );
            }
        } catch (Exception e) {
            System.out.println("Error en consulta 2: " + e.getMessage());
        }
    }
    
    public void consulta3_AlquileresPorEmpleado(String nombreEmpleado) {
        String sql = """
            SELECT a.id_alquiler, a.fecha_inicio, c.nombre AS cliente
            FROM alquileres a
            JOIN empleados e ON a.id_empleado = e.id_empleado
            JOIN clientes c ON a.id_cliente = c.id_cliente
            WHERE e.nombre = ?
        """;
        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, nombreEmpleado);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println(
                        "ID Alquiler: " + rs.getInt("id_alquiler") + " | " +
                        "Fecha: " + rs.getString("fecha_inicio") + " | " +
                        "Cliente: " + rs.getString("cliente")
                    );
                }
            }
        } catch (Exception e) {
            System.out.println("Error en consulta 3: " + e.getMessage());
        }
    }

    public void consulta4_VehiculosPorCategorias() {
        String sql = """
            SELECT v.placa, v.modelo, c.nombre AS categoria
            FROM vehiculos v
            JOIN categorias c ON v.id_categoria = c.id_categoria
            WHERE c.nombre = 'SUV' OR c.nombre = 'Pickup'
        """;
         try (Connection con = ConexionSQLite.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                System.out.println(
                    rs.getString("placa") + " | " + 
                    rs.getString("modelo") + " | " + 
                    rs.getString("categoria")
                );
            }
        } catch (Exception e) {
            System.out.println("Error en consulta 4: " + e.getMessage());
        }
    }

    public void consulta5_ClientesPorDNI(String patronDNI) {
        String sql = "SELECT * FROM clientes WHERE dni LIKE ?";
        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, patronDNI);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println(
                        rs.getInt("id_cliente") + " | " +
                        rs.getString("nombre") + " | " +
                        "DNI: " + rs.getString("dni")
                    );
                }
            }
        } catch (Exception e) {
            System.out.println("Error en consulta 5: " + e.getMessage());
        }
    }
    
    public void consulta6_AlquileresPorRangoDeTotal(double min, double max) {
        String sql = """
            SELECT a.id_alquiler, c.nombre AS cliente, da.total
            FROM detalle_alquiler da
            JOIN alquileres a ON da.id_alquiler = a.id_alquiler
            JOIN clientes c ON a.id_cliente = c.id_cliente
            WHERE da.total BETWEEN ? AND ?
        """;
        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setDouble(1, min);
            ps.setDouble(2, max);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println(
                        "ID Alquiler: " + rs.getInt("id_alquiler") + " | " +
                        "Cliente: " + rs.getString("cliente") + " | " +
                        "Total: S/ " + rs.getDouble("total")
                    );
                }
            }
        } catch (Exception e) {
            System.out.println("Error en consulta 6: " + e.getMessage());
        }
    }

    public void consulta7_VehiculosNuncaAlquilados() {
        String sql = """
            SELECT v.placa, v.modelo
            FROM vehiculos v
            LEFT JOIN detalle_alquiler da ON v.id_vehiculo = da.id_vehiculo
            WHERE da.id_detalle IS NULL
        """;
        try (Connection con = ConexionSQLite.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            // Comprobar si el ResultSet está vacío
            if (!rs.isBeforeFirst()) { 
                System.out.println("(No se encontraron vehículos sin alquilar)");
            } 
            
            while (rs.next()) {
                System.out.println(
                    rs.getString("placa") + " | " + 
                    rs.getString("modelo")
                );
            }
        } catch (Exception e) {
            System.out.println("Error en consulta 7: " + e.getMessage());
        }
    }
}
