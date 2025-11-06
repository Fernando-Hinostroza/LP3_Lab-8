/*************************************************************************************************
ARCHIVO : Vehiculo.java
FECHA : 31/10/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package modelos;

public class Vehiculo {
    private int id_vehiculo;
    private String placa;
    private String modelo;
    private int id_categoria;
    private boolean disponible;

    public Vehiculo() {}

    public Vehiculo(int id_vehiculo, String placa, String modelo, int id_categoria, boolean disponible) {
        this.id_vehiculo = id_vehiculo;
        this.placa = placa;
        this.modelo = modelo;
        this.id_categoria = id_categoria;
        this.disponible = disponible;
    }

    // Getters y Setters...
    public int getId_vehiculo() { return id_vehiculo; }
    public void setId_vehiculo(int id_vehiculo) { this.id_vehiculo = id_vehiculo; }
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public int getId_categoria() { return id_categoria; }
    public void setId_categoria(int id_categoria) { this.id_categoria = id_categoria; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        String estado = disponible ? "Disponible" : "Alquilado";
        return id_vehiculo + " - " + placa + " (" + modelo + ") - " + estado;
    }
}