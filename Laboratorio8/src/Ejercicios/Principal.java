/*************************************************************************************************
ARCHIVO : Principal.java
FECHA : 31/10/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package Ejercicios;
import java.sql.Connection;
import java.sql.Statement;

import dao.ConexionSQLite;


public class Principal {
    public static void main(String[] args) {
        try (Connection con = ConexionSQLite.conectar()) {
            Statement st = con.createStatement();
            st.execute("PRAGMA foreign_keys = ON;");

            st.execute("""
                CREATE TABLE IF NOT EXISTS clientes(
                    id_cliente INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    dni TEXT UNIQUE,
                    telefono TEXT
                );
            """);

            st.execute("""
                CREATE TABLE IF NOT EXISTS categorias(
                    id_categoria INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    precio_diario REAL NOT NULL
                );
            """);

            st.execute("""
                CREATE TABLE IF NOT EXISTS vehiculos(
                    id_vehiculo INTEGER PRIMARY KEY AUTOINCREMENT,
                    placa TEXT UNIQUE NOT NULL,
                    modelo TEXT,
                    id_categoria INTEGER,
                    disponible INTEGER DEFAULT 1,
                    FOREIGN KEY(id_categoria) REFERENCES categorias(id_categoria)
                );
            """);

            st.execute("""
                CREATE TABLE IF NOT EXISTS empleados(
                    id_empleado INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    cargo TEXT
                );
            """);

            st.execute("""
                CREATE TABLE IF NOT EXISTS alquileres(
                    id_alquiler INTEGER PRIMARY KEY AUTOINCREMENT,
                    fecha_inicio TEXT,
                    fecha_fin TEXT,
                    id_cliente INTEGER,
                    id_empleado INTEGER,
                    FOREIGN KEY(id_cliente) REFERENCES clientes(id_cliente),
                    FOREIGN KEY(id_empleado) REFERENCES empleados(id_empleado)
                );
            """);

            st.execute("""
                CREATE TABLE IF NOT EXISTS detalle_alquiler(
                    id_detalle INTEGER PRIMARY KEY AUTOINCREMENT,
                    id_alquiler INTEGER,
                    id_vehiculo INTEGER,
                    dias INTEGER,
                    total REAL,
                    FOREIGN KEY(id_alquiler) REFERENCES alquileres(id_alquiler),
                    FOREIGN KEY(id_vehiculo) REFERENCES vehiculos(id_vehiculo)
                );
            """);

            System.out.println("Tablas creadas correctamente.");
        } catch (Exception e) {
            System.out.println("Error creando tablas: " + e.getMessage());
        }
    }
}
