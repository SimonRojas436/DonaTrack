package ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.CategoriasDonanteAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.categoriasDonante.CategoriaDonanteDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Component
@Profile({"dev", "prod"})
public class RestCategoriasDonante implements CategoriasDonanteAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestCategoriasDonante(
      WebApiCallerService webApiCallerService,
      ServicesConfig servicesConfig
  ) {
    this.webApiCallerService = webApiCallerService;
    this.servicesConfig = servicesConfig;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  private String getBaseUrl() {
    return servicesConfig.getServicioIncentivosUrl();
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public CategoriaDonanteDTO obtenerCategoriaDonante() {
    try {
      String url = getBaseUrl() + "/donantes/mi-categoria";
      return webApiCallerService.get(url, CategoriaDonanteDTO.class);
    } catch (WebClientResponseException e) {
      if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
        return null;
      }
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    } catch (Exception e) {
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }
}