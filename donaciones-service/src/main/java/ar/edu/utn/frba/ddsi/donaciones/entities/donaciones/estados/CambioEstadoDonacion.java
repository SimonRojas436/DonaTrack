package ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados;

import jakarta.persistence.*;
import java.time.LocalDate;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "cambio_estado_donacion")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CambioEstadoDonacion {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Enumerated(EnumType.STRING)
  @Column(name = "estado", nullable = false)
  private EstadoDonacion estado;

  @Column(name = "motivo", nullable = false, columnDefinition = "TEXT")
  private String motivo;

  @Column(name = "fecha", nullable = false, columnDefinition = "DATE")
  private LocalDate fecha;

  public CambioEstadoDonacion(
      EstadoDonacion estado,
      String motivo
  ) {
    setEstado(estado);
    setMotivo(motivo);
    this.fecha = LocalDate.now();
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setEstado(EstadoDonacion nuevoEstado) {
    Assert.notNull(nuevoEstado, "El estado del cambio no puede ser nulo");
    this.estado = nuevoEstado;
  }

  public void setMotivo(String nuevoMotivo) {
    Assert.hasText(nuevoMotivo, "El motivo del cambio de estado es obligatorio");
    this.motivo = nuevoMotivo;
  }
}
