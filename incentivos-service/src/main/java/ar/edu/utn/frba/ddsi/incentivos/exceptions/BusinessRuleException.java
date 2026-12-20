package ar.edu.utn.frba.ddsi.incentivos.exceptions;

public class BusinessRuleException extends RuntimeException {
  public BusinessRuleException(String message) {
    super(message);
  }
}
