package ar.edu.utn.frba.ddsi.donaciones.exceptions;

public class BusinessRuleException extends RuntimeException {
  public BusinessRuleException(String message) {
    super(message);
  }
}
