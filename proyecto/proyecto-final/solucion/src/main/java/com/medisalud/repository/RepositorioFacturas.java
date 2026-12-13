package com.medisalud.repository;

import com.medisalud.entity.Factura;
import java.util.List;

public interface RepositorioFacturas {

    void guardar(Factura factura);

    List<Factura> listarTodas();
}
