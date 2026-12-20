package ar.edu.utn.frba.ddsi.logistica.exceptions;

public class AlreadyProcessedException extends RuntimeException {
  public AlreadyProcessedException(String message) {
    super(message);
  }
}
