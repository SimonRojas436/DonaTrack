package ar.edu.utn.frba.ddsi.donaciones.entities.donaciones;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.Donante;
import java.util.Objects;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "donacion_total")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DonacionTotal {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "donante_id", nullable = false)
  private Donante donante;

  @Column(name = "fecha_hora_creacion", nullable = false, columnDefinition = "DATETIME")
  private LocalDateTime fechaHoraCreacion;

  @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
  private String descripcion;

  @OneToMany(mappedBy = "donacionTotal", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
  private List<DonacionSegmentada> donacionesSegmentadas = new ArrayList<>();

  public DonacionTotal(
      Donante donante,
      String descripcion
  ) {
    this.id = null;
    setDonante(donante);
    this.fechaHoraCreacion = LocalDateTime.now();
    setDescripcion(descripcion);
    this.donacionesSegmentadas = new ArrayList<>();
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setDonante(Donante nuevoDonante) {
    Assert.notNull(nuevoDonante, "El donante no puede ser nulo");
    this.donante = nuevoDonante;
  }

  public void setDescripcion(String nuevaDescripcion) {
    Assert.hasText(nuevaDescripcion, "La descripción no puede estar vacía");
    this.descripcion = nuevaDescripcion;
  }

  public void setDonacionesSegmentadas(List<DonacionSegmentada> nuevasDonaciones) {
    Assert.notNull(nuevasDonaciones, "La lista de donaciones no puede ser nula");
    this.donacionesSegmentadas.clear();
    this.donacionesSegmentadas.addAll(nuevasDonaciones);
  }
}