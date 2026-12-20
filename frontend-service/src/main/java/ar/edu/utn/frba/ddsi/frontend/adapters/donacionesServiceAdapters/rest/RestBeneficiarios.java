package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.BeneficiariosAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioPageDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioProfileDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Component
@Profile({"dev", "prod"})
public class RestBeneficiarios implements BeneficiariosAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestBeneficiarios(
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
  public BeneficiarioPageDTO obtenerBeneficiarios(int page, int size) {
    try {
      String url = getBaseUrl() + "/beneficiarios" + "?" + "page=" + page + "&size=" + size;
      return webApiCallerService.get(url, BeneficiarioPageDTO.class);
    } catch (Exception e) {
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }

  @Override
  public BeneficiarioDTO obtenerBeneficiarioPorId(String id) {
    try {
      String url = getBaseUrl() + "/beneficiarios/" + id;
      return webApiCallerService.getWithoutAuth(url, BeneficiarioDTO.class);
    } catch (Exception e) {
      return null;
    }
  }

  @Override
  public BeneficiarioProfileDTO obtenerPerfilBeneficiario(String usuarioId) {
    String url = getBaseUrl() + "/beneficiarios" + "/perfil";
    return webApiCallerService.get(url, BeneficiarioProfileDTO.class);
  }

  @Override
  public BeneficiarioDTO crearBeneficiario(String usuarioId, BeneficiarioCreateDTO beneficiarioDTO) {
    try {
      String url = getBaseUrl() + "/beneficiarios";
      return webApiCallerService.post(url, beneficiarioDTO, BeneficiarioDTO.class);
    } catch (Exception e) {
      if (esErrorDeDisponibilidad(e)) {
        throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
      }
      throw new IllegalStateException(e.getMessage(), e);
    }
  }
}