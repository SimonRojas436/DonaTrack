package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.NecesidadesAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.necesidades.NecesidadCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.necesidades.NecesidadDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.necesidades.NecesidadPageDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile({"dev", "prod"})
public class RestNecesidades implements NecesidadesAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestNecesidades(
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
  public NecesidadDTO crearNecesidad(NecesidadCreateDTO dto) {
    try {
      String url = getBaseUrl() + "/necesidades";
      return webApiCallerService.post(url, dto, NecesidadDTO.class);
    } catch (Exception e) {
      String mensaje = e.getMessage();
      if (mensaje != null && !mensaje.isBlank()) {
        throw new IllegalStateException(mensaje);
      }
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }

  @Override
  public NecesidadPageDTO obtenerNecesidadesPorBeneficiario(int page, int size) {
    try {
      String url = getBaseUrl() + "/beneficiarios" + "/mis-necesidades" + "?" + "page=" + page + "&size=" + size;
      return webApiCallerService.get(url, NecesidadPageDTO.class);
    } catch (Exception e) {
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }
}