package ar.edu.utn.frba.ddsi.logistica.entities.rutas;

import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.util.Assert;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Parada {

  private int numeroParada;

  @DocumentReference(lazy = true)
  private Entrega entrega;

  private LocalDateTime fechaLlegadaEstimada;

  public Parada(
      int numeroParada,
      Entrega entrega,
      LocalDateTime fechaLlegadaEstimada
  ) {
    setNumeroParada(numeroParada);
    setEntrega(entrega);
    setFechaLlegadaEstimada(fechaLlegadaEstimada);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setNumeroParada(int numeroParada) {
    Assert.isTrue(numeroParada > 0, "El número de parada debe ser mayor a cero");
    this.numeroParada = numeroParada;
  }

  public void setEntrega(Entrega entrega) {
    Assert.notNull(entrega, "La entrega asociada a la parada es obligatoria");
    this.entrega = entrega;
  }

  public void setFechaLlegadaEstimada(LocalDateTime fechaLlegadaEstimada) {
    Assert.notNull(fechaLlegadaEstimada, "La fecha de llegada estimada es obligatoria");
    this.fechaLlegadaEstimada = fechaLlegadaEstimada;
  }
}
