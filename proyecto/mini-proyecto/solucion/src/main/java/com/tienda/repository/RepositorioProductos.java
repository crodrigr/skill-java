package com.tienda.repository;

import com.tienda.entity.Producto;
import java.util.List;

/** El contrato: que se puede hacer con los productos, sin decir como se guardan. */
public interface RepositorioProductos {

    void guardar(Producto producto);

    Producto buscarPorCodigo(String codigo);

    List<Producto> listarTodos();

    void actualizar(Producto producto);

    void eliminar(String codigo);
}
