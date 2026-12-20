package ar.edu.utn.frba.ddsi.donaciones.controllers.advice;

import ar.edu.utn.frba.ddsi.donaciones.dtos.errors.ErrorResponse;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.AlreadyProcessedException;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.BusinessRuleException;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.DataConflictException;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.IntegrationException;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.ResourceNotFoundException;
import java.time.Instant;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  // Manejo de Recursos no Encontrados (Ejemplo: no existe un Donante con ID 3) -> HTTP 404
  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
    return build(HttpStatus.NOT_FOUND, "not_found", ex.getMessage());
  }

  // Manejo de Lógica de Negocios (Ejemplo: asignar valores negativos a un contador) -> HTTP 400
  @ExceptionHandler({BusinessRuleException.class, IllegalArgumentException.class, IllegalStateException.class})
  public ResponseEntity<ErrorResponse> handleBadRequest(RuntimeException ex) {
    return build(HttpStatus.BAD_REQUEST, "bad_request", ex.getMessage());
  }

  // Manejo de Conflictos (Ejemplo: CUIT/DNI o Razón Social duplicada) -> HTTP 409
  @ExceptionHandler(DataConflictException.class)
  public ResponseEntity<ErrorResponse> handleConflict(DataConflictException ex) {
    return build(HttpStatus.CONFLICT, "conflict", ex.getMessage());
  }

  // Manejo de peticiones que ya fueron procesadas previamente -> HTTP 409
  @ExceptionHandler(AlreadyProcessedException.class)
  public ResponseEntity<ErrorResponse> handleAlreadyProcessed(AlreadyProcessedException ex) {
    return build(HttpStatus.CONFLICT, "already_processed", ex.getMessage());
  }

  // Manejo de Fallas con Servicios Externos (Ejemplo: n8n o Servicio de Notificaciones caidos) -> HTTP 502
  @ExceptionHandler(IntegrationException.class)
  public ResponseEntity<ErrorResponse> handleIntegration(IntegrationException ex) {
    return build(HttpStatus.BAD_GATEWAY, "integration_error", ex.getMessage());
  }

  // Manejo de Fallo de Validación Estructural de los DTOs -> HTTP 400
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
    String detalles = ex.getBindingResult().getFieldErrors().stream()
        .map(error -> error.getField() + ": " + error.getDefaultMessage())
        .collect(Collectors.joining(", "));

    return build(HttpStatus.BAD_REQUEST, "validation_error", detalles);
  }

  // Manejo de Acceso Denegado por falta de roles/permisos (@PreAuthorize) -> HTTP 403
  @ExceptionHandler(AccessDeniedException.class)
  public ResponseEntity<ErrorResponse> handleAccessDenied(AccessDeniedException ex) {
    return build(HttpStatus.FORBIDDEN, "access_denied", "No tiene los permisos necesarios para realizar esta acción");
  }

  // Manejo de Errores Internos Inesperados -> HTTP 500
  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleUnexpected(Exception ex) {
    ex.printStackTrace();
     return build(HttpStatus.INTERNAL_SERVER_ERROR, "internal_error", "Ocurrió un error interno");
  }

  private ResponseEntity<ErrorResponse> build(HttpStatus status, String error, String message) {
    return ResponseEntity.status(status)
        .body(new ErrorResponse(error, message, Instant.now()));
  }
}
