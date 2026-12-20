package ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "donacion")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Donacion {

  @Id
  @Column(name = "id", nullable = false, length = 36)
  private String id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "donante_id", nullable = false)
  private Donante donante;

  @Setter
  @Column(name = "beneficiario_id", nullable = true, columnDefinition = "VARCHAR(36)")
  private String beneficiarioId;

  @Column(name = "categoria", nullable = false, columnDefinition = "VARCHAR(100)")
  private String categoria;

  @Column(name = "cantidad_bienes", nullable = false, columnDefinition = "INT")
  private int cantidadBienes = 0;

  @Setter
  @Column(name = "exitosa", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean exitosa = false;

  @Column(name = "fecha_creacion", nullable = false, columnDefinition = "DATETIME")
  private LocalDateTime fechaHoraCreacion;

  @Setter
  @Column(name = "fecha_entrega", nullable = true, columnDefinition = "DATETIME")
  private LocalDateTime fechaHoraEntrega;

  public Donacion(
      String id,
      Donante donante,
      String beneficiarioId,
      String categoria,
      int cantidadBienes,
      boolean exitosa,
      LocalDateTime fechaHoraCreacion,
      LocalDateTime fechaHoraEntrega
  ) {
    setId(id);
    setDonante(donante);
    this.beneficiarioId = beneficiarioId;
    setCategoria(categoria);
    setCantidadBienes(cantidadBienes);
    this.exitosa = exitosa;
    setFechaHoraCreacion(fechaHoraCreacion);
    this.fechaHoraEntrega = fechaHoraEntrega;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setId(String id) {
    Assert.hasText(id, "El ID de la donación no puede estar vacío");
    this.id = id;
  }

  public void setDonante(Donante donante) {
    Assert.notNull(donante, "La donación debe tener un donante asociado obligatoriamente");
    this.donante = donante;
  }

  public void setCategoria(String categoria) {
    Assert.hasText(categoria, "La categoria de la donación no puede estar vacía");
    this.categoria = categoria;
  }

  public void setCantidadBienes(int cantidadBienes) {
    Assert.isTrue(cantidadBienes >= 0, "La cantidad de bienes no puede ser negativa");
    this.cantidadBienes = cantidadBienes;
  }

  public void setFechaHoraCreacion(LocalDateTime fechaHoraCreacion) {
    Assert.notNull(fechaHoraCreacion, "La fecha de creación de la donación no puede ser nula");
    this.fechaHoraCreacion = fechaHoraCreacion;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void marcarExitosa(String beneficiarioId, LocalDateTime fechaHoraEntrega) {
    Assert.hasText(beneficiarioId, "El beneficiario es obligatorio para una donación exitosa");
    Assert.notNull(fechaHoraEntrega, "La fecha de entrega es obligatoria");
    this.exitosa = true;
    this.beneficiarioId = beneficiarioId;
    this.fechaHoraEntrega = fechaHoraEntrega;
  }
}
