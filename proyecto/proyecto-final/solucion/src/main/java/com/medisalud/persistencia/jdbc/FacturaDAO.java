package com.medisalud.persistencia.jdbc;

import com.medisalud.entity.Cita;
import com.medisalud.entity.Factura;
import com.medisalud.repository.RepositorioCitas;
import com.medisalud.repository.RepositorioFacturas;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FacturaDAO implements RepositorioFacturas {

    private final RepositorioCitas repositorioCitas;

    public FacturaDAO(RepositorioCitas repositorioCitas) {
        this.repositorioCitas = repositorioCitas;
    }

    @Override
    public void guardar(Factura factura) {
        String codigoCita = factura.getCita().getCodigo();
        String sql = "INSERT INTO facturas (cita_codigo, monto) VALUES (?, ?) ON DUPLICATE KEY UPDATE monto = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, codigoCita);
            sentencia.setDouble(2, factura.calcularMonto());
            sentencia.setDouble(3, factura.calcularMonto());
            sentencia.executeUpdate();
        } catch (SQLException excepcion) {
            throw new RuntimeException("No se pudo guardar la factura de la cita " + codigoCita, excepcion);
        }
    }

    @Override
    public List<Factura> listarTodas() {
        String sql = "SELECT cita_codigo, monto FROM facturas";
        List<Factura> facturas = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                Cita cita = repositorioCitas.buscarPorCodigo(resultado.getString("cita_codigo"));
                // El monto guardado ya incluye descuentos y recargos.
                facturas.add(new Factura(cita, resultado.getDouble("monto")));
            }
        } catch (SQLException excepcion) {
            throw new RuntimeException("No se pudo listar las facturas", excepcion);
        }
        return facturas;
    }
}
