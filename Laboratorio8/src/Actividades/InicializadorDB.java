/*************************************************************************************************
ARCHIVO		: InicializadorDB.java
FECHA		: 31/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/
package Actividades;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InicializadorDB {

	private static final String URL = "jdbc:sqlite:alquiler_vehiculos.db";

	public static void main(String[] args) {
		crearTablas();
	}

	private static final String SQL_TIPO_VEHICULO = """
			CREATE TABLE IF NOT EXISTS TiposVehiculo (
				tipo_id INTEGER PRIMARY KEY AUTOINCREMENT,
				nombre TEXT NOT NULL UNIQUE,
				descripcion TEXT
			);
			""";

	private static final String SQL_VEHICULOS = """
			CREATE TABLE IF NOT EXISTS Vehiculos (
				vehiculo_id INTEGER PRIMARY KEY AUTOINCREMENT,
				placa TEXT NOT NULL UNIQUE,
				marca TEXT NOT NULL,
				modelo TEXT NOT NULL,
				anio INTEGER,
				precio_dia REAL NOT NULL,
				tipo_id INTEGER,
				FOREIGN KEY (tipo_id) REFERENCES TiposVehiculo(tipo_id)
			);
			""";

	private static final String SQL_CLIENTES = """
			CREATE TABLE IF NOT EXISTS Clientes (
				cliente_id INTEGER PRIMARY KEY AUTOINCREMENT,
				dni TEXT NOT NULL UNIQUE,
				nombre TEXT NOT NULL,
				apellido TEXT NOT NULL,
				telefono TEXT
			);
			""";

	private static final String SQL_ALQUILERES = """
			CREATE TABLE IF NOT EXISTS Alquileres (
				alquiler_id INTEGER PRIMARY KEY AUTOINCREMENT,
				fecha_inicio DATE NOT NULL,
				fecha_fin DATE NOT NULL,
				costo_total REAL,
				cliente_id INTEGER,
				vehiculo_id INTEGER,
				FOREIGN KEY (cliente_id) REFERENCES Clientes(cliente_id),
				FOREIGN KEY (vehiculo_id) REFERENCES Vehiculos(vehiculo_id)
			);
			""";

	public static void crearTablas() {
		try {
			Class.forName("org.sqlite.JDBC");
			
			try (Connection con = DriverManager.getConnection(URL);
					Statement stmt = con.createStatement()) {
				
				stmt.execute(SQL_TIPO_VEHICULO);
				stmt.execute(SQL_VEHICULOS);
				stmt.execute(SQL_CLIENTES);
				stmt.execute(SQL_ALQUILERES);
				
				System.out.println("Base de datos y tablas creadas con éxito.");
			}

		} catch (ClassNotFoundException e) {
			System.err.println("Error: No se encontró el driver de SQLite. Asegúrate de agregar el .JAR.");
			e.printStackTrace();
		} catch (SQLException e) {
			System.err.println("Error al crear las tablas: " + e.getMessage());
		}
	}
}