/*************************************************************************************************
ARCHIVO : ClienteDAO.java
FECHA : 31/10/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package dao;

import java.sql.*;
import java.util.Scanner;

public class ClienteDAO {

    public void crearCliente(Scanner sc) {
        System.out.print("Nombre: "); String nombre = sc.nextLine();
        System.out.print("DNI: "); String dni = sc.nextLine();
        System.out.print("Teléfono: "); String telefono = sc.nextLine();
        
        String sql = "INSERT INTO clientes(nombre, dni, telefono) VALUES(?,?,?)";
        
        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, dni);
            ps.setString(3, telefono);
            ps.executeUpdate();
            System.out.println("Cliente creado.");
        } catch (Exception e) {
            System.out.println("Error al crear cliente: " + e.getMessage());
        }
    }

    public void leerClientes() {
        String sql = "SELECT * FROM clientes";
        try (Connection con = ConexionSQLite.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            System.out.println("--- Lista de Clientes ---");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_cliente") + " | " +
                    rs.getString("nombre") + " | DNI: " +
                    rs.getString("dni") + " | Tel: " +
                    rs.getString("telefono")
                );
            }
        } catch (Exception e) {
            System.out.println("Error al leer clientes: " + e.getMessage());
        }
    }

    public void actualizarCliente(Scanner sc) {
        System.out.print("ID del Cliente a actualizar: "); int id = sc.nextInt(); sc.nextLine();
        System.out.print("Nuevo Teléfono: "); String tel = sc.nextLine();
        
        String sql = "UPDATE clientes SET telefono = ? WHERE id_cliente = ?";
        
        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, tel);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("Cliente actualizado.");
        } catch (Exception e) {
            System.out.println("Error al actualizar cliente: " + e.getMessage());
        }
    }

    public void eliminarCliente(Scanner sc) {
        System.out.print("ID del Cliente a eliminar: "); int id = sc.nextInt(); sc.nextLine();
        String sql = "DELETE FROM clientes WHERE id_cliente = ?";
        
        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Cliente eliminado.");
        } catch (Exception e) {
            System.out.println("Error al eliminar (referencias activas?): " + e.getMessage());
        }
    }
}
