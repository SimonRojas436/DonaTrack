package ar.edu.utn.frba.ddsi.frontend.adapters.notificacionesServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.notificacionesServiceAdapters.NotificacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.notificaciones.NotificacionPageDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile({"dev", "prod"})
public class RestNotificaciones implements NotificacionesAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestNotificaciones(
      WebApiCallerService webApiCallerService,
      ServicesConfig servicesConfig
  ) {
    this.webApiCallerService = webApiCallerService;
    this.servicesConfig = servicesConfig;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  private String getBaseUrl() {
    return servicesConfig.getServicioNotificacionesUrl();
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public NotificacionPageDTO obtenerNotificacionesNoLeidasPorDestinatario(int page, int size) {
    try {
      String url = getBaseUrl() + "/destinatarios/mis-notificaciones" + "?" + "page=" + page + "&size=" + size + "&sort=fechaEmision,desc";
      return webApiCallerService.get(url, NotificacionPageDTO.class);
    } catch (Exception e) {
      throw new ServiceNotAvailableException("El servicio de notificaciones no está disponible en este momento.", e);
    }
  }

  @Override
  public void marcarNotificacionComoLeida(String notificacionId) {
    try {
      String url = getBaseUrl() + "/notificaciones/" + notificacionId + "/leida";
      webApiCallerService.postVoid(url, Void.class);
    } catch (Exception e) {
      throw new ServiceNotAvailableException("El servicio de notificaciones no está disponible en este momento.", e);
    }
  }
}