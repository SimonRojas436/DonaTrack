package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.ArchivosAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.archivos.ArchivoSubidoDTO;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
@Profile({"dev", "prod"})
public class RestArchivos implements ArchivosAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestArchivos(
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
  public ArchivoSubidoDTO subirFoto(MultipartFile foto, String tipo) {
    try {
      String url = getBaseUrl() + "/archivos" + "/fotos" + "?" + "tipo=" + tipo;
      return webApiCallerService.postMultipart(url, "foto", foto, ArchivoSubidoDTO.class);
    } catch (Exception e) {
      throw new RuntimeException("Error al subir la imagen al microservicio de donaciones: " + e.getMessage(), e);
    }
  }
}
