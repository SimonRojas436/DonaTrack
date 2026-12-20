package ar.edu.utn.frba.ddsi.donaciones.entities.categorias;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "subcategoria")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Subcategoria {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "nombre", nullable = false, columnDefinition = "VARCHAR(100)")
  private String nombre;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "categoria_id", nullable = false)
  private Categoria categoria;

  @Enumerated(EnumType.STRING)
  @Column(name = "unidad_medida", nullable = false)
  private UnidadMedida unidadMedida;

  @Column(name = "perecedera", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean perecedera = false;

  @Column(name = "eliminada", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean eliminada = false;

  public Subcategoria(
      String nombre,
      Categoria categoria,
      UnidadMedida unidadMedida,
      boolean perecedera
  ) {
    this.id = null;
    setNombre(nombre);
    setCategoria(categoria);
    setUnidadMedida(unidadMedida);
    setPerecedera(perecedera);
    this.eliminada = false;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setNombre(String nuevoNombre) {
    Assert.hasText(nuevoNombre, "El nombre de la subcategoría no puede estar vacío");
    this.nombre = nuevoNombre;
  }

  public void setCategoria(Categoria nuevaCategoria) {
    Assert.notNull(nuevaCategoria, "La categoría no puede ser nula");
    this.categoria = nuevaCategoria;
  }

  public void setUnidadMedida(UnidadMedida nuevaUnidadMedida) {
    Assert.notNull(nuevaUnidadMedida, "La unidad de medida es obligatoria");
    this.unidadMedida = nuevaUnidadMedida;
  }

  public void setPerecedera(boolean perecedera) {
    Assert.notNull(perecedera, "Si es o no perecedero es obligatoria");
    this.perecedera = perecedera;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void eliminar() {
    this.eliminada = true;
  }
}
