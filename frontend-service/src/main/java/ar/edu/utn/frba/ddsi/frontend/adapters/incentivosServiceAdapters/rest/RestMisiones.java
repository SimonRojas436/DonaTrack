package ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.MisionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.misiones.SecuenciaMisionesDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Component
@Profile({"dev", "prod"})
public class RestMisiones implements MisionesAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestMisiones(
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
  public SecuenciaMisionesDTO obtenerSecuenciaMisionesPorDonante() {
    try {
      String url = getBaseUrl() + "/donantes/mis-misiones/secuencia";
      return webApiCallerService.get(url, SecuenciaMisionesDTO.class);
    } catch (WebClientResponseException e) {
      if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
        return new SecuenciaMisionesDTO(null, null, null);
      }
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    } catch (Exception e) {
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }
}