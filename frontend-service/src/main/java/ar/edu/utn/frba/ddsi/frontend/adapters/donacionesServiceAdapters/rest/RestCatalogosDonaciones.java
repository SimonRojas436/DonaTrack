package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.CatalogosDonacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.catalogos.CatalogoDTO;
import ar.edu.utn.frba.ddsi.frontend.internals.WebApiCallerService;
import java.util.Arrays;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile({"dev", "prod"})
public class RestCatalogosDonaciones implements CatalogosDonacionesAdapter {
  private final WebApiCallerService webApiCallerService;
  private final ServicesConfig servicesConfig;

  public RestCatalogosDonaciones(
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
  public List<CatalogoDTO> obtenerEstadosDonacion() {
    try {
      String url = getBaseUrl() + "/catalogos" + "/estados-donacion";
      CatalogoDTO[] response = webApiCallerService.getWithoutAuth(url, CatalogoDTO[].class);
      return response != null ? Arrays.asList(response) : obtenerEstadosDonacionFallback();
    } catch (Exception e) {
      return obtenerEstadosDonacionFallback();
    }
  }

  @Override
  public List<CatalogoDTO> obtenerEstadosBien() {
    try {
      String url = getBaseUrl() + "/catalogos" + "/estados-bien";
      CatalogoDTO[] response = webApiCallerService.getWithoutAuth(url, CatalogoDTO[].class);
      return response != null ? Arrays.asList(response) : obtenerEstadosBienFallback();
    } catch (Exception e) {
      return obtenerEstadosBienFallback();
    }
  }

  @Override
  public List<CatalogoDTO> obtenerUnidadesMedida() {
    try {
      String url = getBaseUrl() + "/catalogos" + "/unidades-medida";
      CatalogoDTO[] response = webApiCallerService.getWithoutAuth(url, CatalogoDTO[].class);
      return response != null ? Arrays.asList(response) : obtenerUnidadesMedidaFallback();
    } catch (Exception e) {
      return obtenerUnidadesMedidaFallback();
    }
  }

  @Override
  public List<CatalogoDTO> obtenerTiposDocumento() {
    try {
      String url = getBaseUrl() + "/catalogos" + "/tipos-documento";
      CatalogoDTO[] response = webApiCallerService.getWithoutAuth(url, CatalogoDTO[].class);
      return response != null ? Arrays.asList(response) : obtenerTiposDocumentoFallback();
    } catch (Exception e) {
      return obtenerTiposDocumentoFallback();
    }
  }

  @Override
  public List<CatalogoDTO> obtenerGeneros() {
    try {
      String url = getBaseUrl() + "/catalogos" + "/generos";
      CatalogoDTO[] response = webApiCallerService.getWithoutAuth(url, CatalogoDTO[].class);
      return response != null ? Arrays.asList(response) : obtenerGenerosFallback();
    } catch (Exception e) {
      return obtenerGenerosFallback();
    }
  }

  @Override
  public List<CatalogoDTO> obtenerTiposJuridicos() {
    try {
      String url = getBaseUrl() + "/catalogos" + "/tipos-juridicos";
      CatalogoDTO[] response = webApiCallerService.getWithoutAuth(url, CatalogoDTO[].class);
      return response != null ? Arrays.asList(response) : obtenerTiposJuridicosFallback();
    } catch (Exception e) {
      return obtenerTiposJuridicosFallback();
    }
  }
  /*<---------------------------------------------------------------------------------------------------------------->*/

  private List<CatalogoDTO> obtenerEstadosDonacionFallback() {
    return List.of(
        new CatalogoDTO("EN_DEPOSITO", "En depósito"),
        new CatalogoDTO("ASIGNACION_REALIZADA", "Asignación realizada"),
        new CatalogoDTO("LISTA_PARA_ENTREGAR", "Lista para entregar"),
        new CatalogoDTO("EN_TRASLADO", "En traslado"),
        new CatalogoDTO("ENTREGADA", "Entregada"),
        new CatalogoDTO("ENTREGA_FALLIDA", "Entrega fallida"),
        new CatalogoDTO("VENCIDA", "Vencida")
    );
  }

  private List<CatalogoDTO> obtenerEstadosBienFallback() {
    return List.of(
        new CatalogoDTO("NUEVO", "Nuevo"),
        new CatalogoDTO("USADO", "Usado")
    );
  }

  private List<CatalogoDTO> obtenerUnidadesMedidaFallback() {
    return List.of(
        new CatalogoDTO("KILOGRAMOS", "Kilogramos"),
        new CatalogoDTO("UNIDADES", "Unidades"),
        new CatalogoDTO("LITROS", "Litros")
    );
  }

  private List<CatalogoDTO> obtenerTiposDocumentoFallback() {
    return List.of(
        new CatalogoDTO("DNI", "DNI"),
        new CatalogoDTO("CUIT", "CUIT")
    );
  }

  private List<CatalogoDTO> obtenerGenerosFallback() {
    return List.of(
        new CatalogoDTO("F", "Femenino"),
        new CatalogoDTO("M", "Masculino"),
        new CatalogoDTO("X", "Prefiero no especificar")
    );
  }

  private List<CatalogoDTO> obtenerTiposJuridicosFallback() {
    return List.of(
        new CatalogoDTO("GUBERNAMENTAL", "Gubernamental")
    );
  }
}