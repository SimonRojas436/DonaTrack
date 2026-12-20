package ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "entidad_beneficiaria")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class EntidadBeneficiaria {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "usuario_id", nullable = true, unique = true, columnDefinition = "VARCHAR(255)")
  private String usuarioId;

  @Column(name = "razon_social", nullable = false, columnDefinition = "VARCHAR(100)")
  private String razonSocial;

  @Column(name = "email", nullable = false, unique = true, columnDefinition = "VARCHAR(255)")
  private String email;

  @Column(name = "direccion", nullable = false, columnDefinition = "VARCHAR(255)")
  private String direccion;

  @Column(name = "latitud", nullable = false, columnDefinition = "DOUBLE")
  private double latitud;

  @Column(name = "longitud", nullable = false, columnDefinition = "DOUBLE")
  private double longitud;

  @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
  private String descripcion;

  @Column(name = "url_foto", nullable = false, columnDefinition = "VARCHAR(255)")
  private String urlFoto;

  @OneToMany(mappedBy = "entidadBeneficiaria", fetch = FetchType.LAZY)
  private List<Necesidad> necesidades = new ArrayList<>();

  @Column(name = "eliminada", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean eliminada;

  public EntidadBeneficiaria(
      String usuarioId,
      String razonSocial,
      String email,
      String direccion,
      double latitud,
      double longitud,
      String descripcion,
      String urlFoto
  ) {
    this.id = null;
    this.usuarioId = usuarioId;
    setRazonSocial(razonSocial);
    setEmail(email);
    setDireccion(direccion);
    setLatitud(latitud);
    setLongitud(longitud);
    setDescripcion(descripcion);
    setUrlFoto(urlFoto);
    this.necesidades = new ArrayList<>();
    this.eliminada = false;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setUsuarioId(String nuevoUsuarioId) {
    Assert.hasText(nuevoUsuarioId, "El usuarioId no puede estar vacío al vincular");
    this.usuarioId = nuevoUsuarioId;
  }

  public void setRazonSocial(String nuevaRazonSocial) {
    Assert.hasText(nuevaRazonSocial, "La razón social de la entidad es obligatoria");
    this.razonSocial = nuevaRazonSocial;
  }

  public void setEmail(String nuevoEmail) {
    Assert.hasText(nuevoEmail, "El email institucional de la entidad es obligatorio");
    String emailLimpio = nuevoEmail.replace("\"", "").trim().toLowerCase();
    Assert.isTrue(Pattern.compile("^[\\p{L}0-9+_.-]+@[\\p{L}0-9.-]+\\.[A-Za-z]{2,}$").matcher(emailLimpio).matches(), "El formato del email es inválido");
    this.email = emailLimpio;
  }

  public void setDireccion(String nuevaDireccion) {
    Assert.hasText(nuevaDireccion, "La dirección de la entidad es obligatoria");
    this.direccion = nuevaDireccion;
  }

  public void setLatitud(Double nuevaLatitud) {
    Assert.notNull(nuevaLatitud, "La latitud es obligatoria");
    this.latitud = nuevaLatitud;
  }

  public void setLongitud(Double nuevaLongitud) {
    Assert.notNull(nuevaLongitud, "La longitud es obligatoria");
    this.longitud = nuevaLongitud;
  }

  public void setDescripcion(String nuevaDescripcion) {
    Assert.hasText(nuevaDescripcion, "La descripcion de la entidad es obligatoria");
    this.descripcion = nuevaDescripcion;
  }

  public void setUrlFoto(String nuevaUrlFoto) {
    Assert.hasText(nuevaUrlFoto, "La foto de la entidad es obligatoria");
    this.urlFoto = nuevaUrlFoto;
  }
  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void eliminar() {
    this.eliminada = true;
  }
}
