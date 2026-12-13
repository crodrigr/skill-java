package com.tienda.repository;

import com.tienda.entity.Producto;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RepositorioProductosMemoria implements RepositorioProductos {

    private final Map<String, Producto> productos = new LinkedHashMap<>();

    @Override
    public void guardar(Producto producto) {
        if (productos.containsKey(producto.getCodigo())) {
            throw new IllegalArgumentException("Ya existe un producto con el codigo " + producto.getCodigo());
        }
        productos.put(producto.getCodigo(), producto);
    }

    @Override
    public Producto buscarPorCodigo(String codigo) {
        return productos.get(codigo);
    }

    @Override
    public List<Producto> listarTodos() {
        return new ArrayList<>(productos.values());
    }

    @Override
    public void actualizar(Producto producto) {
        productos.put(producto.getCodigo(), producto);
    }

    @Override
    public void eliminar(String codigo) {
        productos.remove(codigo);
    }
}
