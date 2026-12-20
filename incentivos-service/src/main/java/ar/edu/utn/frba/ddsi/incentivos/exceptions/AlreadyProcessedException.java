package ar.edu.utn.frba.ddsi.incentivos.exceptions;

public class AlreadyProcessedException extends RuntimeException {
  public AlreadyProcessedException(String message) {
    super(message);
  }
}
