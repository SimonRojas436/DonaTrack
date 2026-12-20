package ar.edu.utn.frba.ddsi.notificaciones.controllers.advice;

import ar.edu.utn.frba.ddsi.notificaciones.dtos.errors.ErrorResponse;
import ar.edu.utn.frba.ddsi.notificaciones.exceptions.BusinessRuleException;
import ar.edu.utn.frba.ddsi.notificaciones.exceptions.DataConflictException;
import ar.edu.utn.frba.ddsi.notificaciones.exceptions.IntegrationException;
import ar.edu.utn.frba.ddsi.notificaciones.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.notificaciones.exceptions.UnauthorizedException;
import jakarta.validation.ConstraintViolationException;
import java.time.Instant;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

  // Manejo de Recursos no Encontrados -> HTTP 404 (WARN: el cliente buscó un ID inexistente)
  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
    log.warn("Recurso no encontrado: {}", ex.getMessage());
    return build(HttpStatus.NOT_FOUND, "not_found", ex.getMessage());
  }

  // Manejo de Reglas de Negocios / Assertions -> HTTP 400 (WARN: violación de regla de dominio)
  @ExceptionHandler({
      BusinessRuleException.class,
      IllegalArgumentException.class,
      IllegalStateException.class
  })
  public ResponseEntity<ErrorResponse> handleBadRequest(RuntimeException ex) {
    log.warn("Solicitud inválida (regla de negocio/parámetro): {}", ex.getMessage());
    return build(HttpStatus.BAD_REQUEST, "bad_request", ex.getMessage());
  }

  // Fallo de JSON / Enum inválido -> HTTP 400 (WARN)
  @ExceptionHandler(HttpMessageNotReadableException.class)
  public ResponseEntity<ErrorResponse> handleHttpMessageNotReadable(HttpMessageNotReadableException ex) {
    String mensaje = "El cuerpo de la petición no es válido o contiene un Enum/valor incorrecto.";
    if (ex.getCause() != null && ex.getCause().getMessage() != null) {
      mensaje = ex.getCause().getMessage();
    }
    log.warn("Error de lectura JSON/Enum en el body entrante: {}", mensaje);
    return build(HttpStatus.BAD_REQUEST, "invalid_json_format", mensaje);
  }

  // Validaciones de DTOs con @Valid -> HTTP 400 (WARN)
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
    String detalles = ex.getBindingResult().getFieldErrors().stream()
        .map(error -> error.getField() + ": " + error.getDefaultMessage())
        .collect(Collectors.joining(", "));
    log.warn("Fallo de validación en DTO: {}", detalles);
    return build(HttpStatus.BAD_REQUEST, "validation_error", detalles);
  }

  // Mismatch de tipos en URL / QueryParams -> HTTP 400 (WARN)
  @ExceptionHandler(MethodArgumentTypeMismatchException.class)
  public ResponseEntity<ErrorResponse> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
    String mensaje = String.format("El parámetro '%s' con valor '%s' es de un tipo incorrecto.", ex.getName(), ex.getValue());
    log.warn("Mismatch de tipo en parámetro HTTP: {}", mensaje);
    return build(HttpStatus.BAD_REQUEST, "type_mismatch", mensaje);
  }

  // Validaciones sobre PathVariable con @Validated -> HTTP 400 (WARN)
  @ExceptionHandler(ConstraintViolationException.class)
  public ResponseEntity<ErrorResponse> handleConstraintViolation(ConstraintViolationException ex) {
    log.warn("Violación de restricciones en URL: {}", ex.getMessage());
    return build(HttpStatus.BAD_REQUEST, "validation_error", ex.getMessage());
  }

  // Conflictos de datos -> HTTP 409 (WARN)
  @ExceptionHandler(DataConflictException.class)
  public ResponseEntity<ErrorResponse> handleConflict(DataConflictException ex) {
    log.warn("Conflicto de datos: {}", ex.getMessage());
    return build(HttpStatus.CONFLICT, "conflict", ex.getMessage());
  }

  // Error con Servicios Externos -> HTTP 502 (ERROR: fallo de infraestructura / integración)
  @ExceptionHandler(IntegrationException.class)
  public ResponseEntity<ErrorResponse> handleIntegration(IntegrationException ex) {
    log.error("Error de integración con servicio externo: {}", ex.getMessage(), ex);
    return build(HttpStatus.BAD_GATEWAY, "integration_error", ex.getMessage());
  }

  // Autenticación / Firma inválida -> HTTP 401 (WARN)
  @ExceptionHandler(UnauthorizedException.class)
  public ResponseEntity<ErrorResponse> handleUnauthorized(UnauthorizedException ex) {
    log.warn("Intento no autorizado: {}", ex.getMessage());
    return build(HttpStatus.UNAUTHORIZED, "unauthorized", ex.getMessage());
  }

  // Métodos HTTP no soportado -> HTTP 405 (WARN)
  @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
  public ResponseEntity<ErrorResponse> handleMethodNotSupported(HttpRequestMethodNotSupportedException ex) {
    log.warn("Método HTTP no soportado: {}", ex.getMessage());
    return build(HttpStatus.METHOD_NOT_ALLOWED, "method_not_allowed", ex.getMessage());
  }

  // Errores Inesperados -> HTTP 500 (ERROR: Bug en código o BD caída)
  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleUnexpected(Exception ex) {
    log.error("Excepción no controlada capturada en GlobalExceptionHandler: ", ex);
    return build(HttpStatus.INTERNAL_SERVER_ERROR, "internal_error", "Ocurrió un error interno inesperado");
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  private ResponseEntity<ErrorResponse> build(HttpStatus status, String error, String message) {
    return ResponseEntity.status(status)
        .body(new ErrorResponse(error, message, Instant.now()));
  }
}