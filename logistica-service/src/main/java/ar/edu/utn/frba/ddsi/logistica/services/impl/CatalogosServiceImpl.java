package ar.edu.utn.frba.ddsi.logistica.services.impl;

import ar.edu.utn.frba.ddsi.logistica.dtos.catalogos.CatalogoResponse;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.EstadoEntrega;
import ar.edu.utn.frba.ddsi.logistica.entities.planificaciones.EstadoPlanificacion;
import ar.edu.utn.frba.ddsi.logistica.services.CatalogosService;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class CatalogosServiceImpl implements CatalogosService {

  @Override
  public List<CatalogoResponse> obtenerEstadosEntrega() {
    return Arrays.stream(EstadoEntrega.values())
        .map(g -> new CatalogoResponse(g.getCodigo(), g.getDescripcion()))
        .toList();
  }

  @Override
  public List<CatalogoResponse> obtenerEstadosPlanificacion() {
    return Arrays.stream(EstadoPlanificacion.values())
        .map(g -> new CatalogoResponse(g.getCodigo(), g.getDescripcion()))
        .toList();
  }
}
