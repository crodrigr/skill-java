package com.tienda.controlador;

import com.tienda.entity.Producto;
import com.tienda.exception.ProductoNoEncontradoException;
import com.tienda.exception.StockInsuficienteException;
import com.tienda.service.ServicioProductos;
import java.util.List;

public class ControladorTienda {

    private final ServicioProductos servicio;

    public ControladorTienda(ServicioProductos servicio) {
        this.servicio = servicio;
    }

    public void registrar(String codigo, String nombre, double precio, int stock) {
        servicio.registrar(new Producto(codigo, nombre, precio, stock));
    }

    public List<Producto> listar() {
        return servicio.listar();
    }

    public Producto buscar(String codigo) throws ProductoNoEncontradoException {
        return servicio.buscar(codigo);
    }

    public void cambiarPrecio(String codigo, double precio) throws ProductoNoEncontradoException {
        servicio.cambiarPrecio(codigo, precio);
    }

    public void eliminar(String codigo) throws ProductoNoEncontradoException {
        servicio.eliminar(codigo);
    }

    public double vender(String codigo, int cantidad)
            throws ProductoNoEncontradoException, StockInsuficienteException {
        return servicio.vender(codigo, cantidad);
    }
}
