/*************************************************************************************************
ARCHIVO : GestorVehiculos.java
FECHA : 31/10/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package Actividades;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GestorVehiculos {

	private static final String URL = "jdbc:sqlite:alquiler_vehiculos.db";

	private Connection conectar() throws SQLException, ClassNotFoundException {
		Class.forName("org.sqlite.JDBC");
		return DriverManager.getConnection(URL);
	}

	public void insertarVehiculo(String placa, String marca, String modelo, int anio, double precioDia, int tipoId) {
		String sql = """
				INSERT INTO Vehiculos(placa, marca, modelo, anio, precio_dia, tipo_id) 
				VALUES(?,?,?,?,?,?)
				""";

		try (Connection con = this.conectar();
				PreparedStatement pstmt = con.prepareStatement(sql)) {

			pstmt.setString(1, placa);
			pstmt.setString(2, marca);
			pstmt.setString(3, modelo);
			pstmt.setInt(4, anio);
			pstmt.setDouble(5, precioDia);
			pstmt.setInt(6, tipoId);

			pstmt.executeUpdate();
			System.out.println("Vehículo insertado correctamente.");

		} catch (SQLException | ClassNotFoundException e) {
			System.err.println("Error al insertar vehículo: " + e.getMessage());
		}
	}

	public void recuperarVehiculosPorMarca(String marca) {
		String sql = "SELECT placa, marca, modelo, anio FROM Vehiculos WHERE marca = ?";
		
		try (Connection con = this.conectar();
				PreparedStatement pstmt = con.prepareStatement(sql)) {
			
			pstmt.setString(1, marca);

			try (ResultSet rs = pstmt.executeQuery()) {
				System.out.println("--- Vehículos encontrados para la marca: " + marca + " ---");
				while (rs.next()) {
					System.out.printf("Placa: %s, Modelo: %s, Año: %d\n",
							rs.getString("placa"),
							rs.getString("modelo"),
							rs.getInt("anio"));
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			System.err.println("Error al recuperar vehículos: " + e.getMessage());
		}
	}

	public void actualizarPrecioVehiculo(String placa, double nuevoPrecio) {
		String sql = "UPDATE Vehiculos SET precio_dia = ? WHERE placa = ?";

		try (Connection con = this.conectar();
				PreparedStatement pstmt = con.prepareStatement(sql)) {
			
			pstmt.setDouble(1, nuevoPrecio);
			pstmt.setString(2, placa);

			int filasAfectadas = pstmt.executeUpdate();
			
			if (filasAfectadas > 0) {
				System.out.println("Precio actualizado para la placa " + placa);
			} else {
				System.out.println("No se encontró ningún vehículo con la placa " + placa);
			}

		} catch (SQLException | ClassNotFoundException e) {
			System.err.println("Error al actualizar precio: " + e.getMessage());
		}
	}

	public void borrarVehiculo(String placa) {
		String sql = "DELETE FROM Vehiculos WHERE placa = ?";

		try (Connection con = this.conectar();
				PreparedStatement pstmt = con.prepareStatement(sql)) {

			pstmt.setString(1, placa);
			int filasAfectadas = pstmt.executeUpdate();

			if (filasAfectadas > 0) {
				System.out.println("Vehículo con placa " + placa + " eliminado.");
			} else {
				System.out.println("No se encontró el vehículo para eliminar.");
			}

		} catch (SQLException | ClassNotFoundException e) {
			System.err.println("Error al borrar vehículo: " + e.getMessage());
		}
	}
	public void insertarDosVehiculosTransaccion() {
		String sql1 = """
				INSERT INTO Vehiculos(placa, marca, modelo, anio, precio_dia, tipo_id)
				VALUES(?,?,?,?,?,?)
				""";
		String sql2 = """
				INSERT INTO Vehiculos(placa, marca, modelo, anio, precio_dia, tipo_id)
				VALUES(?,?,?,?,?,?)
				""";
		
		Connection con = null; 

		try {
			con = this.conectar();
			con.setAutoCommit(false); 

			try (PreparedStatement pstmt1 = con.prepareStatement(sql1)) {
				pstmt1.setString(1, "TRA-001");
				pstmt1.setString(2, "Nissan");
				pstmt1.setString(3, "Versa");
				pstmt1.setInt(4, 2024);
				pstmt1.setDouble(5, 130.0);
				pstmt1.setInt(6, 1);
				pstmt1.executeUpdate();
				System.out.println("Vehículo 1 (TRA-001) listo para commit.");
			}

			try (PreparedStatement pstmt2 = con.prepareStatement(sql2)) {
				pstmt2.setString(1, "TRA-001");
				pstmt2.setString(2, "Kia");
				pstmt2.setString(3, "Rio");
				pstmt2.setInt(4, 2023);
				pstmt2.setDouble(5, 110.0);
				pstmt2.setInt(6, 1);
				pstmt2.executeUpdate();
			}

			con.commit();
			System.out.println("Transacción exitosa: Ambos vehículos insertados.");

		} catch (SQLException | ClassNotFoundException e) {
			System.err.println("ERROR en la transacción: " + e.getMessage());
			try {
				if (con != null) {
					System.out.println("Revirtiendo cambios (Rollback)...");
					con.rollback();
				}
			} catch (SQLException e2) {
				System.err.println("Error al intentar hacer rollback: " + e2.getMessage());
			}
		} finally {
			try {
				if (con != null) {
					con.setAutoCommit(true);
					con.close();
				}
			} catch (SQLException e) {
				System.err.println("Error al cerrar recursos de la transacción: " + e.getMessage());
			}
		}
	}

	public static void main(String[] args) {
		GestorVehiculos gestor = new GestorVehiculos();

		System.out.println("--- 1. Prueba INSERTAR ---");
		gestor.insertarVehiculo("V6Y-123", "Toyota", "Corolla", 2022, 120.0, 1);
		gestor.insertarVehiculo("A4B-567", "Toyota", "Hilux", 2023, 250.0, 1);

		System.out.println("\n--- 2. Prueba RECUPERAR ---");
		gestor.recuperarVehiculosPorMarca("Toyota");

		System.out.println("\n--- 3. Prueba ACTUALIZAR ---");
		gestor.actualizarPrecioVehiculo("V6Y-123", 125.50);
		gestor.recuperarVehiculosPorMarca("Toyota");

		System.out.println("\n--- 4. Prueba BORRAR ---");
		gestor.borrarVehiculo("A4B-567");
		gestor.recuperarVehiculosPorMarca("Toyota");

		System.out.println("\n--- 5. Prueba TRANSACCIÓN (con Rollback) ---");
		gestor.insertarVehiculo("TRA-001", "Subaru", "Impreza", 2020, 140.0, 1);
		gestor.insertarDosVehiculosTransaccion();
	}
}