package ar.edu.utn.frba.ddsi.incentivos.entities.misiones;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.EventoDonacion;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Progreso;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.estrategiasMisiones.EstrategiaMision;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "mision")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Mision {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "nombre", nullable = false, columnDefinition = "VARCHAR(100)")
  private String nombre;

  @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
  private String descripcion;

  @Column(name = "objetivo", nullable = false, columnDefinition = "INT")
  private int objetivo = 0;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "insignia_id", nullable = false)
  private Insignia insignia;

  @Enumerated(EnumType.STRING)
  @Column(name = "tipo", nullable = false)
  private TipoMision tipoMision;

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "sig_mision_id", nullable = true)
  private Mision siguienteMision;

  @Column(name = "eliminado", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean eliminado = false;

  public Mision(
      String nombre,
      String descripcion,
      int objetivo,
      Insignia insignia,
      TipoMision tipoMision,
      Mision siguienteMision
  ) {
    this.id = null;
    setNombre(nombre);
    setDescripcion(descripcion);
    setObjetivo(objetivo);
    setInsignia(insignia);
    setTipoMision(tipoMision);
    setSiguienteMision(siguienteMision);
    this.eliminado = false;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setNombre(String nuevoNombre) {
    Assert.hasText(nuevoNombre, "El nombre de la misión no puede estar vacío");
    this.nombre = nuevoNombre;
  }

  public void setDescripcion(String nuevaDescripcion) {
    Assert.hasText(nuevaDescripcion, "La descripción de la misión es obligatoria para guiar al usuario");
    this.descripcion = nuevaDescripcion;
  }

  public void setObjetivo(int nuevoObjetivo) {
    Assert.isTrue(nuevoObjetivo > 0, "El objetivo de la misión debe ser un número mayor a cero");
    this.objetivo = nuevoObjetivo;
  }

  public void setInsignia(Insignia nuevaInsignia) {
    Assert.notNull(nuevaInsignia, "Toda misión debe otorgar una insignia obligatoriamente como recompensa");
    this.insignia = nuevaInsignia;
  }

  public void setTipoMision(TipoMision nuevoTipo) {
    Assert.notNull(nuevoTipo, "La misión debe tener un tipo asociado obligatoriamente");
    this.tipoMision = nuevoTipo;
  }

  public void setSiguienteMision(Mision siguienteMision) {
    if (siguienteMision != null && this.id != null) {
      Assert.isTrue(!siguienteMision.getId().equals(this.id), "Una misión no puede ser su propia siguiente misión");
    }
    this.siguienteMision = siguienteMision;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void eliminar() {
    this.eliminado = true;
  }

  public void evaluarProgreso(EstrategiaMision estrategiaMision, EventoDonacion eventoDonacion, Progreso progreso) {
    Assert.notNull(progreso, "El progreso no puede ser nulo");
    Assert.notNull(progreso.getMision(), "La misión del progreso no puede ser nula");
    Assert.isTrue(this.getId() != null && this.getId().equals(progreso.getMision().getId()), "Se está usando el progreso de otra misión");
    estrategiaMision.evaluarProgreso(eventoDonacion, progreso);

    if ((progreso.getCantidadActual() >= this.objetivo) && !progreso.isCompletado()) {
      progreso.marcarComoCompletado();
    }
  }

  public Mision obtenerSiguienteMision() {
    if (this.siguienteMision == null) {
        return null;
    } else if (!this.siguienteMision.isEliminado()) {
      return this.siguienteMision;
    }

    return this.siguienteMision.obtenerSiguienteMision();
  }
}