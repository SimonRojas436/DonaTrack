package ar.edu.utn.frba.ddsi.notificaciones.exceptions;

public class AlreadyProcessedException extends RuntimeException {
  public AlreadyProcessedException(String message) {
    super(message);
  }
}
