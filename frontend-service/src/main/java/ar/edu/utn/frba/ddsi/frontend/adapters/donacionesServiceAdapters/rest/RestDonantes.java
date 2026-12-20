package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.DonantesAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteHumanoCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteJuridicoCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteProfileDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import java.util.Optional;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Component
@Profile({"dev", "prod"})
public class RestDonantes implements DonantesAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestDonantes(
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

  private boolean esErrorDeDisponibilidad(Throwable e) {
    Throwable causa = e;
    while (causa != null) {
      if (causa instanceof WebClientResponseException webEx) {
        return webEx.getStatusCode().is5xxServerError();
      }
      causa = causa.getCause();
    }
    return true;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public void verificarDisponibilidad() {
    try {
      WebClient.builder().build()
          .get()
          .uri(getBaseUrl() + "/catalogos/tipos-documento")
          .retrieve()
          .toBodilessEntity()
          .block();
    } catch (Exception e) {
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }

  @Override
  public Optional<DonanteDTO> obtenerDonantePorEmail(String email) {
    try {
      String url = getBaseUrl() + "/donantes/email/" + email;
      return Optional.ofNullable(webApiCallerService.get(url, DonanteDTO.class));
    } catch (Exception e) {
      Throwable causa = e;
      while (causa != null) {
        if (causa instanceof WebClientResponseException webEx) {
          if (webEx.getStatusCode().value() == 404) {
            return Optional.empty();
          }
          if (webEx.getStatusCode().is5xxServerError()) {
            throw new ServiceNotAvailableException(
                "En este momento está función no se encuentra disponible inténtelo más tarde", e
            );
          }
        }
        causa = causa.getCause();
      }
      throw new ServiceNotAvailableException(
          "En este momento está función no se encuentra disponible inténtelo más tarde", e
      );
    }
  }

  @Override
  public DonanteProfileDTO obtenerPerfilDonante(String usuarioId) {
    String url = getBaseUrl() + "/donantes" + "/perfil";
    return webApiCallerService.get(url, DonanteProfileDTO.class);
  }

  @Override
  public DonanteDTO crearDonanteHumano(String usuarioId, DonanteHumanoCreateDTO dto) {
    try {
      String url = getBaseUrl() + "/donantes/humanos";
      return webApiCallerService.post(url, dto, DonanteDTO.class);
    } catch (Exception e) {
      if (esErrorDeDisponibilidad(e)) {
        throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
      }
      throw new IllegalStateException(e.getMessage(), e);
    }
  }

  @Override
  public DonanteDTO crearDonanteJuridico(String usuarioId, DonanteJuridicoCreateDTO dto) {
    try {
      String url = getBaseUrl() + "/donantes/juridicos";
      return webApiCallerService.post(url, dto, DonanteDTO.class);
    } catch (Exception e) {
      if (esErrorDeDisponibilidad(e)) {
        throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
      }
      throw new IllegalStateException(e.getMessage(), e);
    }
  }
}