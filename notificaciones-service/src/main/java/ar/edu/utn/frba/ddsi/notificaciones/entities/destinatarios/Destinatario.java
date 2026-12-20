package ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios;

import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.mediosContacto.MedioContacto;
import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.mediosContacto.TipoContacto;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

@Getter
@Entity
@Table(name = "destinatario")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Destinatario {

  @Id
  @Column(length = 36)
  private String id;

  @Column(name = "usuario_id", nullable = true, columnDefinition = "VARCHAR(36)")
  private String usuarioId;

  @Column(name = "nombre", nullable = false, columnDefinition = "VARCHAR(100)")
  private String nombre;

  @Column(name = "email", nullable = false, columnDefinition = "VARCHAR(255)")
  private String email;

  @Column(name = "telefono", nullable = true, columnDefinition = "VARCHAR(20)")
  private String telefono;

  @Enumerated(EnumType.STRING)
  @Column(name = "tipo_contacto_predeterminado", nullable = false)
  private TipoContacto tipoContactoPredeterminado;

  @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
  @JoinColumn(name = "destinatario_id", nullable = false)
  private List<MedioContacto> mediosContactoAdicionales = new ArrayList<>();

  @Column(name = "eliminado", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean eliminado = false;

  public Destinatario(
      String id,
      String usuarioId,
      String nombre,
      String email,
      String telefono,
      TipoContacto tipoContactoPredeterminado
  ) {
    setId(id);
    this.usuarioId = usuarioId;
    setNombre(nombre);
    setEmail(email);
    setTelefono(telefono);
    setTipoContactoPredeterminado(tipoContactoPredeterminado);
    this.eliminado = false;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setId(String nuevoId) {
    Assert.hasText(nuevoId, "El id del destinatario es obligatorio");
    this.id = nuevoId;
  }

  public void setUsuarioId(String nuevoUsuarioId) {
    Assert.hasText(nuevoUsuarioId, "El usuarioId no puede estar vacío al vincular");
    this.usuarioId = nuevoUsuarioId;
  }

  public void setNombre(String nuevoNombre) {
    Assert.hasText(nuevoNombre, "El nombre del destinatario es obligatorio");
    this.nombre = nuevoNombre;
  }

  public void setEmail(String nuevoEmail) {
    Assert.hasText(nuevoEmail, "El correo electrónico principal es obligatorio");
    this.email = nuevoEmail;
  }

  public void setTelefono(String nuevoTelefono) {
    Optional.ofNullable(nuevoTelefono)
        .ifPresent(t -> Assert.hasText(t, "El teléfono no puede estar vacío si se especifica"));
    this.telefono = nuevoTelefono;
  }

  public void setTipoContactoPredeterminado(TipoContacto tipo) {
    this.tipoContactoPredeterminado = Optional.ofNullable(tipo).orElse(TipoContacto.EMAIL);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void actualizar(String usuarioId, String nombre, String telefono) {
    if (StringUtils.hasText(usuarioId)) { setUsuarioId(usuarioId); }
    if (StringUtils.hasText(nombre)) { setNombre(nombre); }
    if (telefono != null) { setTelefono(telefono); }
  }

  public void eliminar() {
    this.eliminado = true;
    this.mediosContactoAdicionales.forEach(MedioContacto::eliminar);
  }

  public MedioContacto getMedioContactoPredeterminado() {
    String valor = (this.tipoContactoPredeterminado == TipoContacto.EMAIL) ? this.email : this.telefono;
    if (!StringUtils.hasText(valor)) { valor = this.email; }
    MedioContacto medioContacto = new MedioContacto(valor, this.tipoContactoPredeterminado);
    medioContacto.marcarPredeterminado();
    return medioContacto;
  }

  public void eliminarMedioContactoAdicional(String medioContactoId) {
    this.mediosContactoAdicionales.stream()
        .filter(m -> m.getId().equals(medioContactoId) && !m.isEliminado())
        .findFirst()
        .ifPresent(MedioContacto::eliminar);
  }

  public void agregarMedioContactoAdicional(String valor, TipoContacto tipo) {
    if (StringUtils.hasText(valor)) {
      String valorLimpio = valor.trim();

      boolean esIgualAlPrincipal = valorLimpio.equalsIgnoreCase(this.email) || valorLimpio.equals(this.telefono);
      boolean yaExisteEnAdicionales = this.mediosContactoAdicionales.stream()
          .anyMatch(m -> m.getValor().equalsIgnoreCase(valorLimpio) && !m.isEliminado());

      if (!esIgualAlPrincipal && !yaExisteEnAdicionales) {
        MedioContacto medioContacto = new MedioContacto(valorLimpio, tipo);
        this.mediosContactoAdicionales.add(medioContacto);
      }
    }
  }

  public void agregarMediosContactoAdicionales(List<String> valores, TipoContacto tipo) {
    if (valores != null) {
      valores.forEach(v -> agregarMedioContactoAdicional(v, tipo));
    }
  }
}
