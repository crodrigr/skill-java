package com.tienda.persistencia.jdbc;

import com.tienda.entity.Producto;
import com.tienda.repository.RepositorioProductos;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO implements RepositorioProductos {

    @Override
    public void guardar(Producto producto) {
        String sql = "INSERT INTO productos (codigo, nombre, precio, stock) VALUES (?, ?, ?, ?)";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, producto.getCodigo());
            sentencia.setString(2, producto.getNombre());
            sentencia.setDouble(3, producto.getPrecio());
            sentencia.setInt(4, producto.getStock());
            sentencia.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException excepcion) {
            throw new IllegalArgumentException("Ya existe un producto con el codigo " + producto.getCodigo());
        } catch (SQLException excepcion) {
            throw new RuntimeException("No se pudo guardar el producto", excepcion);
        }
    }

    @Override
    public Producto buscarPorCodigo(String codigo) {
        String sql = "SELECT codigo, nombre, precio, stock FROM productos WHERE codigo = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, codigo);
            try (ResultSet fila = sentencia.executeQuery()) {
                return fila.next() ? convertir(fila) : null;
            }
        } catch (SQLException excepcion) {
            throw new RuntimeException("No se pudo buscar el producto", excepcion);
        }
    }

    @Override
    public List<Producto> listarTodos() {
        String sql = "SELECT codigo, nombre, precio, stock FROM productos ORDER BY codigo";
        List<Producto> productos = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet fila = sentencia.executeQuery()) {
            while (fila.next()) {
                productos.add(convertir(fila));
            }
        } catch (SQLException excepcion) {
            throw new RuntimeException("No se pudo listar los productos", excepcion);
        }
        return productos;
    }

    @Override
    public void actualizar(Producto producto) {
        String sql = "UPDATE productos SET nombre = ?, precio = ?, stock = ? WHERE codigo = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, producto.getNombre());
            sentencia.setDouble(2, producto.getPrecio());
            sentencia.setInt(3, producto.getStock());
            sentencia.setString(4, producto.getCodigo());
            sentencia.executeUpdate();
        } catch (SQLException excepcion) {
            throw new RuntimeException("No se pudo actualizar el producto", excepcion);
        }
    }

    @Override
    public void eliminar(String codigo) {
        String sql = "DELETE FROM productos WHERE codigo = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, codigo);
            sentencia.executeUpdate();
        } catch (SQLException excepcion) {
            throw new RuntimeException("No se pudo eliminar el producto", excepcion);
        }
    }

    private Producto convertir(ResultSet fila) throws SQLException {
        return new Producto(fila.getString("codigo"), fila.getString("nombre"),
                fila.getDouble("precio"), fila.getInt("stock"));
    }
}
