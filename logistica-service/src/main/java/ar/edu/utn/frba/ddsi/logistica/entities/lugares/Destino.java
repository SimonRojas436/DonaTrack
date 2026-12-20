package ar.edu.utn.frba.ddsi.logistica.entities.lugares;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Destino {
  private String beneficiarioId;
  private Ubicacion ubicacion;

  public Destino(
      String beneficiarioId,
      Ubicacion ubicacion
  ) {
    setBeneficiarioId(beneficiarioId);
    setUbicacion(ubicacion);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setBeneficiarioId(String beneficiarioId) {
    Assert.hasText(beneficiarioId, "El nombre del beneficiarioId es obligatorio");
    this.beneficiarioId = beneficiarioId;
  }

  public void setUbicacion(Ubicacion ubicacion) {
    Assert.notNull(ubicacion, "La ubicación del destino es obligatoria");
    this.ubicacion = ubicacion;
  }
}
