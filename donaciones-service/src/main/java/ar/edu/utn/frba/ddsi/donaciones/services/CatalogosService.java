package ar.edu.utn.frba.ddsi.donaciones.services;

import ar.edu.utn.frba.ddsi.donaciones.dtos.catalogos.CatalogoResponse;
import java.util.List;

public interface CatalogosService {

  List<CatalogoResponse> obtenerEstadosDonacion();

  List<CatalogoResponse> obtenerEstadosBien();

  List<CatalogoResponse> obtenerUnidadesMedida();

  List<CatalogoResponse> obtenerTiposDocumento();

  List<CatalogoResponse> obtenerGeneros();

  List<CatalogoResponse> obtenerTiposJuridicos();
}
