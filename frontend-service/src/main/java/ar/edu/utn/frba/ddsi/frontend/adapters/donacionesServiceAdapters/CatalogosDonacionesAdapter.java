package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.catalogos.CatalogoDTO;
import java.util.List;

public interface CatalogosDonacionesAdapter {

  List<CatalogoDTO> obtenerEstadosDonacion();

  List<CatalogoDTO> obtenerEstadosBien();

  List<CatalogoDTO> obtenerUnidadesMedida();

  List<CatalogoDTO> obtenerTiposDocumento();

  List<CatalogoDTO> obtenerGeneros();

  List<CatalogoDTO> obtenerTiposJuridicos();
}
