package ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones;

import ar.edu.utn.frba.ddsi.donaciones.entities.asignadores.TipoAlgoritmoAsignacion;
import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.Necesidad;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "necesidad_sugerida")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class NecesidadSugerida {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "necesidad_id", nullable = false)
  private Necesidad necesidad;

  @Enumerated(EnumType.STRING)
  @Column(name = "algoritmo", nullable = false)
  private TipoAlgoritmoAsignacion algoritmo;

  @Column(name = "score", nullable = false, columnDefinition = "DOUBLE")
  private double score = 0;

  @Column(name = "seleccionada", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean seleccionada = false;

  public NecesidadSugerida(
      Necesidad necesidad,
      TipoAlgoritmoAsignacion algoritmo,
      double score
  ) {
    this.id = null;
    setNecesidad(necesidad);
    setAlgoritmo(algoritmo);
    setScore(score);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setNecesidad(Necesidad nuevaNecesidad) {
    Assert.notNull(nuevaNecesidad, "La necesidad es obligatoria");
    this.necesidad = nuevaNecesidad;
  }

  public void setAlgoritmo(TipoAlgoritmoAsignacion nuevoAlgoritmo) {
    Assert.notNull(nuevoAlgoritmo, "El nombre del algoritmo es obligatorio y no puede estar vacío");
    this.algoritmo = nuevoAlgoritmo;
  }

  public void setScore(double nuevoScore) {
    Assert.isTrue(nuevoScore >= 0.0, "El score asignado por el algoritmo no puede ser negativo");
    this.score = nuevoScore;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void marcarComoSeleccionada() {
    this.seleccionada = true;
  }
}
