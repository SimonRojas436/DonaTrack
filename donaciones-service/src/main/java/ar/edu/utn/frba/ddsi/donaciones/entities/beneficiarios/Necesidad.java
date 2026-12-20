package ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios;

import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Subcategoria;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;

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
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "necesidad")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Necesidad {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
  private String descripcion;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "subcategoria_id", nullable = false)
  private Subcategoria subcategoria;

  @Column(name = "cantidad_requerida", nullable = false, columnDefinition = "INT")
  private int cantidadRequerida = 0;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "beneficiario_id", nullable = false)
  private EntidadBeneficiaria entidadBeneficiaria;

  @Column(name = "fecha_inicio", nullable = false, columnDefinition = "DATE")
  private LocalDate fechaCreacion;

  @Column(name = "periodo", nullable = false, columnDefinition = "INT")
  private int periodo = 0;

  @Column(name = "satisfecha", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean satisfecha;

  @Column(name = "eliminada", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean eliminada;

  @Column(name = "fue_duplicado", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean fueDuplicado;

  @OneToMany(mappedBy = "necesidadSatisfecha", fetch = FetchType.LAZY)
  private List<DonacionSegmentada> donacionesSegmentadas = new ArrayList<>();

  @Enumerated(EnumType.STRING)
  @Column(name = "tipo", nullable = false)
  private TipoNecesidad tipoNecesidad;

  public Necesidad(
      String descripcion,
      Subcategoria subcategoria,
      int cantidadRequerida,
      EntidadBeneficiaria entidadBeneficiaria,
      int periodo,
      TipoNecesidad tipoNecesidad
  ) {
    this.id = null;
    setDescripcion(descripcion);
    setSubcategoria(subcategoria);
    setCantidadRequerida(cantidadRequerida);
    setEntidadBeneficiaria(entidadBeneficiaria);
    this.fechaCreacion = LocalDate.now();
    setPeriodo(periodo);
    this.satisfecha = false;
    this.eliminada = false;
    this.fueDuplicado = tipoNecesidad == TipoNecesidad.EXTRAORDINARIA;
    this.donacionesSegmentadas = new ArrayList<>();
    this.tipoNecesidad = tipoNecesidad;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void eliminar() { this.eliminada = true; }

  public void setDescripcion(String nuevaDescripcion) {
    Assert.hasText(nuevaDescripcion, "La descripción no puede estar vacía o ser nula");
    this.descripcion = nuevaDescripcion;
  }

  public void setSubcategoria(Subcategoria nuevaSubcategoria) {
    Assert.notNull(nuevaSubcategoria, "La subcategoría es obligatoria");
    this.subcategoria = nuevaSubcategoria;
  }

  public void setCantidadRequerida(int nuevaCantidad) {
    Assert.isTrue(nuevaCantidad > 0, "La cantidad requerida debe ser mayor a cero");
    this.cantidadRequerida = nuevaCantidad;
  }

  public void setEntidadBeneficiaria(EntidadBeneficiaria nuevaEntidadBeneficiaria) {
    Assert.notNull(nuevaEntidadBeneficiaria, "La entidad beneficiaria es obligatoria");
    this.entidadBeneficiaria = nuevaEntidadBeneficiaria;
  }

  public void setPeriodo(int nuevoPeriodo) {
    Assert.isTrue(nuevoPeriodo >= 0, "El período de recurrencia no puede ser negativo");
    this.periodo = nuevoPeriodo;
  }

  public void setFueDuplicado(boolean fueDuplicado) {
    this.fueDuplicado = fueDuplicado;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void agregarDonacionesSegmentadas(DonacionSegmentada donacionSegmentada) {
    this.donacionesSegmentadas.add(donacionSegmentada);
  }

  public void removerDonacionSegmentada(DonacionSegmentada donacionSegmentada) {
    this.donacionesSegmentadas.remove(donacionSegmentada);
  }

  public int getCantidadAsignada() {
    if (this.donacionesSegmentadas == null || this.donacionesSegmentadas.isEmpty()) { return 0; }
    return this.donacionesSegmentadas.stream().mapToInt(DonacionSegmentada::obtenerCantidadBienes).sum();
  }

  public double getPorcentajeCobertura() {
    if (this.cantidadRequerida <= 0) { return 0.0; }
    double porcentaje = ((double) getCantidadAsignada() / this.cantidadRequerida) * 100.0;
    return Math.min(100.0, Math.round(porcentaje * 100.0) / 100.0);
  }

  public boolean estaSatisfecha() {
    return getCantidadAsignada() >= this.cantidadRequerida;
  }

  public void marcarComoSatisfecha() {
    this.satisfecha = true;
  }

  public void evaluarYSatisfacer() {
    if (estaSatisfecha()) { marcarComoSatisfecha(); }
  }

  public boolean esRenovable(LocalDate fechaReferencia) {
    if (this.tipoNecesidad != TipoNecesidad.RECURRENTE || this.periodo <= 0) { return false; }
    return !this.fechaCreacion.plusDays(this.periodo).isAfter(fechaReferencia);
  }

  public Necesidad renovar(LocalDate fechaInicioCiclo) {
    Necesidad nueva = new Necesidad(this.descripcion, this.subcategoria, this.cantidadRequerida, this.entidadBeneficiaria, this.periodo, this.tipoNecesidad);
    nueva.fechaCreacion = fechaInicioCiclo;
    return nueva;
  }
}
