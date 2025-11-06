/*************************************************************************************************
ARCHIVO : CategoriaDAO_Seguro.java
FECHA : 31/10/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package dao;

import conexion.ConexionSQLite;
import java.sql.*;
import java.util.Scanner;

public class CategoriaDAO_Seguro {

	private boolean validarClave(Scanner sc) {
		System.out.print("Ingrese la clave 'admin123' para confirmar: ");
		String clave = sc.nextLine();
		if (!clave.equals("admin123")) {
			System.out.println("Clave incorrecta. Operación cancelada.");
			return false;
		}
		return true;
	}

	public void crearCategoria(Scanner sc) {
		System.out.print("Nombre: ");
		String nombre = sc.nextLine();
		System.out.print("Precio Diario: "); 
		double precio = sc.nextDouble(); 
		sc.nextLine();

		if (!validarClave(sc)) return;

		String sql = "INSERT INTO categorias(nombre, precio_diario) VALUES(?,?)";
		Connection con = null;
		try {
			con = ConexionSQLite.conectar();
			con.setAutoCommit(false);
			
			try (PreparedStatement ps = con.prepareStatement(sql)) {
				ps.setString(1, nombre);
				ps.setDouble(2, precio);
				ps.executeUpdate();
			}
			
			con.commit();
			System.out.println("Categoría creada.");
		} catch (Exception e) {
			System.out.println("Error al crear categoría: " + e.getMessage());
			try { if (con != null) con.rollback(); } catch (SQLException e2) {}
		} finally {
			try { if (con != null) { con.setAutoCommit(true); con.close(); } } catch (SQLException e3) {}
		}
	}

	public void actualizarCategoria(Scanner sc) {
		System.out.print("ID de Categoría a actualizar: "); 
		int id = sc.nextInt(); 
		sc.nextLine();
		System.out.print("Nuevo Precio Diario: "); 
		double precio = sc.nextDouble(); 
		sc.nextLine();

		if (!validarClave(sc)) return;

		String sql = "UPDATE categorias SET precio_diario = ? WHERE id_categoria = ?";
		Connection con = null;
		try {
			con = ConexionSQLite.conectar();
			con.setAutoCommit(false);

			try (PreparedStatement ps = con.prepareStatement(sql)) {
				ps.setDouble(1, precio);
				ps.setInt(2, id);
				ps.executeUpdate();
			}

			con.commit();
			System.out.println("Categoría actualizada.");
		} catch (Exception e) {
			System.out.println("Error al actualizar categoría: " + e.getMessage());
			try { if (con != null) con.rollback(); } catch (SQLException e2) {}
		} finally {
			try { if (con != null) { con.setAutoCommit(true); con.close(); } } catch (SQLException e3) {}
		}
	}

	public void eliminarCategoria(Scanner sc) {
		System.out.print("ID de Categoría a eliminar: "); 
		int id = sc.nextInt(); 
		sc.nextLine();
		
		if (!validarClave(sc)) return;

		String sql = "DELETE FROM categorias WHERE id_categoria = ?";
		Connection con = null;
		try {
			con = ConexionSQLite.conectar();
			con.setAutoCommit(false);
			
			try (PreparedStatement ps = con.prepareStatement(sql)) {
				ps.setInt(1, id);
				ps.executeUpdate();
			}
			
			con.commit();
			System.out.println("Categoría eliminada.");
		} catch (Exception e) {
			System.out.println("Error al eliminar (referencias activas?): " + e.getMessage());
			try { if (con != null) con.rollback(); } catch (SQLException e2) {}
		} finally {
			try { if (con != null) { con.setAutoCommit(true); con.close(); } } catch (SQLException e3) {}
		}
	}
	
	public void leerCategorias() {
		String sql = "SELECT * FROM categorias";
		try (Connection con = ConexionSQLite.conectar();
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(sql)) {
			
			System.out.println("--- Lista de Categorías ---");
			while (rs.next()) {
				System.out.println(
						rs.getInt("id_categoria") + " | " +
						rs.getString("nombre") + " | S/ " +
						rs.getDouble("precio_diario")
				);
			}
		} catch (Exception e) {
			System.out.println("Error al leer categorías: " + e.getMessage());
		}
	}
}