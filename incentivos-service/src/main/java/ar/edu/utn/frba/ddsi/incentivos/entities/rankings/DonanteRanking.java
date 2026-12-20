package ar.edu.utn.frba.ddsi.incentivos.entities.rankings;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DonanteRanking {

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "donante_id", nullable = false)
  private Donante donante;

  @Column(name = "cant_misiones_cumplidas", nullable = false, columnDefinition = "INT")
  private int cantidadMisiones = 0;

  @Column(name = "posicion", nullable = false, columnDefinition = "INT")
  private int posicion = 0;

  public DonanteRanking(
      Donante donante,
      int cantidadMisiones,
      int posicion
  ) {
    setDonante(donante);
    setCantidadMisiones(cantidadMisiones);
    setPosicion(posicion);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setDonante(Donante donante) {
    Assert.notNull(donante, "El donante asociado a la posición del ranking es obligatorio");
    this.donante = donante;
  }

  public void setCantidadMisiones(int cantidadMisiones) {
    Assert.isTrue(cantidadMisiones >= 0, "La cantidad de misiones completadas no puede ser negativa");
    this.cantidadMisiones = cantidadMisiones;
  }

  public void setPosicion(int posicion) {
    Assert.isTrue(posicion > 0, "La posición del ranking debe ser un número positivo mayor a cero");
    this.posicion = posicion;
  }
}
