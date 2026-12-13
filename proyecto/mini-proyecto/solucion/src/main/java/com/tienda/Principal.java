package com.tienda;

import com.tienda.controlador.ControladorTienda;
import com.tienda.persistencia.jdbc.ProductoDAO;
import com.tienda.repository.RepositorioProductos;
import com.tienda.service.ServicioProductos;
import com.tienda.vista.VistaConsola;

public class Principal {

    public static void main(String[] args) {
        // Aqui se decide donde se guardan los datos.
        RepositorioProductos repositorio = new ProductoDAO();
        ServicioProductos servicio = new ServicioProductos(repositorio);
        ControladorTienda controlador = new ControladorTienda(servicio);
        new VistaConsola(controlador).mostrarMenu();
    }
}
