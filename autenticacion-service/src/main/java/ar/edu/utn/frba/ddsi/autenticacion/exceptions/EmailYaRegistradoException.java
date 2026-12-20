package ar.edu.utn.frba.ddsi.autenticacion.exceptions;

public class EmailYaRegistradoException extends RuntimeException {
  public EmailYaRegistradoException(String message) {
    super(message);
  }
}
