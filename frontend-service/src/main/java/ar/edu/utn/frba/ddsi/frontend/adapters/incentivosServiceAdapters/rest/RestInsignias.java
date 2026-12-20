package ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.InsigniasAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.insignias.InsigniaDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile({"dev", "prod"})
public class RestInsignias implements InsigniasAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestInsignias(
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
  public List<InsigniaDTO> obtenerInsignias() {
    try {
      String url = getBaseUrl() + "/insignias";
      List<InsigniaDTO> insigniasDTO = webApiCallerService.getList(url, InsigniaDTO.class);
      return insigniasDTO != null ? insigniasDTO : List.of();
    } catch (Exception e) {
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }

  @Override
  public List<InsigniaDTO> obtenerInsigniasPorDonante() {
    try {
      String url = getBaseUrl() + "/donantes/mis-insignias";
      List<InsigniaDTO> insigniasDTO = webApiCallerService.getList(url, InsigniaDTO.class);
      return insigniasDTO != null ? insigniasDTO : List.of();
    } catch (Exception e) {
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }
}