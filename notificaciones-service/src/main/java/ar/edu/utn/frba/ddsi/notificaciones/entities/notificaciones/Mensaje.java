package ar.edu.utn.frba.ddsi.notificaciones.entities.notificaciones;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Mensaje {

  @Column(name = "asunto", nullable = false, columnDefinition = "VARCHAR(255)")
  private String asunto;

  @Column(name = "cuerpo", nullable = false, columnDefinition = "TEXT")
  private String cuerpo;

  public Mensaje(
      String asunto,
      String cuerpo
  ) {
    setAsunto(asunto);
    setCuerpo(cuerpo);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setAsunto(String nuevoAsunto) {
    Assert.hasText(nuevoAsunto, "El asunto del mensaje es obligatorio");
    this.asunto = nuevoAsunto;
  }

  public void setCuerpo(String nuevoCuerpo) {
    Assert.hasText(nuevoCuerpo, "El cuerpo del mensaje es obligatorio");
    this.cuerpo = nuevoCuerpo;
  }
}
