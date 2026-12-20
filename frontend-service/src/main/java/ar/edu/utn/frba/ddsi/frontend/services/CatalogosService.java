package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.CatalogosDonacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.adapters.notificacionesServiceAdapters.CatalogosNotificacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.catalogos.CatalogoDTO;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CatalogosService {
  private final CatalogosDonacionesAdapter catalogosDonacionesAdapter;
  private final CatalogosNotificacionesAdapter catalogosNotificacionesAdapter;

  public CatalogosService(
      CatalogosDonacionesAdapter catalogosDonacionesAdapter,
      CatalogosNotificacionesAdapter catalogosNotificacionesAdapter
  ) {
    this.catalogosDonacionesAdapter = catalogosDonacionesAdapter;
    this.catalogosNotificacionesAdapter = catalogosNotificacionesAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public List<CatalogoDTO> obtenerEstadosDonacion() {
    return catalogosDonacionesAdapter.obtenerEstadosDonacion();
  }

  public List<CatalogoDTO> obtenerEstadosBien() {
    return catalogosDonacionesAdapter.obtenerEstadosBien();
  }

  public List<CatalogoDTO> obtenerUnidadesMedida() {
    return catalogosDonacionesAdapter.obtenerUnidadesMedida();
  }

  public List<CatalogoDTO> obtenerTiposDocumento() {
    return catalogosDonacionesAdapter.obtenerTiposDocumento();
  }

  public List<CatalogoDTO> obtenerGeneros() {
    return catalogosDonacionesAdapter.obtenerGeneros();
  }

  public List<CatalogoDTO> obtenerTiposJuridicos() {
    return catalogosDonacionesAdapter.obtenerTiposJuridicos();
  }

  public List<CatalogoDTO> obtenerMediosContacto() {
    return catalogosNotificacionesAdapter.obtenerMediosContacto();
  }
}
