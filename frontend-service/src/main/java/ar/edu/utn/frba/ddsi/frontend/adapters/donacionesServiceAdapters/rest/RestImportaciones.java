package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.ImportacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.importaciones.ImportacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.importaciones.ImportacionPageDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
@Profile({"dev", "prod"})
public class RestImportaciones implements ImportacionesAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestImportaciones(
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
  public ImportacionDTO subirArchivo(MultipartFile archivo) {
    try {
      String url = getBaseUrl() + "/importaciones";
      return webApiCallerService.postMultipart(url, "archivo", archivo, ImportacionDTO.class);
    } catch (Exception e) {
      String mensaje = e.getMessage();
      if (mensaje != null && !mensaje.isBlank()) {
        throw new IllegalStateException(mensaje);
      }
      throw new IllegalStateException("El servicio no está disponible");
    }
  }

  @Override
  public void procesarPendiente(String id) {
    String url = getBaseUrl() + "/importaciones/" + id + "/procesar-pendiente";
    webApiCallerService.post(url, null, Void.class);
  }

  @Override
  public ImportacionPageDTO obtenerImportaciones(int page, int size) {
    try {
      String url = getBaseUrl() + "/importaciones" + "?" + "page=" + page + "&size=" + size;
      List<ImportacionDTO> importaciones = webApiCallerService.getList(url, ImportacionDTO.class);
      return new ImportacionPageDTO(importaciones, page, size, importaciones.size(), 1, true, true);
    } catch (Exception e) {
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }
}
