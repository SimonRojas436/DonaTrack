package ar.edu.utn.frba.ddsi.donaciones.entities.donantes;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TipoJuridico {
  GUBERNAMENTAL("GUBERNAMENTAL", "Gubernamental"),
  ONG("ONG", "Organización No Gubernamental (ONG)"),
  EMPRESA("EMPRESA", "Empresa Privada"),
  INSTITUCION("INSTITUCION", "Institución Educativa / Social");

  private final String codigo;
  private final String descripcion;

  @JsonCreator
  public static TipoJuridico fromString(String codigo) {
    if (codigo == null) return null;
    for (TipoJuridico tipo : values()) {
      if (tipo.getCodigo().equalsIgnoreCase(codigo)) {
        return tipo;
      }
    }
    throw new IllegalArgumentException("Tipo jurídico inválido: " + codigo);
  }

  @JsonValue
  public String getCodigo() {
    return codigo;
  }
}
