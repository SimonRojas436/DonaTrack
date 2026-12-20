package ar.edu.utn.frba.ddsi.donaciones.entities.donaciones;

import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.Necesidad;
import ar.edu.utn.frba.ddsi.donaciones.entities.bienes.Bien;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Subcategoria;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.CambioEstadoDonacion;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "donacion_segmentada")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DonacionSegmentada {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "donacion_total_id", nullable = false)
  private DonacionTotal donacionTotal;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "subcategoria_id", nullable = false)
  private Subcategoria subcategoria;

  @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
  @JoinColumn(name = "donacion_segmentada_id", nullable = false)
  private List<Bien> bienes = new ArrayList<>();

  @Enumerated(EnumType.STRING)
  @Column(name = "estado", nullable = false)
  private EstadoDonacion estado;

  @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
  @JoinColumn(name = "donacion_segmentada_id", nullable = false)
  private List<CambioEstadoDonacion> cambiosDeEstado = new ArrayList<>();

  @OneToMany(mappedBy = "donacionSegmentada", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
  private List<HistorialAsignacionDonacion> historialAsignaciones = new ArrayList<>();

  @CreationTimestamp
  @Column(name = "fecha_creacion", nullable = false, updatable = false, columnDefinition = "DATETIME")
  private LocalDateTime fechaHoraCreacion;

  @Column(name = "fecha_asignacion", nullable = true, columnDefinition = "DATE")
  private LocalDate fechaAsignacion;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "necesidad_sat_id", nullable = true)
  private Necesidad necesidadSatisfecha;

  public DonacionSegmentada(
      DonacionTotal donacionTotal,
      Subcategoria subcategoria,
      List<Bien> bienes
  ) {
    this.id = null;
    setDonacionTotal(donacionTotal);
    setSubcategoria(subcategoria);
    Assert.notNull(bienes, "La lista inicial de bienes no puede ser nula");
    this.bienes = new ArrayList<>();
    this.cambiosDeEstado = new ArrayList<>();
    this.historialAsignaciones = new ArrayList<>();
    this.estado = EstadoDonacion.EN_DEPOSITO;
    this.cambiosDeEstado.add(new CambioEstadoDonacion(EstadoDonacion.EN_DEPOSITO,
        "Alta inicial de la donación en depósito"));
    bienes.forEach(this::agregarBien);
    this.fechaAsignacion = null;
    this.necesidadSatisfecha = null;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setDonacionTotal(DonacionTotal donacionTotal) {
    Assert.notNull(donacionTotal, "La donación segmentada debe pertenecer a una donación total");
    this.donacionTotal = donacionTotal;
  }

  public void setSubcategoria(Subcategoria nuevaSubcategoria) {
    Assert.notNull(nuevaSubcategoria, "La subcategoría es obligatoria");
    this.subcategoria = nuevaSubcategoria;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public double getPesoKg() {
    return this.bienes != null ? this.bienes.stream().mapToDouble(Bien::getPesoKg).sum() : 0.0;
  }

  public double getVolumenM3() {
    return this.bienes != null ? this.bienes.stream().mapToDouble(Bien::getVolumenM3).sum() : 0.0;
  }

  public int obtenerCantidadBienes() {
    if (this.bienes == null || this.bienes.isEmpty()) { return 0; }
    return this.bienes.stream().mapToInt(Bien::getCantidad).sum();
  }

  private void agregarBien(Bien bien) {
    Assert.notNull(bien, "No se puede agregar un bien nulo");
    Assert.isTrue(bien.getSubcategoria().equals(this.subcategoria), "El bien pertenece a otra subcategoría");
    this.bienes.add(bien);
  }

  public void asignar(Necesidad necesidad) {
    validarEstadoActual(EstadoDonacion.EN_DEPOSITO);
    Assert.notNull(necesidad, "No se puede asignar una necesidad nula a la donación");
    this.necesidadSatisfecha = necesidad;
    this.necesidadSatisfecha.agregarDonacionesSegmentadas(this);
    this.necesidadSatisfecha.evaluarYSatisfacer();
    this.estado = EstadoDonacion.ASIGNADA;
    this.fechaAsignacion = LocalDate.now();

    if (necesidad.getEntidadBeneficiaria() != null) {
      this.historialAsignaciones.add(
          new HistorialAsignacionDonacion(this, necesidad, necesidad.getEntidadBeneficiaria().getId())
      );
    }

    this.cambiosDeEstado.add(new CambioEstadoDonacion(EstadoDonacion.ASIGNADA,
        "Donación emparejada con una necesidad mediante Matchmaking."));
  }

  public void prepararParaEntrega() {
    validarEstadoActual(EstadoDonacion.ASIGNADA);
    this.estado = EstadoDonacion.LISTA_PARA_ENTREGAR;
    this.cambiosDeEstado.add(new CambioEstadoDonacion(EstadoDonacion.LISTA_PARA_ENTREGAR,
        "Bienes consolidados y listos en playón de carga."));
  }

  public void despachar() {
    validarEstadoActual(EstadoDonacion.LISTA_PARA_ENTREGAR);
    this.estado = EstadoDonacion.EN_TRASLADO;
    this.cambiosDeEstado.add(new CambioEstadoDonacion(EstadoDonacion.EN_TRASLADO,
        "El camión inició el viaje hacia el destino."));
  }

  public void entregar() {
    validarEstadoActual(EstadoDonacion.EN_TRASLADO);
    this.estado = EstadoDonacion.ENTREGADA;
    this.fechaAsignacion = LocalDate.now();
    this.cambiosDeEstado.add(new CambioEstadoDonacion(EstadoDonacion.ENTREGADA,
        "Donación recibida con éxito en el destino."));
  }

  public void registrarFalloEntrega(String motivo) {
    Assert.hasText(motivo, "El motivo del fallo de la entrega es obligatorio.");
    validarEstadoActual(EstadoDonacion.EN_TRASLADO);
    this.estado = EstadoDonacion.ENTREGA_FALLIDA;

    obtenerUltimaAsignacionActiva()
        .ifPresent(h -> h.marcarEntregaFallida(motivo));

    this.cambiosDeEstado.add(new CambioEstadoDonacion(EstadoDonacion.ENTREGA_FALLIDA,
        "Intento de entrega fallido. Motivo: " + motivo));
  }

  public void reingresarADeposito() {
    validarEstadoActual(EstadoDonacion.ENTREGA_FALLIDA);
    this.estado = EstadoDonacion.EN_DEPOSITO;
    this.fechaAsignacion = null;
    if (this.necesidadSatisfecha != null) {
      this.necesidadSatisfecha.removerDonacionSegmentada(this);
      this.necesidadSatisfecha = null;
    }
    this.cambiosDeEstado.add(new CambioEstadoDonacion(EstadoDonacion.EN_DEPOSITO,
        "Donación devuelta al depósito tras entrega fallida. Vuelve al circuito de matchmaking."));
  }

  public void vencer() {
    validarEstadoActual(EstadoDonacion.EN_DEPOSITO);
    this.estado = EstadoDonacion.VENCIDA;
    this.cambiosDeEstado.add(new CambioEstadoDonacion(EstadoDonacion.VENCIDA,
        "La donación superó la fecha de creación de vencimiento sin ser asignada."));
  }

  private void validarEstadoActual(EstadoDonacion estadoEsperado) {
    Assert.isTrue(this.estado == estadoEsperado,
        String.format("Transición inválida: el estado actual es %s (Se esperaba %s)", this.estado, estadoEsperado)
    );
  }

  public boolean estaVencida(LocalDate hoy) {
    return bienes.stream().anyMatch(bien -> bien.getFechaVencimiento() != null && !bien.getFechaVencimiento().isAfter(hoy));
  }

  public boolean esBeneficiarioActual(String beneficiarioId) {
    if (beneficiarioId == null || this.necesidadSatisfecha == null || this.necesidadSatisfecha.getEntidadBeneficiaria() == null) {
      return false;
    }
    return beneficiarioId.equals(this.necesidadSatisfecha.getEntidadBeneficiaria().getId());
  }

  public Optional<HistorialAsignacionDonacion> obtenerUltimaAsignacionActiva() {
    if (this.historialAsignaciones == null || this.historialAsignaciones.isEmpty()) {
      return Optional.empty();
    }
    for (int i = this.historialAsignaciones.size() - 1; i >= 0; i--) {
      HistorialAsignacionDonacion item = this.historialAsignaciones.get(i);
      if (item.isActiva()) {
        return Optional.of(item);
      }
    }
    return Optional.empty();
  }

  public List<CambioEstadoDonacion> getCambiosDeEstadoParaTrazabilidad() {
    if (this.cambiosDeEstado == null || this.cambiosDeEstado.isEmpty()) {
      return this.cambiosDeEstado;
    }
    int idxUltimaFallida = -1;
    for (int i = this.cambiosDeEstado.size() - 1; i >= 0; i--) {
      if (this.cambiosDeEstado.get(i).getEstado() == EstadoDonacion.ENTREGA_FALLIDA) {
        idxUltimaFallida = i;
        break;
      }
    }
    if (idxUltimaFallida >= 0) {
      return this.cambiosDeEstado.subList(idxUltimaFallida, this.cambiosDeEstado.size());
    }
    return this.cambiosDeEstado;
  }
}