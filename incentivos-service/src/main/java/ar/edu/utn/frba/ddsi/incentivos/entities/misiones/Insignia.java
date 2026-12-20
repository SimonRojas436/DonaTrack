package ar.edu.utn.frba.ddsi.incentivos.entities.misiones;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "insignia")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Insignia {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "nombre", nullable = false, columnDefinition = "VARCHAR(100)")
  private String nombre;

  @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
  private String descripcion;

  @Column(name = "url_foto", nullable = false, columnDefinition = "VARCHAR(510)")
  private String urlFoto;

  public Insignia(
      String nombre,
      String descripcion,
      String urlFoto
  ) {
    this.id = null;
    setNombre(nombre);
    setDescripcion(descripcion);
    setUrlFoto(urlFoto);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setNombre(String nuevoNombre) {
    Assert.hasText(nuevoNombre, "El nombre de la insignia no puede estar vacío");
    this.nombre = nuevoNombre;
  }

  public void setDescripcion(String nuevaDescripcion) {
    Assert.hasText(nuevaDescripcion, "La descripción de la insignia es obligatoria para que el usuario sepa qué ganó");
    this.descripcion = nuevaDescripcion;
  }

  public void setUrlFoto(String nuevaUrlFoto) {
    Assert.hasText(nuevaUrlFoto, "La url de la foto de la insignia es obligatoria");
    this.urlFoto = nuevaUrlFoto;
  }
}
