package ar.edu.utn.frba.ddsi.donaciones.entities.donantes;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Genero {
  F("F", "Femenino"),
  M("M", "Masculino"),
  X("X", "Otro");

  private final String codigo;
  private final String descripcion;

  @JsonCreator
  public static Genero fromString(String codigo) {
    if (codigo == null) return null;
    for (Genero genero : values()) {
      if (genero.getCodigo().equalsIgnoreCase(codigo)) {
        return genero;
      }
    }
    throw new IllegalArgumentException("Género inválido: " + codigo);
  }

  @JsonValue
  public String getCodigo() {
    return codigo;
  }
}