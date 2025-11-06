/*************************************************************************************************
ARCHIVO : AlquilerDAO.java
FECHA : 31/10/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package dao;

import java.sql.*;
import java.util.Scanner;
import dao.ConexionSQLite;

public class AlquilerDAO {

    public void crearNuevoAlquiler(Scanner sc) {
        Connection con = null;
        try {
            con = ConexionSQLite.conectar();
            con.setAutoCommit(false);
            Statement st = con.createStatement();

            System.out.println("Vehículos disponibles:");
            ResultSet rs = st.executeQuery("SELECT v.id_vehiculo, v.placa, v.modelo, c.nombre AS categoria, c.precio_diario " +
                                          "FROM vehiculos v JOIN categorias c ON v.id_categoria = c.id_categoria " +
                                          "WHERE v.disponible = 1");
            while (rs.next()) {
                System.out.println(rs.getInt("id_vehiculo") + " - " + rs.getString("placa") +
                        " | " + rs.getString("categoria") + " | S/ " + rs.getDouble("precio_diario") + "/día");
            }
            System.out.print("\nSeleccione el ID del vehículo a alquilar: ");
            int idVehiculo = sc.nextInt();

            rs = st.executeQuery("SELECT id_cliente, nombre FROM clientes");
            System.out.println("\nClientes registrados:");
            while (rs.next()) System.out.println(rs.getInt("id_cliente") + " - " + rs.getString("nombre"));
            System.out.print("\nSeleccione el ID del cliente: ");
            int idCliente = sc.nextInt();

            rs = st.executeQuery("SELECT id_empleado, nombre FROM empleados");
            System.out.println("\nEmpleados:");
            while (rs.next()) System.out.println(rs.getInt("id_empleado") + " - " + rs.getString("nombre"));
            System.out.print("\nSeleccione el ID del empleado: ");
            int idEmpleado = sc.nextInt();
            sc.nextLine(); 

            System.out.print("\nIngrese la fecha de inicio (YYYY-MM-DD): ");
            String fechaInicio = sc.nextLine();
            System.out.print("Ingrese la fecha de fin (YYYY-MM-DD): ");
            String fechaFin = sc.nextLine();
            System.out.print("Ingrese la cantidad de días de alquiler: ");
            int dias = sc.nextInt();

            PreparedStatement ps = con.prepareStatement("SELECT c.precio_diario FROM vehiculos v JOIN categorias c ON v.id_categoria = c.id_categoria WHERE v.id_vehiculo = ?");
            ps.setInt(1, idVehiculo);
            ResultSet rsPrecio = ps.executeQuery();
            double precio = 0;
            if (rsPrecio.next()) precio = rsPrecio.getDouble("precio_diario");
            double total = precio * dias;

            ps = con.prepareStatement("INSERT INTO alquileres(fecha_inicio, fecha_fin, id_cliente, id_empleado) VALUES (?,?,?,?)", Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, fechaInicio); ps.setString(2, fechaFin);
            ps.setInt(3, idCliente); ps.setInt(4, idEmpleado);
            ps.executeUpdate();
            
            ResultSet rsId = ps.getGeneratedKeys();
            int idAlquiler = 0;
            if (rsId.next()) idAlquiler = rsId.getInt(1);

            ps = con.prepareStatement("INSERT INTO detalle_alquiler(id_alquiler, id_vehiculo, dias, total) VALUES (?,?,?,?)");
            ps.setInt(1, idAlquiler); ps.setInt(2, idVehiculo);
            ps.setInt(3, dias); ps.setDouble(4, total);
            ps.executeUpdate();

            ps = con.prepareStatement("UPDATE vehiculos SET disponible = 0 WHERE id_vehiculo = ?");
            ps.setInt(1, idVehiculo);
            ps.executeUpdate();

            con.commit();
            System.out.println("\nAlquiler registrado correctamente. Total: S/ " + total);

        } catch (Exception e) {
            System.out.println("Error en el flujo: " + e.getMessage());
            try { if (con != null) con.rollback(); } catch (SQLException e2) {}
        } finally {
            try { if (con != null) { con.setAutoCommit(true); con.close(); } } catch (SQLException e3) {}
        }
    }

    public void obtenerTodosLosAlquileres() {
        String sql = "SELECT a.id_alquiler, a.fecha_inicio, a.fecha_fin, c.nombre AS cliente, e.nombre AS empleado " +
                     "FROM alquileres a " +
                     "JOIN clientes c ON a.id_cliente = c.id_cliente " +
                     "JOIN empleados e ON a.id_empleado = e.id_empleado";
        try (Connection con = ConexionSQLite.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_alquiler") + " | " +
                    rs.getString("fecha_inicio") + " a " + rs.getString("fecha_fin") + " | " +
                    "Cliente: " + rs.getString("cliente") + " | " +
                    "Empleado: " + rs.getString("empleado")
                );
            }
        } catch (Exception e) {
            System.out.println("Error al leer alquileres: " + e.getMessage());
        }
    }

    public void eliminarAlquilerCompleto(int idAlquiler) {
        String sqlDetalle = "DELETE FROM detalle_alquiler WHERE id_alquiler = ?";
        String sqlAlquiler = "DELETE FROM alquileres WHERE id_alquiler = ?";
        Connection con = null;
        try {
            con = ConexionSQLite.conectar();
            con.setAutoCommit(false);

            try (PreparedStatement psDetalle = con.prepareStatement(sqlDetalle)) {
                psDetalle.setInt(1, idAlquiler);
                psDetalle.executeUpdate();
            }
            try (PreparedStatement psAlquiler = con.prepareStatement(sqlAlquiler)) {
                psAlquiler.setInt(1, idAlquiler);
                psAlquiler.executeUpdate();
            }
            
            con.commit();
            System.out.println("Alquiler y su detalle eliminados.");
        } catch (Exception e) {
            System.out.println("Error al eliminar alquiler: " + e.getMessage());
            try { if (con != null) con.rollback(); } catch (SQLException e2) {}
        } finally {
            try { if (con != null) { con.setAutoCommit(true); con.close(); } } catch (SQLException e3) {}
        }
    }
}