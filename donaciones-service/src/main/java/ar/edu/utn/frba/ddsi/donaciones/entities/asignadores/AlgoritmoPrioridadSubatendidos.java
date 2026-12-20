package ar.edu.utn.frba.ddsi.donaciones.entities.asignadores;

import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.Necesidad;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;
import java.time.LocalDate;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

@Getter
@Component
public class AlgoritmoPrioridadSubatendidos implements AlgoritmoAsignacion {
  private final String nombre;
  private double factorSuavizado;

  public AlgoritmoPrioridadSubatendidos(
      @Value("${matchmaking.subatendidos.suavizado}") double factorSuavizado
  ) {
    this.nombre = "Algoritmo de prioridad de subatendidos";
    setFactorSuavizado(factorSuavizado);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setFactorSuavizado(double factorSuavizado) {
    Assert.isTrue(factorSuavizado > 0 && factorSuavizado <= 1,
        "El factor de suavizado debe ser mayor a cero y menor o igual a uno");
    this.factorSuavizado = factorSuavizado;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public TipoAlgoritmoAsignacion getTipo() {
    return TipoAlgoritmoAsignacion.PRIORIDAD_SUBATENDIDOS;
  }

  @Override
  public double calcularScore(DonacionSegmentada donacionSegmentada, Necesidad necesidad) {
    return 1.0 / (1.0 + factorSuavizado * cantDonacionesTrimestre(necesidad));
  }

  private Long cantDonacionesTrimestre(Necesidad necesidad) {
    LocalDate fechaLimite = LocalDate.now().minusDays(90);

    return necesidad.getEntidadBeneficiaria().getNecesidades().stream()
        .flatMap(n -> n.getDonacionesSegmentadas().stream())
        .filter(d -> (d.getFechaAsignacion() != null && d.getFechaAsignacion().isAfter(fechaLimite)))
        .count();
  }
}