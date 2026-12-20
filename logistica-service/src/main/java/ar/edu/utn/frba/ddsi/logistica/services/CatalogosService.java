package ar.edu.utn.frba.ddsi.logistica.services;

import ar.edu.utn.frba.ddsi.logistica.dtos.catalogos.CatalogoResponse;
import java.util.List;

public interface CatalogosService {

  List<CatalogoResponse> obtenerEstadosEntrega();

  List<CatalogoResponse> obtenerEstadosPlanificacion();
}
