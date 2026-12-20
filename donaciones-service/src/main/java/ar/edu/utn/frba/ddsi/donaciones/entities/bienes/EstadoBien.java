package ar.edu.utn.frba.ddsi.donaciones.entities.bienes;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EstadoBien {
  NUEVO("NUEVO", "Nuevo"),
  USADO("USADO", "Usado");

  private final String codigo;
  private final String descripcion;

  @JsonCreator
  public static EstadoBien fromString(String value) {
    if (value == null) return null;
    for (EstadoBien estado : EstadoBien.values()) {
      if (estado.codigo.equalsIgnoreCase(value) || estado.name().equalsIgnoreCase(value)) {
        return estado;
      }
    }
    throw new IllegalArgumentException("EstadoBien inválido: " + value);
  }

  @JsonValue
  public String getCodigo() {
    return codigo;
  }
}