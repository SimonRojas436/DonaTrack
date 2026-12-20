package ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.RankingsAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.rankings.RankingDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.rankings.RankingPageDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Component
@Profile({"dev", "prod"})
public class RestRankings implements RankingsAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestRankings(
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

  private boolean esNotFound(Throwable e) {
    Throwable causa = e;
    while (causa != null) {
      if (causa instanceof WebClientResponseException webEx) {
        return webEx.getStatusCode() == HttpStatus.NOT_FOUND;
      }
      causa = causa.getCause();
    }
    return false;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public RankingDTO obtenerRankingActual() {
    try {
      String url = getBaseUrl() + "/rankings/actual";
      return webApiCallerService.get(url, RankingDTO.class);
    } catch (Exception e) {
      if (esNotFound(e)) {
        return new RankingDTO(null, "Actual", List.of());
      }
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }

  @Override
  public RankingDTO obtenerRankingPorPeriodo(String periodo) {
    try {
      String url = getBaseUrl() + "/rankings/periodo?periodo=" + periodo;
      return webApiCallerService.get(url, RankingDTO.class);
    } catch (Exception e) {
      if (esNotFound(e)) {
        return new RankingDTO(null, periodo, List.of());
      }
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }

  @Override
  public RankingPageDTO obtenerRankingsHistoricos(int page, int size) {
    try {
      String url = getBaseUrl() + "/rankings?page=" + page + "&size=" + size;
      return webApiCallerService.get(url, RankingPageDTO.class);
    } catch (Exception e) {
      if (esNotFound(e)) {
        return new RankingPageDTO(List.of(), page, size, 0, 0, true, true);
      }
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }
}