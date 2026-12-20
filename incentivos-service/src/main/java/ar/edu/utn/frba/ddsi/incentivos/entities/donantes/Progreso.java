package ar.edu.utn.frba.ddsi.incentivos.entities.donantes;

import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Mision;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "progreso")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Progreso {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "donante_id", nullable = false)
  private Donante donante;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "mision_id", nullable = false)
  private Mision mision;

  @Column(name = "cantidad_actual", nullable = false, columnDefinition = "INT")
  private int cantidadActual = 0;

  @Column(name = "fecha_inicio", nullable = false, columnDefinition = "DATETIME")
  private LocalDateTime fechaHoraInicio;

  @Column(name = "fecha_ult_mod", nullable = true, columnDefinition = "DATETIME")
  private LocalDateTime fechaHoraUltimaModificacion;

  @Column(name = "completado", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean completado = false;

  @Column(name = "fecha_completado", nullable = true, columnDefinition = "DATETIME")
  private LocalDateTime fechaHoraCompletado;

  @ElementCollection(targetClass = String.class, fetch = FetchType.EAGER)
  @CollectionTable(name = "progreso_categoria_registrada", joinColumns = @JoinColumn(name = "progreso_id", nullable = false))
  @Column(name = "nombre", nullable = false, columnDefinition = "VARCHAR(100)")
  private Set<String> categoriasRegistradas = new HashSet<>();

  public Progreso(
      Donante donante,
      Mision mision
  ) {
    this.id = null;
    setDonante(donante);
    setMision(mision);
    this.cantidadActual = 0;
    this.fechaHoraInicio = LocalDateTime.now();
    this.fechaHoraUltimaModificacion = null;
    this.completado = false;
    this.categoriasRegistradas = new HashSet<>();
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setDonante(Donante donante) {
    Assert.notNull(donante, "El progreso debe tener un donante asociado obligatoriamente");
    this.donante = donante;
  }

  public void setMision(Mision mision) {
    Assert.notNull(mision, "El progreso debe estar asociado a una misión obligatoriamente");
    this.mision = mision;
  }

  public void setFechaHoraUltimaModificacion(LocalDateTime fechaModificacion) {
    if (this.fechaHoraUltimaModificacion != null) {
      Assert.isTrue(!fechaModificacion.isBefore(this.fechaHoraUltimaModificacion),
          "La fecha de modificacion no puede ser más vieja que el último progreso guardado");
    }
    this.fechaHoraUltimaModificacion = fechaModificacion;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public int distanciaAObjetivo() {
    return Math.max(0, this.mision.getObjetivo() - this.cantidadActual);
  }

  public void actualizarCantidadActual(int nuevaCantidad, LocalDateTime fechaModificacion) {
    Assert.notNull(fechaModificacion, "La fecha de la donación es obligatoria para registrar el avance");
    Assert.isTrue(!this.completado, "No se puede alterar el progreso de una misión que ya fue completada");
    Assert.isTrue(nuevaCantidad >= 0, "La cantidad actual de progreso no puede ser negativa");
    this.cantidadActual = nuevaCantidad;
    setFechaHoraUltimaModificacion(fechaModificacion);
  }

  public void marcarComoCompletado() {
    Assert.isTrue(!this.completado, "La misión ya se encuentra en estado completada");
    this.completado = true;
    this.fechaHoraCompletado = LocalDateTime.now();
  }

  public void registrarCategoria(String categoria) {
    System.out.println("🔍 [PROGRESO] registrarCategoria llamado con: '" + categoria + "'");
    System.out.println("🔍 [PROGRESO] Categorías registradas antes: " + this.categoriasRegistradas);
    
    if (categoria != null && !categoria.isBlank()) {
      // Crear un nuevo HashSet para forzar que Hibernate detecte el cambio
      Set<String> nuevasCategorias = new HashSet<>(this.categoriasRegistradas);
      nuevasCategorias.add(categoria);
      this.categoriasRegistradas = nuevasCategorias;
      
      System.out.println("🔍 [PROGRESO] Categorías registradas después: " + this.categoriasRegistradas);
      System.out.println("🔍 [PROGRESO] Tamaño del HashSet: " + this.categoriasRegistradas.size());
    } else {
      System.out.println("🔍 [PROGRESO] Categoría es null o blank, no se registra");
    }
  }

  public int getCantidadCategoriasUnicas() {
    return this.categoriasRegistradas.size();
  }
}
