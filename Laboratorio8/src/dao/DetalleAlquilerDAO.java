/*************************************************************************************************
ARCHIVO : DetalleAlquilerDAO.java
FECHA : 31/10/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package dao;

import java.sql.*;
import dao.ConexionSQLite;

public class DetalleAlquilerDAO {

    public void obtenerTodosLosDetalles() {
        String sql = "SELECT d.id_detalle, d.id_alquiler, v.placa, d.dias, d.total " +
                     "FROM detalle_alquiler d " +
                     "JOIN vehiculos v ON d.id_vehiculo = v.id_vehiculo";
        try (Connection con = ConexionSQLite.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_detalle") + " | " +
                    "Alquiler ID: " + rs.getInt("id_alquiler") + " | " +
                    "Placa: " + rs.getString("placa") + " | " +
                    "Días: " + rs.getInt("dias") + " | " +
                    "Total: S/ " + rs.getDouble("total")
                );
            }
        } catch (Exception e) {
            System.out.println("Error al leer detalles: " + e.getMessage());
        }
    }
}