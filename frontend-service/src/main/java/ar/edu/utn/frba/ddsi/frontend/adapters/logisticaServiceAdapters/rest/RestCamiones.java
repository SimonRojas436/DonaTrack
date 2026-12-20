package ar.edu.utn.frba.ddsi.frontend.adapters.logisticaServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.logisticaServiceAdapters.CamionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.CamionCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.CamionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.CamionPageDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.EstadoFlotaDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Component
@Profile({"dev", "prod"})
public class RestCamiones implements CamionesAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;
  private final ObjectMapper objectMapper = new ObjectMapper();

  public RestCamiones(
      WebApiCallerService webApiCallerService,
      ServicesConfig servicesConfig
  ) {
    this.webApiCallerService = webApiCallerService;
    this.servicesConfig = servicesConfig;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  private String getBaseUrl() {
    return servicesConfig.getServicioLogisticaUrl();
  }

  private WebClientResponseException buscarWebClientException(Throwable e) {
    Throwable causa = e;
    while (causa != null) {
      if (causa instanceof WebClientResponseException webEx) {
        return webEx;
      }
      causa = causa.getCause();
    }
    return null;
  }

  private String extraerMensajeBackend(WebClientResponseException webEx, String fallback) {
    try {
      JsonNode root = objectMapper.readTree(webEx.getResponseBodyAsString());
      if (root.has("message") && !root.get("message").asText().isBlank()) {
        return root.get("message").asText();
      }
    } catch (Exception ignored) {
    }
    return fallback;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public CamionDTO crearCamion(CamionCreateDTO dto) {
    String patenteNormalizada = dto.patente() != null ? dto.patente().trim().toUpperCase() : null;
    CamionCreateDTO dtoNormalizado = new CamionCreateDTO(
        patenteNormalizada,
        dto.capacidadCargaKg(),
        dto.capacidadVolumenM3(),
        dto.alturaM()
    );

    try {
      String url = getBaseUrl() + "/camiones";
      return webApiCallerService.post(url, dtoNormalizado, CamionDTO.class);
    } catch (Exception e) {
      WebClientResponseException webEx = buscarWebClientException(e);
      if (webEx != null) {
        if (webEx.getStatusCode() == HttpStatus.CONFLICT) {
          throw new IllegalArgumentException(
              "La patente " + patenteNormalizada + " ya se encuentra registrada en otro camión."
          );
        }
        if (webEx.getStatusCode().is4xxClientError()) {
          String detalle = extraerMensajeBackend(webEx, "Los datos ingresados no son válidos.");
          throw new IllegalArgumentException(detalle);
        }
      }
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }

  @Override
  public CamionPageDTO obtenerCamiones(int page, int size) {
    try {
      String url = getBaseUrl() + "/camiones" + "?" + "page=" + page + "&size=" + size + "&sort=patente";
      return webApiCallerService.get(url, CamionPageDTO.class);
    } catch (Exception e) {
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }

  @Override
  public EstadoFlotaDTO obtenerEstadoFlota() {
    try {
      String url = getBaseUrl() + "/camiones" + "/estado-flota";
      return webApiCallerService.get(url, EstadoFlotaDTO.class);
    } catch (Exception e) {
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }

  @Override
  public void eliminarCamionPorId(String id) {
    try {
      webApiCallerService.delete(getBaseUrl() + "/camiones/" + id);
    } catch (Exception e) {
      WebClientResponseException webEx = buscarWebClientException(e);
      if (webEx != null && webEx.getStatusCode().is4xxClientError()) {
        throw new IllegalStateException("No se pudo eliminar el camión (" + webEx.getStatusCode().value() + ").");
      }
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }
}