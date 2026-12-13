package com.tienda.vista;

import com.tienda.controlador.ControladorTienda;
import com.tienda.entity.Producto;
import com.tienda.exception.ProductoNoEncontradoException;
import com.tienda.exception.StockInsuficienteException;
import java.util.Scanner;

public class VistaConsola {

    private final ControladorTienda controlador;
    private final Scanner lector = new Scanner(System.in);

    public VistaConsola(ControladorTienda controlador) {
        this.controlador = controlador;
    }

    public void mostrarMenu() {
        String opcion = "";
        while (!opcion.equals("7")) {
            System.out.println();
            System.out.println("=== Tienda ===");
            System.out.println("1. Registrar  2. Listar  3. Buscar  4. Cambiar precio");
            System.out.println("5. Eliminar   6. Vender  7. Salir");
            opcion = pedir("Opcion");
            try {
                ejecutar(opcion);
            } catch (NumberFormatException excepcion) {
                System.out.println("Escribe un numero valido");
            } catch (IllegalArgumentException | ProductoNoEncontradoException
                    | StockInsuficienteException excepcion) {
                System.out.println(excepcion.getMessage());
            }
        }
        System.out.println("Hasta pronto.");
    }

    private void ejecutar(String opcion) throws ProductoNoEncontradoException, StockInsuficienteException {
        switch (opcion) {
            case "1":
                controlador.registrar(pedir("Codigo"), pedir("Nombre"),
                        Double.parseDouble(pedir("Precio")), Integer.parseInt(pedir("Stock")));
                System.out.println("Producto registrado");
                break;
            case "2":
                if (controlador.listar().isEmpty()) {
                    System.out.println("No hay productos");
                }
                for (Producto producto : controlador.listar()) {
                    System.out.println(producto);
                }
                break;
            case "3":
                System.out.println(controlador.buscar(pedir("Codigo")));
                break;
            case "4":
                controlador.cambiarPrecio(pedir("Codigo"), Double.parseDouble(pedir("Nuevo precio")));
                System.out.println("Precio actualizado");
                break;
            case "5":
                controlador.eliminar(pedir("Codigo"));
                System.out.println("Producto eliminado");
                break;
            case "6":
                double total = controlador.vender(pedir("Codigo"), Integer.parseInt(pedir("Cantidad")));
                System.out.println("Venta realizada. Total: $" + total);
                break;
            case "7":
                break;
            default:
                System.out.println("Opcion no valida");
        }
    }

    private String pedir(String dato) {
        System.out.print(dato + ": ");
        return lector.nextLine();
    }
}
