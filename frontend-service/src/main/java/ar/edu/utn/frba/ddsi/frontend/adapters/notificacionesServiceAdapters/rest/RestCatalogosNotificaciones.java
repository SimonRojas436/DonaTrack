package ar.edu.utn.frba.ddsi.frontend.adapters.notificacionesServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.notificacionesServiceAdapters.CatalogosNotificacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.catalogos.CatalogoDTO;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import java.util.Arrays;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile({"dev", "prod"})
public class RestCatalogosNotificaciones implements CatalogosNotificacionesAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestCatalogosNotificaciones(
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
  public List<CatalogoDTO> obtenerMediosContacto() {
    try {
      String url = getBaseUrl() + "/catalogos" + "/medios-contacto";
      CatalogoDTO[] response = webApiCallerService.getWithoutAuth(url, CatalogoDTO[].class);
      return response != null ? Arrays.asList(response) : obtenerMediosContactoFallback();
    } catch (Exception e) {
      return obtenerMediosContactoFallback();
    }
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  private List<CatalogoDTO> obtenerMediosContactoFallback() {
    return List.of(
        new CatalogoDTO("EMAIL", "Correo Electrónico"),
        new CatalogoDTO("WHATSAPP", "WhatsApp"),
        new CatalogoDTO("SMS", "SMS")
    );
  }
}
