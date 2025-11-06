package dao; 

import modelos.Vehiculo;
import conexion.ConexionSQLite;
import java.sql.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class GestorVehiculosJava {

	private List<Vehiculo> vehiculosEnMemoria;

	public GestorVehiculosJava() {
		this.vehiculosEnMemoria = new ArrayList<>();
		cargarDatosDesdeDB();
	}

	private void cargarDatosDesdeDB() {
		String sql = "SELECT * FROM vehiculos";
		try (Connection con = ConexionSQLite.conectar();
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(sql)) {

			this.vehiculosEnMemoria.clear();
			while (rs.next()) {
				vehiculosEnMemoria.add(new Vehiculo(
						rs.getInt("id_vehiculo"),
						rs.getString("placa"),
						rs.getString("modelo"),
						rs.getInt("id_categoria"),
						rs.getInt("disponible") == 1
				));
			}
			System.out.println("Gestor: " + vehiculosEnMemoria.size() + " vehículos cargados en memoria.");
		} catch (Exception e) {
			System.out.println("Error al cargar vehículos en gestor: " + e.getMessage());
		}
	}

	public List<Vehiculo> consultarArreglo(
			String campoCondicion,
			String valorCondicion,
			String campoOrden,
			boolean ascendente,
			int limite) {
		
		var stream = vehiculosEnMemoria.stream();

		if (campoCondicion != null && !campoCondicion.isEmpty()) {
			stream = stream.filter(v -> {
				switch (campoCondicion.toLowerCase()) {
					case "placa":
						return v.getPlaca().equalsIgnoreCase(valorCondicion);
					case "modelo":
						return v.getModelo().contains(valorCondicion);
					case "disponible":
						return v.isDisponible() == Boolean.parseBoolean(valorCondicion);
					default:
						return true;
				}
			});
		}

		if (campoOrden != null && !campoOrden.isEmpty()) {
			Comparator<Vehiculo> comparador = null;
			switch (campoOrden.toLowerCase()) {
				case "placa":
					comparador = Comparator.comparing(Vehiculo::getPlaca);
					break;
				case "modelo":
					comparador = Comparator.comparing(Vehiculo::getModelo);
					break;
			}

			if (comparador != null) {
				if (!ascendente) {
					comparador = comparador.reversed();
				}
				stream = stream.sorted(comparador);
			}
		}

		if (limite > 0) {
			stream = stream.limit(limite);
		}

		return stream.collect(Collectors.toList());
	}

	public static void main(String[] args) {
		System.out.println("Cargando gestor y datos desde la BD...");
		GestorVehiculosJava gestor = new GestorVehiculosJava();

		System.out.println("\n--- Prueba de Consulta (b, c, d) ---");
		System.out.println("Buscando: disponible=true, orden=placa (asc), limite=5");
		
		List<Vehiculo> resultados = gestor.consultarArreglo(
			"disponible",
			"true",
			"placa",
			true,
			5
		);

		if (resultados.isEmpty()) {
			System.out.println("No se encontraron resultados.");
		} else {
			for (Vehiculo v : resultados) {
				System.out.println("Placa: " + v.getPlaca() + " | Modelo: " + v.getModelo());
			}
		}
	}
}