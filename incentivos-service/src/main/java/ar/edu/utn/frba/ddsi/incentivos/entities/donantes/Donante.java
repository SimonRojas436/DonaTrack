package ar.edu.utn.frba.ddsi.incentivos.entities.donantes;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.EventoDonacion;
import ar.edu.utn.frba.ddsi.incentivos.entities.categorias.CategoriaDonante;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Mision;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.estrategiasMisiones.EstrategiaMision;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

@Getter
@Entity
@Table(name = "donante")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Donante {

  @Id
  @Column(name = "id", nullable = false, length = 36)
  private String id;

  @Column(name = "usuario_id", nullable = true, columnDefinition = "VARCHAR(36)")
  private String usuarioId;

  @Column(name = "nombre", nullable = false, columnDefinition = "VARCHAR(100)")
  private String nombre;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "categoria_id", nullable = false)
  private CategoriaDonante categoriaDonante;

  @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
  @JoinColumn(name = "act_progreso_id", nullable = true)
  private Progreso progresoActual;

  @Column(name = "eliminado", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean eliminado = false;

  public Donante(
      String id,
      String usuarioId,
      String nombre,
      CategoriaDonante categoriaDonante
  ) {
    setId(id);
    setUsuarioId(usuarioId);
    setNombre(nombre);
    setCategoriaDonante(categoriaDonante);
    this.eliminado = false;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setId(String nuevoId) {
    Assert.hasText(nuevoId, "El ID del donante es obligatorio");
    this.id = nuevoId;
  }

  public void setUsuarioId(String nuevoUsuarioId) {
    Assert.hasText(nuevoUsuarioId, "El usuarioId no puede estar vacío al vincular");
    this.usuarioId = nuevoUsuarioId;
  }

  public void setNombre(String nuevoNombre) {
    Assert.hasText(nuevoNombre, "El nombre del donante no puede estar vacío");
    this.nombre = nuevoNombre;
  }

  public void setCategoriaDonante(CategoriaDonante nuevaCategoria) {
    Assert.notNull(nuevaCategoria, "El donante debe tener una categoría asignada obligatoriamente");
    this.categoriaDonante = nuevaCategoria;
  }

  public void setProgresoActual(Progreso nuevoProgreso) {
    Assert.notNull(nuevoProgreso, "No se puede asignar un progreso nulo al donante");
    this.progresoActual = nuevoProgreso;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void actualizar(String usuarioId, String nombre) {
    if (StringUtils.hasText(usuarioId)) { setUsuarioId(usuarioId); }
    if (StringUtils.hasText(nombre)) { setNombre(nombre); }
  }

  public void eliminar() {
    this.eliminado = true;
  }

  public List<Progreso> procesarImpactoDonacion(EstrategiaMision estrategiaMision, EventoDonacion eventoDonacion) {
    if (this.eliminado || this.progresoActual == null || this.progresoActual.isCompletado()) {
      return List.of();
    }

    Progreso progresoAnterior = this.progresoActual;
    List<Progreso> progresosAfectados = new ArrayList<>(List.of(progresoAnterior));

    progresoAnterior.getMision().evaluarProgreso(estrategiaMision, eventoDonacion, progresoAnterior);

    if (progresoAnterior.isCompletado()) {
      avanzarCaminoMisiones(progresoAnterior.getMision());
      if (this.progresoActual != progresoAnterior) {
        progresosAfectados.add(this.progresoActual);
      }
    }

    return progresosAfectados;
  }

  private void avanzarCaminoMisiones(Mision misionCompletada) {
    if (this.categoriaDonante.tieneSiguienteMision(misionCompletada)) {
      Mision siguienteMision = this.categoriaDonante.obtenerSiguienteMision(misionCompletada);
      setProgresoActual(new Progreso(this, siguienteMision));
    } else if (this.categoriaDonante.getSiguienteCategoria() != null) {
      setCategoriaDonante(this.categoriaDonante.getSiguienteCategoria());
      setProgresoActual(new Progreso(this, this.categoriaDonante.obtenerPrimeraMision()));
    }
  }
}