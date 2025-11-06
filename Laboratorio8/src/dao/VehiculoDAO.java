/*************************************************************************************************
ARCHIVO : VehiculoDAO.java
FECHA : 31/10/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package dao;

import java.sql.*;
import java.util.Scanner;
import dao.ConexionSQLite;

public class VehiculoDAO {

    public void crearVehiculo(Scanner sc) {
        System.out.print("Placa: "); String placa = sc.nextLine();
        System.out.print("Modelo: "); String modelo = sc.nextLine();
        System.out.print("ID Categoría: "); int catId = sc.nextInt(); sc.nextLine();
        
        String sql = "INSERT INTO vehiculos(placa, modelo, id_categoria, disponible) VALUES(?,?,?,1)";
        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, placa);
            ps.setString(2, modelo);
            ps.setInt(3, catId);
            ps.executeUpdate();
            System.out.println("Vehículo creado.");
        } catch (Exception e) {
            System.out.println("Error al crear vehículo: " + e.getMessage());
        }
    }

    public void leerVehiculos() {
        String sql = "SELECT v.id_vehiculo, v.placa, v.modelo, c.nombre AS categoria, v.disponible " +
                     "FROM vehiculos v JOIN categorias c ON v.id_categoria = c.id_categoria";
        try (Connection con = ConexionSQLite.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                String estado = rs.getInt("disponible") == 1 ? "Disponible" : "Alquilado";
                System.out.println(
                    rs.getInt("id_vehiculo") + " | " +
                    rs.getString("placa") + " | " +
                    rs.getString("modelo") + " | " +
                    rs.getString("categoria") + " | " + estado
                );
            }
        } catch (Exception e) {
            System.out.println("Error al leer vehículos: " + e.getMessage());
        }
    }

    public void actualizarVehiculo(Scanner sc) {
        System.out.print("ID Vehículo a actualizar: "); int idUp = sc.nextInt(); sc.nextLine();
        System.out.print("Nuevo estado (1=Disp, 0=No Disp): "); int est = sc.nextInt(); sc.nextLine();
        String sql = "UPDATE vehiculos SET disponible = ? WHERE id_vehiculo = ?";
        
        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, est);
            ps.setInt(2, idUp);
            ps.executeUpdate();
            System.out.println("Vehículo actualizado.");
        } catch (Exception e) {
            System.out.println("Error al actualizar vehículo: " + e.getMessage());
        }
    }

    public void eliminarVehiculo(Scanner sc) {
        System.out.print("ID Vehículo a eliminar: "); int idDel = sc.nextInt(); sc.nextLine();
        String sql = "DELETE FROM vehiculos WHERE id_vehiculo = ?";
        
        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idDel);
            ps.executeUpdate();
            System.out.println("Vehículo eliminado.");
        } catch (Exception e) {
            System.out.println("Error al eliminar (referencias activas?): " + e.getMessage());
        }
    }
}