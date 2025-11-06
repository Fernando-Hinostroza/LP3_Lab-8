/*************************************************************************************************
ARCHIVO : EmpleadoDAO.java
FECHA : 31/10/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package dao;

import java.sql.*;
import java.util.Scanner;
import dao.ConexionSQLite;

public class EmpleadoDAO {

    public void crearEmpleado(Scanner sc) {
        System.out.print("Nombre: "); String nombre = sc.nextLine();
        System.out.print("Cargo: "); String cargo = sc.nextLine();
        String sql = "INSERT INTO empleados(nombre, cargo) VALUES(?,?)";
        
        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, cargo);
            ps.executeUpdate();
            System.out.println("Empleado creado.");
        } catch (Exception e) {
            System.out.println("Error al crear empleado: " + e.getMessage());
        }
    }

    public void leerEmpleados() {
        String sql = "SELECT * FROM empleados";
        try (Connection con = ConexionSQLite.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            System.out.println("--- Lista de Empleados ---");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_empleado") + " | " +
                    rs.getString("nombre") + " | Cargo: " +
                    rs.getString("cargo")
                );
            }
        } catch (Exception e) {
            System.out.println("Error al leer empleados: " + e.getMessage());
        }
    }

    public void actualizarEmpleado(Scanner sc) {
        System.out.print("ID Empleado a actualizar: "); int idUp = sc.nextInt(); sc.nextLine();
        System.out.print("Nuevo Cargo: "); String nCargo = sc.nextLine();
        String sql = "UPDATE empleados SET cargo = ? WHERE id_empleado = ?";
        
        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nCargo);
            ps.setInt(2, idUp);
            ps.executeUpdate();
            System.out.println("Empleado actualizado.");
        } catch (Exception e) {
            System.out.println("Error al actualizar empleado: " + e.getMessage());
        }
    }

    public void eliminarEmpleado(Scanner sc) {
        System.out.print("ID Empleado a eliminar: "); int idDel = sc.nextInt(); sc.nextLine();
        String sql = "DELETE FROM empleados WHERE id_empleado = ?";
        
        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idDel);
            ps.executeUpdate();
            System.out.println("Empleado eliminado.");
        } catch (Exception e) {
            System.out.println("Error al eliminar (referencias activas?): " + e.getMessage());
        }
    }
}