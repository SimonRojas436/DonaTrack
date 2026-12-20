package ar.edu.utn.frba.ddsi.notificaciones.services;

import ar.edu.utn.frba.ddsi.notificaciones.dtos.catalogos.CatalogoResponse;
import java.util.List;

public interface CatalogosService {

  List<CatalogoResponse> obtenerTiposContacto();
}
