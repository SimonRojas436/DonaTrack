package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.CategoriasAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.categorias.CategoriaCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.categorias.CategoriaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.categorias.CategoriaUpdateDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile({"dev", "prod"})
public class RestCategorias implements CategoriasAdapter {

  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestCategorias(
      WebApiCallerService webApiCallerService,
      ServicesConfig servicesConfig
  ) {
    this.webApiCallerService = webApiCallerService;
    this.servicesConfig = servicesConfig;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  private String getBaseUrl() {
    return servicesConfig.getServicioDonacionesUrl();
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public CategoriaDTO crearCategoria(CategoriaCreateDTO dto) {
    try {
      String url = getBaseUrl() + "/categorias";
      return webApiCallerService.post(url, dto, CategoriaDTO.class);
    } catch (Exception e) {
      throw new RuntimeException("Error al crear categoría", e);
    }
  }

  @Override
  public CategoriaDTO actualizarCategoria(String id, CategoriaUpdateDTO dto) {
    try {
      String url = getBaseUrl() + "/categorias/" + id;
      return webApiCallerService.put(url, dto, CategoriaDTO.class);
    } catch (Exception e) {
      throw new RuntimeException("Error al actualizar categoría", e);
    }
  }

  @Override
  public void eliminarCategoria(String id) {
    try {
      String url = getBaseUrl() + "/categorias/" + id;
      webApiCallerService.delete(url);
    } catch (Exception e) {
      throw new RuntimeException("Error al eliminar categoría", e);
    }
  }

  @Override
  public List<CategoriaDTO> obtenerCategorias() {
    try {
      String url = getBaseUrl() + "/categorias";
      return webApiCallerService.getList(url, CategoriaDTO.class);
    } catch (Exception e) {
      throw new ServiceNotAvailableException(
          "En este momento está función no se encuentra disponible inténtelo más tarde", e
      );
    }
  }
}