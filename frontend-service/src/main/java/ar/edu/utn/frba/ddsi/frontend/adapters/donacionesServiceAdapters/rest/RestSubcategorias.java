package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.SubcategoriasAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.subcategorias.SubcategoriaCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.subcategorias.SubcategoriaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.subcategorias.SubcategoriaUpdateDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile({"dev", "prod"})
public class RestSubcategorias implements SubcategoriasAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestSubcategorias(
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
  public SubcategoriaDTO crearSubcategoria(SubcategoriaCreateDTO dto) {
    try {
      String url = getBaseUrl() + "/subcategorias";
      return webApiCallerService.post(url, dto, SubcategoriaDTO.class);
    } catch (Exception e) {
      throw new RuntimeException("Error al crear subcategoría", e);
    }
  }

  @Override
  public SubcategoriaDTO actualizarSubcategoria(String id, SubcategoriaUpdateDTO dto) {
    try {
      String url = getBaseUrl() + "/subcategorias/" + id;
      return webApiCallerService.put(url, dto, SubcategoriaDTO.class);
    } catch (Exception e) {
      throw new RuntimeException("Error al actualizar subcategoría", e);
    }
  }

  @Override
  public void eliminarSubcategoria(String id) {
    try {
      String url = getBaseUrl() + "/subcategorias/" + id;
      webApiCallerService.delete(url);
    } catch (Exception e) {
      throw new RuntimeException("Error al eliminar subcategoría", e);
    }
  }

  @Override
  public List<SubcategoriaDTO> obtenerSubcategorias() {
    try {
      String url = getBaseUrl() + "/subcategorias";
      List<SubcategoriaDTO> subcategorias = webApiCallerService.getList(url, SubcategoriaDTO.class);
      return subcategorias != null ? subcategorias : List.of();
    } catch (Exception e) {
      throw new ServiceNotAvailableException(
          "En este momento está función no se encuentra disponible inténtelo más tarde", e
      );
    }
  }
}