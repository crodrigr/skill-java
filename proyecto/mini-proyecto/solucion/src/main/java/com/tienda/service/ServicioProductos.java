package com.tienda.service;

import com.tienda.entity.Producto;
import com.tienda.exception.ProductoNoEncontradoException;
import com.tienda.exception.StockInsuficienteException;
import com.tienda.repository.RepositorioProductos;
import java.util.List;

public class ServicioProductos {

    private final RepositorioProductos repositorio;

    public ServicioProductos(RepositorioProductos repositorio) {
        this.repositorio = repositorio;
    }

    // ---- CRUD ----

    public void registrar(Producto producto) {
        repositorio.guardar(producto);
    }

    public List<Producto> listar() {
        return repositorio.listarTodos();
    }

    public Producto buscar(String codigo) throws ProductoNoEncontradoException {
        Producto producto = repositorio.buscarPorCodigo(codigo);
        if (producto == null) {
            throw new ProductoNoEncontradoException(codigo);
        }
        return producto;
    }

    public void cambiarPrecio(String codigo, double precio) throws ProductoNoEncontradoException {
        Producto producto = buscar(codigo);
        producto.setPrecio(precio);
        repositorio.actualizar(producto);
    }

    public void eliminar(String codigo) throws ProductoNoEncontradoException {
        buscar(codigo);
        repositorio.eliminar(codigo);
    }

    // ---- El servicio que no es CRUD: tiene una regla de negocio ----

    public double vender(String codigo, int cantidad)
            throws ProductoNoEncontradoException, StockInsuficienteException {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }
        Producto producto = buscar(codigo);
        if (cantidad > producto.getStock()) {
            throw new StockInsuficienteException(producto.getNombre(), producto.getStock());
        }
        producto.setStock(producto.getStock() - cantidad);
        repositorio.actualizar(producto);
        return producto.getPrecio() * cantidad;
    }
}
