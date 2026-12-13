package com.medisalud.repository;

import java.util.List;

public interface RepositorioConsultas {

    void guardar(String codigoCita, String diagnostico);

    List<String> listarPorPaciente(String codigoPaciente);
}
