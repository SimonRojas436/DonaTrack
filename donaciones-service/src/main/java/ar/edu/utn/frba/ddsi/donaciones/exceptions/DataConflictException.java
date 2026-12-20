package ar.edu.utn.frba.ddsi.donaciones.exceptions;

public class DataConflictException extends RuntimeException {
  public DataConflictException(String message) {
    super(message);
  }
}
