package ar.edu.utn.frba.ddsi.incentivos.entities.categorias;

import ar.edu.utn.frba.ddsi.incentivos.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Mision;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "categoria")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CategoriaDonante {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
  private String descripcion;

  @OneToMany(fetch = FetchType.LAZY)
  @JoinColumn(name = "categoria_id")
  private List<Mision> misiones = new ArrayList<>();

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "sig_categoria_id", nullable = true)
  private CategoriaDonante siguienteCategoria;

  public CategoriaDonante(
      String descripcion,
      List<Mision> misiones,
      CategoriaDonante siguienteCategoria
  ) {
    this.id = null;
    setDescripcion(descripcion);
    setMisiones(misiones);
    setSiguienteCategoria(siguienteCategoria);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setDescripcion(String nuevaDescripcion) {
    Assert.hasText(nuevaDescripcion, "La descripción de la categoría (ej: 'Bronce') no puede estar vacía");
    this.descripcion = nuevaDescripcion;
  }

  public void setMisiones(List<Mision> nuevasMisiones) {
    Assert.notEmpty(nuevasMisiones, "Una categoría de donante debe tener al menos una misión asociada");
    this.misiones = new ArrayList<>(nuevasMisiones);
  }

  public void setSiguienteCategoria(CategoriaDonante siguiente) {
    if (siguiente != null) {
      Assert.isTrue(!siguiente.equals(this), "Una categoría no puede tenerse a sí misma como siguiente nivel");
    }
    this.siguienteCategoria = siguiente;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public boolean tieneSiguienteMision(Mision misionActual) {
    Assert.notNull(misionActual, "La misión a evaluar no puede ser nula");
    if (!this.misiones.contains(misionActual)) return false;

    Mision siguienteMision = misionActual.obtenerSiguienteMision();
    return siguienteMision != null && this.misiones.contains(siguienteMision);
  }

  public Mision obtenerSiguienteMision(Mision misionActual) {
    Assert.notNull(misionActual, "La misión no puede ser nula para calcular la siguiente");
    Assert.isTrue(this.misiones.contains(misionActual), "La misión no pertenece a esta categoría");

    Mision siguienteMision = misionActual.obtenerSiguienteMision();

    Assert.isTrue(siguienteMision != null && this.misiones.contains(siguienteMision),
        "No hay más misiones en esta categoría");

    return siguienteMision;
  }

  public Mision obtenerPrimeraMision() {
    Set<String> idsMisionesSiguientes = this.misiones.stream()
        .map(Mision::obtenerSiguienteMision)
        .filter(Objects::nonNull)
        .map(Mision::getId)
        .collect(Collectors.toSet());

    return this.misiones.stream()
        .filter(m -> !m.isEliminado())
        .filter(m -> !idsMisionesSiguientes.contains(m.getId()))
        .findFirst()
        .orElseThrow(() -> new ResourceNotFoundException("Esta categoría no tiene ninguna misión disponible"));
  }
}