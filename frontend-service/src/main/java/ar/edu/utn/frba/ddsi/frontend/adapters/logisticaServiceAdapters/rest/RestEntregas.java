package ar.edu.utn.frba.ddsi.frontend.adapters.logisticaServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.logisticaServiceAdapters.EntregasAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.EntregaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.EntregaEntregadaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.EntregasBeneficiarioDTO;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile({"dev", "prod"})
public class RestEntregas implements EntregasAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestEntregas(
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

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public List<EntregaDTO> obtenerEntregasEnTrasladoPorDonante(String donanteId) {
    try {
      String url = getBaseUrl() + "/entregas" + "/en-traslado" + "/donantes/" + donanteId;
      return webApiCallerService.getList(url, EntregaDTO.class);
    } catch (Exception e) {
      return List.of();
    }
  }

  @Override
  public List<EntregaDTO> obtenerEntregasEnTrasladoPorBeneficiario(String beneficiarioId) {
    try {
      String url = getBaseUrl() + "/entregas" + "/en-traslado" + "/beneficiarios/" + beneficiarioId;
      return webApiCallerService.getList(url, EntregaDTO.class);
    } catch (Exception e) {
      return List.of();
    }
  }

  @Override
  public List<EntregasBeneficiarioDTO> obtenerEntregasEntregadasPorBeneficiario(int limit) {
    try {
      String url = getBaseUrl() + "/entregas/entregadas" + "?" + "limit=" + limit;
      return webApiCallerService.getListWithoutAuth(url, EntregasBeneficiarioDTO.class);
    } catch (Exception e) {
      return List.of();
    }
  }

  @Override
  public void registrarExitoEntregaPorId(String entregaId, EntregaEntregadaDTO dto) {
    try {
      String url = getBaseUrl() + "/entregas/" + entregaId + "/registrar-exito";
      webApiCallerService.postVoid(url, dto);
    } catch (Exception e) {
      throw new RuntimeException("Error al registrar el éxito de la entrega en el servicio de logística: " + e.getMessage(), e);
    }
  }

  @Override
  public void registrarExitoEntregaPorDonacionId(String donacionId, EntregaEntregadaDTO dto) {
    try {
      String url = getBaseUrl() + "/entregas/por-donacion/" + donacionId + "/registrar-exito";
      webApiCallerService.postVoid(url, dto);
    } catch (Exception e) {
      throw new RuntimeException("Error al registrar el éxito de la entrega por donación en el servicio de logística: " + e.getMessage(), e);
    }
  }

  @Override
  public EntregaDTO obtenerEntregaPorDonacionId(String donacionId) {
    String url = getBaseUrl() + "/entregas/por-donacion/" + donacionId;
    try {
      return webApiCallerService.get(url, EntregaDTO.class);
    } catch (Exception e) {
      return null;
    }
  }
}
