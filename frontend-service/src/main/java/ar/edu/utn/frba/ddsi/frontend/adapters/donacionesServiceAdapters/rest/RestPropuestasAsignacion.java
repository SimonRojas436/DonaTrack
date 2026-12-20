package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.PropuestasAsignacionAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.propuestasAsignacion.AceptarPropuestaAsignacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.propuestasAsignacion.PropuestaAsignacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.propuestasAsignacion.PropuestaAsignacionPageDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile({"dev", "prod"})
public class RestPropuestasAsignacion implements PropuestasAsignacionAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestPropuestasAsignacion(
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
  public PropuestaAsignacionPageDTO obtenerPropuestas(String estado, int page, int size) {
    try {
      StringBuilder url = new StringBuilder(getBaseUrl() + "/propuestas-asignacion" + "?" + "page=" + page + "&size=" + size);
      if (estado != null && !estado.isBlank()) {
        url.append("&estado=").append(estado);
      }
      return webApiCallerService.get(url.toString(), PropuestaAsignacionPageDTO.class);
    } catch (Exception e) {
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }

  @Override
  public void aceptarPropuestaAsignacionPorId(String propuestaId, String necesidadSugeridaId) {
    try {
      String url = getBaseUrl() + "/propuestas-asignacion/" + propuestaId + "/aceptada";
      AceptarPropuestaAsignacionDTO req = new AceptarPropuestaAsignacionDTO(necesidadSugeridaId);
      webApiCallerService.post(url, req, PropuestaAsignacionDTO.class);
    } catch (Exception e) {
      String mensaje = e.getMessage();
      if (mensaje != null && !mensaje.isBlank()) {
        throw new IllegalStateException(mensaje);
      }
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }
}