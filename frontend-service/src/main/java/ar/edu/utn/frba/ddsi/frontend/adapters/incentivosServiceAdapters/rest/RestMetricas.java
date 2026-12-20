package ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.MetricasAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.metricas.MetricasAcumuladasDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.metricas.MetricasMensualesDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Component
@Profile({"dev", "prod"})
public class RestMetricas implements MetricasAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestMetricas(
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
  public MetricasMensualesDTO obtenerMetricasActuales() {
    try {
      String url = getBaseUrl() + "/donantes/mis-metricas/actuales";
      return webApiCallerService.get(url, MetricasMensualesDTO.class);
    } catch (WebClientResponseException e) {
      if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
        return null;
      }
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    } catch (Exception e) {
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }

  @Override
  public MetricasAcumuladasDTO obtenerMetricasAcumuladas() {
    try {
      String url = getBaseUrl() + "/donantes/mis-metricas/acumuladas";
      return webApiCallerService.get(url, MetricasAcumuladasDTO.class);
    } catch (WebClientResponseException e) {
      if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
        return null;
      }
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    } catch (Exception e) {
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }

  @Override
  public List<MetricasMensualesDTO> obtenerHistorialMetricas() {
    try {
      String url = getBaseUrl() + "/donantes/mis-metricas/historial";
      List<MetricasMensualesDTO> historial = webApiCallerService.getList(url, MetricasMensualesDTO.class);
      return historial != null ? historial : List.of();
    } catch (Exception e) {
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }
}
