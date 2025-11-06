/*************************************************************************************************
ARCHIVO : MenuPrincipal.java
FECHA : 31/10/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package Ejercicios;
import java.util.Scanner;

import dao.AlquilerDAO;
import dao.CategoriaDAO;
import dao.ClienteDAO;
import dao.DetalleAlquilerDAO;
import dao.EmpleadoDAO;
import dao.VehiculoDAO;

public class MenuPrincipal {

    private static ClienteDAO clienteDAO = new ClienteDAO();
    private static CategoriaDAO categoriaDAO = new CategoriaDAO();
    private static VehiculoDAO vehiculoDAO = new VehiculoDAO();
    private static EmpleadoDAO empleadoDAO = new EmpleadoDAO();
    private static AlquilerDAO alquilerDAO = new AlquilerDAO();
    private static DetalleAlquilerDAO detalleDAO = new DetalleAlquilerDAO();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n========== SISTEMA DE ALQUILER DE VEHÍCULOS ==========");
            System.out.println("1. Gestionar Clientes");
            System.out.println("2. Gestionar Vehículos");
            System.out.println("3. Gestionar Categorías");
            System.out.println("4. Gestionar Empleados");
            System.out.println("5. Gestionar Alquileres");
            System.out.println("6. Ver Detalles de Alquiler");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                if (sc.hasNextInt()) {
                    opcion = sc.nextInt();
                } else {
                    sc.next();
                    opcion = -1;
                }
                sc.nextLine();

                switch (opcion) {
                    case 1:
                        menuClientes(sc);
                        break;
                    case 2:
                        menuVehiculos(sc);
                        break;
                    case 3:
                        menuCategorias(sc);
                        break;
                    case 4:
                        menuEmpleados(sc);
                        break;
                    case 5:
                        menuAlquileres(sc);
                        break;
                    case 6:
                        detalleDAO.obtenerTodosLosDetalles();
                        break;
                    case 0:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Error en el menú: " + e.getMessage());
            }
        }
        sc.close();
    }

    private static void menuClientes(Scanner sc) {
        System.out.println("\n--- Gestión de Clientes ---");
        System.out.println("1. (C)rear Cliente");
        System.out.println("2. (R)eer Todos los Clientes");
        System.out.println("3. (U)pdate Teléfono de Cliente");
        System.out.println("4. (D)elete Cliente");
        System.out.print("Opción: ");
        int opcion = sc.nextInt(); sc.nextLine();

        switch (opcion) {
            case 1: clienteDAO.crearCliente(sc); break;
            case 2: clienteDAO.leerClientes(); break;
            case 3: clienteDAO.actualizarCliente(sc); break;
            case 4: clienteDAO.eliminarCliente(sc); break;
        }
    }

    private static void menuCategorias(Scanner sc) {
        System.out.println("\n--- Gestión de Categorías ---");
        System.out.println("1. (C)rear Categoría");
        System.out.println("2. (R)eer Todas las Categorías");
        System.out.println("3. (U)pdate Precio de Categoría");
        System.out.println("4. (D)elete Categoría");
        System.out.print("Opción: ");
        int opcion = sc.nextInt(); sc.nextLine();

        switch (opcion) {
            case 1: categoriaDAO.crearCategoria(sc); break;
            case 2: categoriaDAO.leerCategorias(); break;
            case 3: categoriaDAO.actualizarCategoria(sc); break;
            case 4: categoriaDAO.eliminarCategoria(sc); break;
        }
    }
    
    private static void menuVehiculos(Scanner sc) {
        System.out.println("\n--- Gestión de Vehículos ---");
        System.out.println("1. (C)rear Vehículo");
        System.out.println("2. (R)eer Todos los Vehículos");
        System.out.println("3. (U)pdate Estado de Vehículo");
        System.out.println("4. (D)elete Vehículo");
        System.out.print("Opción: ");
        int opcion = sc.nextInt(); sc.nextLine();
        
        switch (opcion) {
            case 1: vehiculoDAO.crearVehiculo(sc); break;
            case 2: vehiculoDAO.leerVehiculos(); break;
            case 3: vehiculoDAO.actualizarVehiculo(sc); break;
            case 4: vehiculoDAO.eliminarVehiculo(sc); break;
        }
    }
    
    private static void menuEmpleados(Scanner sc) {
        System.out.println("\n--- Gestión de Empleados ---");
        System.out.println("1. (C)rear Empleado");
        System.out.println("2. (R)eer Todos los Empleados");
        System.out.println("3. (U)pdate Cargo de Empleado");
        System.out.println("4. (D)elete Empleado");
        System.out.print("Opción: ");
        int opcion = sc.nextInt(); sc.nextLine();
        
        switch (opcion) {
            case 1: empleadoDAO.crearEmpleado(sc); break;
            case 2: empleadoDAO.leerEmpleados(); break;
            case 3: empleadoDAO.actualizarEmpleado(sc); break;
            case 4: empleadoDAO.eliminarEmpleado(sc); break;
        }
    }
    
    private static void menuAlquileres(Scanner sc) {
        System.out.println("\n--- Gestión de Alquileres ---");
        System.out.println("1. (C)rear Nuevo Alquiler (Flujo original)");
        System.out.println("2. (R)eer Todos los Alquileres");
        System.out.println("3. (D)elete Alquiler");
        System.out.print("Opción: ");
        int opcion = sc.nextInt(); sc.nextLine();
        
        switch (opcion) {
            case 1:
                alquilerDAO.crearNuevoAlquiler(sc);
                break;
            case 2:
                alquilerDAO.obtenerTodosLosAlquileres();
                break;
            case 3:
                System.out.print("ID Alquiler a eliminar (se borrará el detalle también): "); 
                int idDel = sc.nextInt(); sc.nextLine();
                alquilerDAO.eliminarAlquilerCompleto(idDel);
                break;
        }
    }
}
