package ar.edu.utn.frba.ddsi.frontend.adapters.notificacionesServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.catalogos.CatalogoDTO;
import java.util.List;

public interface CatalogosNotificacionesAdapter {

  List<CatalogoDTO> obtenerMediosContacto();
}
