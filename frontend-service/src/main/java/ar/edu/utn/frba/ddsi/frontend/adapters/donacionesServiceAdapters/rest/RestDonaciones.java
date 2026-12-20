package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.DonacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.DonacionCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.DonacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.DonacionPageDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile({"dev", "prod"})
public class RestDonaciones implements DonacionesAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestDonaciones(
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
  public DonacionDTO crearDonacion(DonacionCreateDTO dto) {
    try {
      String url = getBaseUrl() + "/donaciones-totales";
      return webApiCallerService.post(url, dto, DonacionDTO.class);
    } catch (Exception e) {
      String mensaje = e.getMessage();
      if (mensaje != null && !mensaje.isBlank()) {
        throw new IllegalStateException(mensaje);
      }
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }

  @Override
  public DonacionPageDTO obtenerDonacionesPorDonante(String estado, String categoriaId, String subcategoriaId, int page, int size) {
    try {
      StringBuilder url = new StringBuilder(getBaseUrl() + "/donantes" + "/mis-donaciones" + "?" + "page=" + page + "&size=" + size);
      if (estado != null && !estado.isBlank()) url.append("&estado=").append(estado);
      if (categoriaId != null && !categoriaId.isBlank()) url.append("&categoriaId=").append(categoriaId);
      if (subcategoriaId != null && !subcategoriaId.isBlank()) url.append("&subcategoriaId=").append(subcategoriaId);
      return webApiCallerService.get(url.toString(), DonacionPageDTO.class);
    } catch (Exception e) {
      return new DonacionPageDTO(List.of(), page, size, 0, 0, true, true);
    }
  }

  @Override
  public DonacionPageDTO obtenerDonacionesAsignadasPorBeneficiario(String estado, String categoriaId, String subcategoriaId, int page, int size) {
    try {
      StringBuilder url = new StringBuilder(getBaseUrl() + "/beneficiarios" + "/mis-donaciones-asignadas" + "?" + "page=" + page + "&size=" + size);
      if (estado != null && !estado.isBlank()) url.append("&estado=").append(estado);
      if (categoriaId != null && !categoriaId.isBlank()) url.append("&categoriaId=").append(categoriaId);
      if (subcategoriaId != null && !subcategoriaId.isBlank()) url.append("&subcategoriaId=").append(subcategoriaId);
      return webApiCallerService.get(url.toString(), DonacionPageDTO.class);
    } catch (Exception e) {
      return new DonacionPageDTO(List.of(), page, size, 0, 0, true, true);
    }
  }

  @Override
  public DonacionPageDTO obtenerDonacionesVencidas(int page, int size) {
    try {
      String url = getBaseUrl() + "/donaciones-segmentadas" + "/vencidas" + "?" + "page=" + page + "&size=" + size;
      return webApiCallerService.get(url, DonacionPageDTO.class);
    } catch (Exception e) {
      return new DonacionPageDTO(List.of(), page, size, 0, 0, true, true);
    }
  }

  @Override
  public void vencerDonacion(String donacionId) {
    try {
      String url = getBaseUrl() + "/donaciones-segmentadas/" + donacionId + "/vencer";
      webApiCallerService.postVoid(url, null);
    } catch (Exception e) {
      String mensaje = e.getMessage();
      if (mensaje != null && !mensaje.isBlank()) {
        throw new IllegalStateException(mensaje);
      }
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }

  @Override
  public List<DonacionDTO> obtenerDonacionesSegmentadas() {
    try {
      String url = getBaseUrl() + "/donaciones-segmentadas";
      List<DonacionDTO> lista = webApiCallerService.getList(url, DonacionDTO.class);
      return lista != null ? lista : List.of();
    } catch (Exception e) {
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }

  @Override
  public List<DonacionDTO> obtenerDonacionesFallidas() {
    try {
      String url = getBaseUrl() + "/donaciones-segmentadas/fallidas?page=0&size=100";
      DonacionPageDTO page = webApiCallerService.get(url, DonacionPageDTO.class);
      return page != null && page.content() != null ? page.content() : List.of();
    } catch (Exception e) {
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }

  @Override
  public List<DonacionDTO> obtenerDonacionesEntregadasRecientes() {
    try {
      String url = getBaseUrl() + "/donaciones-segmentadas" + "/entregadas" + "/recientes";
      List<DonacionDTO> lista = webApiCallerService.getListWithoutAuth(url, DonacionDTO.class);
      return lista != null ? lista : List.of();
    } catch (Exception e) {
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }

  @Override
  public void replanificarDonacion(String donacionId) {
    try {
      String url = getBaseUrl() + "/donaciones-segmentadas/" + donacionId + "/reingresar";
      webApiCallerService.postVoid(url, null);
    } catch (Exception e) {
      String mensaje = e.getMessage();
      if (mensaje != null && !mensaje.isBlank()) {
        throw new IllegalStateException(mensaje);
      }
      throw new ServiceNotAvailableException("En este momento está función no se encuentra disponible inténtelo más tarde", e);
    }
  }
}