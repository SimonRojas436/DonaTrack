package ar.edu.utn.frba.ddsi.donaciones.entities.donaciones;

import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.Necesidad;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "historial_asignacion_donacion")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class HistorialAsignacionDonacion {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "donacion_segmentada_id", nullable = false)
  private DonacionSegmentada donacionSegmentada;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "necesidad_id", nullable = false)
  private Necesidad necesidad;

  @Column(name = "beneficiario_id", nullable = false)
  private String beneficiarioId;

  @Enumerated(EnumType.STRING)
  @Column(name = "estado_asignacion", nullable = false)
  private EstadoDonacion estadoAsignacion;

  @Column(name = "motivo_fallo", columnDefinition = "TEXT")
  private String motivoFallo;

  @Column(name = "fecha_registro", nullable = false)
  private LocalDateTime fechaRegistro;

  @Column(name = "activa", nullable = false)
  private boolean activa;

  public HistorialAsignacionDonacion(
      DonacionSegmentada donacionSegmentada,
      Necesidad necesidad,
      String beneficiarioId
  ) {
    Assert.notNull(donacionSegmentada, "La donación segmentada es obligatoria");
    Assert.notNull(necesidad, "La necesidad es obligatoria");
    Assert.hasText(beneficiarioId, "El ID del beneficiario es obligatorio");
    this.donacionSegmentada = donacionSegmentada;
    this.necesidad = necesidad;
    this.beneficiarioId = beneficiarioId;
    this.estadoAsignacion = EstadoDonacion.ASIGNADA;
    this.motivoFallo = null;
    this.fechaRegistro = LocalDateTime.now();
    this.activa = true;
  }

  public void marcarEntregaFallida(String motivo) {
    this.estadoAsignacion = EstadoDonacion.ENTREGA_FALLIDA;
    this.motivoFallo = motivo;
    this.activa = false;
  }

  public void desactivar() {
    this.activa = false;
  }
}