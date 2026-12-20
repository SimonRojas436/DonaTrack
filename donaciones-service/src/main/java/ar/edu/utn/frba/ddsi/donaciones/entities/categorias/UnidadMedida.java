package ar.edu.utn.frba.ddsi.donaciones.entities.categorias;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UnidadMedida {
  KILOGRAMOS("KILOGRAMOS", "Kilogramos (kg)"),
  UNIDADES("UNIDADES", "Unidades"),
  LITROS("LITROS", "Litros (L)");

  private final String codigo;
  private final String descripcion;

  @JsonCreator
  public static UnidadMedida fromString(String value) {
    if (value == null) return null;
    for (UnidadMedida unidad : UnidadMedida.values()) {
      if (unidad.codigo.equalsIgnoreCase(value) || unidad.name().equalsIgnoreCase(value)) {
        return unidad;
      }
    }
    throw new IllegalArgumentException("UnidadMedida inválida: " + value);
  }

  @JsonValue
  public String getCodigo() {
    return codigo;
  }
}