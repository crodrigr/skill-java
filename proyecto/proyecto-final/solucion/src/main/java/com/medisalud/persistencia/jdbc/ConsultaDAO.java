package com.medisalud.persistencia.jdbc;

import com.medisalud.repository.RepositorioConsultas;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDAO implements RepositorioConsultas {

    @Override
    public void guardar(String codigoCita, String diagnostico) {
        String sql = "INSERT INTO consultas (cita_codigo, diagnostico) VALUES (?, ?) "
                + "ON DUPLICATE KEY UPDATE diagnostico = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, codigoCita);
            sentencia.setString(2, diagnostico);
            sentencia.setString(3, diagnostico);
            sentencia.executeUpdate();
        } catch (SQLException excepcion) {
            throw new RuntimeException("No se pudo guardar el diagnostico de la cita " + codigoCita, excepcion);
        }
    }

    @Override
    public List<String> listarPorPaciente(String codigoPaciente) {
        String sql = "SELECT consultas.diagnostico FROM consultas "
                + "JOIN citas ON citas.codigo = consultas.cita_codigo "
                + "WHERE citas.paciente_codigo = ? ORDER BY citas.fecha, citas.codigo";
        List<String> diagnosticos = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, codigoPaciente);
            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    diagnosticos.add(resultado.getString("diagnostico"));
                }
            }
        } catch (SQLException excepcion) {
            throw new RuntimeException("No se pudo listar las consultas de " + codigoPaciente, excepcion);
        }
        return diagnosticos;
    }
}
