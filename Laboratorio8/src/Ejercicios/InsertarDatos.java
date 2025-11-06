/*************************************************************************************************
ARCHIVO : InsertarDatos.java
FECHA : 31/10/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package Ejercicios;
import java.sql.*;

import dao.ConexionSQLite;

public class InsertarDatos {
    public static void main(String[] args) {
        try (Connection con = ConexionSQLite.conectar()) {
            con.setAutoCommit(false);
            PreparedStatement ps;

            // Categorías
            ps = con.prepareStatement("INSERT INTO categorias(nombre, precio_diario) VALUES(?,?)");
            String[][] categorias = {
                {"Económico","80"},
                {"SUV","150"},
                {"Pickup","200"},
                {"Deportivo","250"}
            };
            for (String[] c : categorias) {
                ps.setString(1, c[0]);
                ps.setDouble(2, Double.parseDouble(c[1]));
                ps.executeUpdate();
            }

            // Clientes
            ps = con.prepareStatement("INSERT INTO clientes(nombre,dni,telefono) VALUES(?,?,?)");
            ps.setString(1,"Miguel Isac"); ps.setString(2,"12345678"); ps.setString(3,"999111222"); ps.executeUpdate();
            ps.setString(1,"Ana López"); ps.setString(2,"87654321"); ps.setString(3,"988776655"); ps.executeUpdate();

            // Empleados
            ps = con.prepareStatement("INSERT INTO empleados(nombre,cargo) VALUES(?,?)");
            ps.setString(1,"Carlos Ramos"); ps.setString(2,"Vendedor"); ps.executeUpdate();
            ps.setString(1,"Luis Torres"); ps.setString(2,"Administrador"); ps.executeUpdate();

            // Vehículos
            ps = con.prepareStatement("INSERT INTO vehiculos(placa,modelo,id_categoria,disponible) VALUES(?,?,?,?)");
            ps.setString(1,"ABC-123"); ps.setString(2,"Toyota Yaris 2020"); ps.setInt(3,1); ps.setInt(4,1); ps.executeUpdate();
            ps.setString(1,"XYZ-987"); ps.setString(2,"Nissan Kicks 2021"); ps.setInt(3,2); ps.setInt(4,1); ps.executeUpdate();

            // Alquiler
            ps = con.prepareStatement("INSERT INTO alquileres(fecha_inicio,fecha_fin,id_cliente,id_empleado) VALUES(?,?,?,?)");
            ps.setString(1,"2025-10-17"); ps.setString(2,"2025-10-20"); ps.setInt(3,1); ps.setInt(4,1); ps.executeUpdate();

            // Detalle de Alquiler
            ps = con.prepareStatement("INSERT INTO detalle_alquiler(id_alquiler,id_vehiculo,dias,total) VALUES(?,?,?,?)");
            ps.setInt(1,1); ps.setInt(2,1); ps.setInt(3,3); ps.setDouble(4,240); ps.executeUpdate();

            con.commit();
            System.out.println("Datos insertados correctamente.");

        } catch (Exception e) {
            System.out.println("Error al insertar datos: " + e.getMessage());
        }
    }
}
