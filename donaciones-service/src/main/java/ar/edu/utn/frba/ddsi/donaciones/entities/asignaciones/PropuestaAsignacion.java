package ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones;

import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "propuesta_asignacion")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PropuestaAsignacion {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "donacion_id", nullable = false)
  private DonacionSegmentada donacionSegmentada;

  @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
  @JoinColumn(name = "propuesta_asig_id", nullable = false)
  private List<NecesidadSugerida> necesidadesSugeridas;

  @Enumerated(EnumType.STRING)
  @Column(name = "estado", nullable = false)
  private EstadoAsignacion estado;

  public PropuestaAsignacion(
      DonacionSegmentada donacionSegmentada,
      List<NecesidadSugerida> necesidadesSugeridas
  ) {
    this.id = null;
    setDonacionSegmentada(donacionSegmentada);
    setNecesidadesSugeridas(necesidadesSugeridas);
    this.estado = EstadoAsignacion.PENDIENTE;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setDonacionSegmentada(DonacionSegmentada nuevaDonacion) {
    Assert.notNull(nuevaDonacion, "La donación segmentada es obligatoria");
    this.donacionSegmentada = nuevaDonacion;
  }

  public void setNecesidadesSugeridas(List<NecesidadSugerida> nuevasSugerencias) {
    Assert.notNull(nuevasSugerencias, "La lista de necesidades sugeridas no puede ser nula");
    this.necesidadesSugeridas = new ArrayList<>(nuevasSugerencias);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void aceptar(NecesidadSugerida necesidadSugerida) {
    Assert.isTrue(this.estado == EstadoAsignacion.PENDIENTE,
        "No se puede aceptar la propuesta porque ya fue procesada (Estado actual: " + this.estado + ")");
    Assert.notNull(necesidadSugerida, "La necesidad seleccionada no puede ser nula");
    Assert.isTrue(this.necesidadesSugeridas.contains(necesidadSugerida),
        "La necesidad elegida no pertenece a esta propuesta");

    necesidadSugerida.marcarComoSeleccionada();
    this.estado = EstadoAsignacion.ACEPTADA;
  }

  public void rechazar() {
    Assert.isTrue(this.estado == EstadoAsignacion.PENDIENTE,
        "No se puede rechazar la propuesta porque ya fue procesada (Estado actual: " + this.estado + ")");
    this.estado = EstadoAsignacion.RECHAZADA;
  }
}
