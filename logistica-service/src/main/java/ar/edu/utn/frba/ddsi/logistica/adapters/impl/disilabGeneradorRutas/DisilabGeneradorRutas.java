package ar.edu.utn.frba.ddsi.logistica.adapters.impl.disilabGeneradorRutas;

import ar.edu.utn.frba.ddsi.logistica.adapters.GeneradorRutasAdapter;
import ar.edu.utn.frba.ddsi.logistica.adapters.impl.disilabGeneradorRutas.dtos.PlanRouteResponseDto;
import ar.edu.utn.frba.ddsi.logistica.adapters.impl.disilabGeneradorRutas.dtos.PlanRouteDto;
import ar.edu.utn.frba.ddsi.logistica.exceptions.IntegrationException;
import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class DisilabGeneradorRutas implements GeneradorRutasAdapter {
  private final RestTemplate restTemplate;
  private final DisilabGeneradorRutasMapper disilabGeneradorRutasMapper;
  private final String baseWebhookUrl;
  private final String apiKey;
  private final double whLat;
  private final double whLng;
  private final String whAddress;

  public DisilabGeneradorRutas(
      RestTemplate restTemplate,
      DisilabGeneradorRutasMapper disilabGeneradorRutasMapper,
      @Value("${disilab.api.base-url}") String baseWebhookUrl,
      @Value("${disilab.api.api-key}") String apiKey,
      @Value("${disilab.warehouse.latitude}") double whLat,
      @Value("${disilab.warehouse.longitude}") double whLng,
      @Value("${disilab.warehouse.address}") String whAddress
  ) {
    this.restTemplate = restTemplate;
    this.disilabGeneradorRutasMapper = disilabGeneradorRutasMapper;
    this.baseWebhookUrl = baseWebhookUrl;
    this.apiKey = apiKey;
    this.whLat = whLat;
    this.whLng = whLng;
    this.whAddress = whAddress;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public void solicitarPlanificacion(String requestId, List<Entrega> entregas, List<Camion> camiones) {

    System.out.println("\n☎️ [ADAPTER] === ENVIANDO PETICIÓN A GENERADOR DE RUTAS ===");

    PlanRouteDto.WarehouseDto warehouseDto = new PlanRouteDto.WarehouseDto(whLat, whLng, whAddress);

    LocalDate hoy = LocalDate.now();
    String startWindow = hoy.atTime(9, 0).atZone(ZoneOffset.UTC).toInstant().toString();
    String endWindow = hoy.atTime(18, 0).atZone(ZoneOffset.UTC).toInstant().toString();
    PlanRouteDto.TimeWindowDto timeWindowDto = new PlanRouteDto.TimeWindowDto(startWindow, endWindow);

    PlanRouteDto planRouteDto = disilabGeneradorRutasMapper
        .toRequest(requestId, timeWindowDto, warehouseDto, entregas, camiones);
    System.out.println("📦 [DEBUG-ADAPTER] DisilabRouteRequest construido con éxito para RequestId: " + requestId);

    try {
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);
      headers.set("accept", "application/json");
      headers.setBearerAuth(apiKey);
      HttpEntity<PlanRouteDto> entity = new HttpEntity<>(planRouteDto, headers);
      ResponseEntity<PlanRouteResponseDto> disiLabResponse = restTemplate
          .postForEntity(baseWebhookUrl + "/api/v1/plan-route", entity, PlanRouteResponseDto.class);
      PlanRouteResponseDto planRouteResponseDto = disiLabResponse.getBody();
      if (planRouteResponseDto == null) {
        throw new IntegrationException("La respuesta de DisiLab fue exitosa, pero el cuerpo vino vacío.");
      } else if ("FAILED".equalsIgnoreCase(planRouteResponseDto.status())) {
        throw new IntegrationException("DisiLab falló al recibir la solicitud. Estado: FAILED");
      }

      System.out.println("✅ [DEBUG-ADAPTER] Simulación exitosa. Retornando control al Service en paz.\n");
    } catch (Exception e) {
      System.out.println("❌ [DEBUG-ADAPTER] Error capturado en el Adapter: " + e.getMessage());
      throw new IntegrationException("Error al enviar la planificación a DisiLab: " + e.getMessage());
    }
  }
}