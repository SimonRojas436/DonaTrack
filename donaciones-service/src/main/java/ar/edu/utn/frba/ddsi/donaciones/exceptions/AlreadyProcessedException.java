package ar.edu.utn.frba.ddsi.donaciones.exceptions;

public class AlreadyProcessedException extends RuntimeException {
  public AlreadyProcessedException(String message) {
    super(message);
  }
}
