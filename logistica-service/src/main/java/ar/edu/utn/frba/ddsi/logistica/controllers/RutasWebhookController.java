package ar.edu.utn.frba.ddsi.logistica.controllers;

import ar.edu.utn.frba.ddsi.logistica.adapters.impl.disilabGeneradorRutas.dtos.RouteResultDto;
import ar.edu.utn.frba.ddsi.logistica.adapters.impl.disilabGeneradorRutas.DisilabGeneradorRutasMapper;
import ar.edu.utn.frba.ddsi.logistica.dtos.planificaciones.PlanificacionResultRequest;
import ar.edu.utn.frba.ddsi.logistica.security.DisilabSignatureValidator;
import ar.edu.utn.frba.ddsi.logistica.services.PlanificacionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@RestController
@RequestMapping("/servicio-logistica/callbacks/rutas")
public class RutasWebhookController {
  private final PlanificacionService planificacionService;
  private final DisilabSignatureValidator disilabSignatureValidator;
  private final ObjectMapper objectMapper;
  private final DisilabGeneradorRutasMapper disilabGeneradorRutasMapper;

  public RutasWebhookController(
      PlanificacionService planificacionService,
      DisilabSignatureValidator disilabSignatureValidator,
      ObjectMapper objectMapper,
      DisilabGeneradorRutasMapper disilabGeneradorRutasMapper
  ) {
    this.planificacionService = planificacionService;
    this.disilabSignatureValidator = disilabSignatureValidator;
    this.objectMapper = objectMapper;
    this.disilabGeneradorRutasMapper = disilabGeneradorRutasMapper;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping
  public ResponseEntity<Void> recibirRutas(
      @RequestHeader("X-Signature") String signature,
      @RequestBody String rawBody
  ) {
    log.info("[WEBHOOK] [RUTAS] Callback recibido desde DisiLab - Validando firma de seguridad");
    disilabSignatureValidator.validarFirma(rawBody, signature);

    try {
      RouteResultDto routeResultDto = objectMapper.readValue(rawBody, RouteResultDto.class);
      log.info("## [WEBHOOK] [RUTAS] Payload deserializado correctamente - Request ID: <{}>", routeResultDto.requestId());
      PlanificacionResultRequest planificacionResultRequest = disilabGeneradorRutasMapper.toResultRequest(routeResultDto);
      planificacionService.procesarPlanificacion(planificacionResultRequest);
      return ResponseEntity.ok().build();
    } catch (Exception e) {
      log.error("## [WEBHOOK] [RUTAS] Error al procesar callback de DisiLab. Payload: <{}>", rawBody, e);
      return ResponseEntity.badRequest().build();
    }
  }
}