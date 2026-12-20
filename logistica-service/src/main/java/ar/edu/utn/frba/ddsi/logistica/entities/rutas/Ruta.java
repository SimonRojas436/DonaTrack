package ar.edu.utn.frba.ddsi.logistica.entities.rutas;

import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.util.Assert;

@Getter
@Document(collection = "ruta")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Ruta {

  @Id
  private String id;

  @DocumentReference(lazy = true)
  private Camion camion;

  private double distanciaTotalKm;

  private int duracionTotalMin;

  private LocalDateTime fechaInicioEstimada;

  private LocalDateTime fechaFinEstimada;

  private List<Parada> paradas;

  public Ruta(
      Camion camion,
      double distanciaTotalKm,
      int duracionTotalMin,
      LocalDateTime fechaInicioEstimada,
      LocalDateTime fechaFinEstimada,
      List<Parada> paradas
  ) {
    this.id = null;
    setCamion(camion);
    setDistanciaTotalKm(distanciaTotalKm);
    setDuracionTotalMin(duracionTotalMin);
    setFechaInicioEstimada(fechaInicioEstimada);
    setFechaFinEstimada(fechaFinEstimada);
    setParadas(paradas);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setId(String nuevoId) {
    Assert.hasText(nuevoId, "El ID de la ruta es obligatorio");
    this.id = nuevoId;
  }

  public void setCamion (Camion camion) {
    Assert.notNull(camion, "El camion de la ruta no puede ser nulo");
    this.camion = camion;
  }

  public void setDistanciaTotalKm(double distanciaTotalKm) {
    Assert.isTrue(distanciaTotalKm > 0, "La distancia total debe ser mayor a cero");
    this.distanciaTotalKm = distanciaTotalKm;
  }

  public void setDuracionTotalMin(int duracionTotalMin) {
    Assert.isTrue(duracionTotalMin > 0, "La duración total debe ser mayor a cero");
    this.duracionTotalMin = duracionTotalMin;
  }

  public void setFechaInicioEstimada(LocalDateTime fechaInicioEstimada) {
    Assert.notNull(fechaInicioEstimada, "La fecha de inicio estimada es obligatoria");
    this.fechaInicioEstimada = fechaInicioEstimada;
  }

  public void setFechaFinEstimada(LocalDateTime fechaFinEstimada) {
    Assert.notNull(fechaFinEstimada, "La fecha de fin estimada es obligatoria");
    if (this.fechaInicioEstimada != null) {
      Assert.isTrue(fechaFinEstimada.isAfter(this.fechaInicioEstimada), "La fecha de fin debe ser posterior a la fecha de inicio");
    }
    this.fechaFinEstimada = fechaFinEstimada;
  }

  public void setParadas(List<Parada> paradas) {
    Assert.notEmpty(paradas, "La lista de paradas de la ruta no puede estar vacía");
    this.paradas = paradas;
  }
}
