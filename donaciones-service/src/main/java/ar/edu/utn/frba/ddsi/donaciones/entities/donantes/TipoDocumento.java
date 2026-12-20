package ar.edu.utn.frba.ddsi.donaciones.entities.donantes;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TipoDocumento {
  DNI("DNI", "Documento Nacional de Identidad (DNI)"),
  CUIT("CUIT", "Clave Única de Identificación Tributaria (CUIT)");

  private final String codigo;
  private final String descripcion;

  @JsonCreator
  public static TipoDocumento fromString(String codigo) {
    if (codigo == null) return null;
    for (TipoDocumento tipo : values()) {
      if (tipo.getCodigo().equalsIgnoreCase(codigo)) {
        return tipo;
      }
    }
    throw new IllegalArgumentException("Tipo de documento inválido: " + codigo);
  }

  @JsonValue
  public String getCodigo() {
    return codigo;
  }
}
