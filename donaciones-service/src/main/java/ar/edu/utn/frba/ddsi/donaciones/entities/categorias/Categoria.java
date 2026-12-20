package ar.edu.utn.frba.ddsi.donaciones.entities.categorias;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "categoria")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Categoria {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "nombre", nullable = false, columnDefinition = "VARCHAR(100)")
  private String nombre;

  @Column(name = "eliminada", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean eliminada = false;

  public Categoria(
      String nombre
  ) {
    this.id = null;
    setNombre(nombre);
    this.eliminada = false;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setNombre(String nuevoNombre) {
    Assert.hasText(nuevoNombre, "El nombre de la categoría no puede estar vacío");
    this.nombre = nuevoNombre;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void eliminar() {
    this.eliminada = true;
  }
}