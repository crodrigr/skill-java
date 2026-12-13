package com.medisalud.service;

import com.medisalud.entity.Cita;
import com.medisalud.entity.Factura;
import com.medisalud.repository.RepositorioFacturas;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ServicioFacturacion {

    private final RepositorioFacturas repositorioFacturas;

    public ServicioFacturacion(RepositorioFacturas repositorioFacturas) {
        this.repositorioFacturas = repositorioFacturas;
    }

    public Factura emitirFactura(Cita cita, EstrategiaCosto estrategiaCosto) {
        double montoBase = estrategiaCosto.calcularCosto(cita);
        return new Factura(cita, montoBase);
    }

    /** Se llama con la factura ya decorada: se guarda el monto final. */
    public void registrarFactura(Factura factura) {
        repositorioFacturas.guardar(factura);
    }

    public List<Factura> listarFacturas() {
        return repositorioFacturas.listarTodas();
    }

    public Map<String, Double> totalFacturadoPorMedico() {
        return repositorioFacturas.listarTodas().stream()
                .collect(Collectors.groupingBy(
                        factura -> factura.getCita().getMedico().getCodigo(),
                        Collectors.summingDouble(Factura::calcularMonto)));
    }
}
