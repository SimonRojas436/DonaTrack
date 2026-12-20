package ar.edu.utn.frba.ddsi.donaciones.entities.donantes;

import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionTotal;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "donante")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Donante {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "usuario_id", nullable = true, unique = true, columnDefinition = "VARCHAR(255)")
  private String usuarioId;

  @Column(name = "nombre", nullable = false, columnDefinition = "VARCHAR(100)")
  private String nombre;

  @Column(name = "fecha_nacimiento", nullable = true, columnDefinition = "DATE")
  private LocalDate fechaDeNacimiento;

  @Enumerated(EnumType.STRING)
  @Column(name = "genero", nullable = true)
  private Genero genero;

  @Column(name = "direccion", nullable = true, columnDefinition = "VARCHAR(255)")
  private String direccion;

  @Enumerated(EnumType.STRING)
  @Column(name = "tipo_documento", nullable = false)
  private TipoDocumento tipoDocumento;

  @Column(name = "documento", nullable = false, columnDefinition = "VARCHAR(30)")
  private String documento;

  @Enumerated(EnumType.STRING)
  @Column(name = "tipo_persona", nullable = false)
  private TipoPersona tipoPersona;

  @Enumerated(EnumType.STRING)
  @Column(name = "tipo_juridico", nullable = true)
  private TipoJuridico tipoJuridico;

  @Column(name = "rubro", nullable = true, columnDefinition = "VARCHAR(250)")
  private String rubro;

  @Column(name = "email", nullable = false, unique = true, columnDefinition = "VARCHAR(250)")
  private String email;

  @Column(name = "fecha_ult_interaccion", nullable = false, columnDefinition = "DATE")
  private LocalDate fechaUltimaInteraccion;

  @OneToMany(mappedBy = "donante", fetch = FetchType.LAZY)
  private List<DonacionTotal> donaciones = new ArrayList<>();

  @Column(name = "eliminado", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean eliminado = false;

  public Donante(
      String usuarioId,
      String nombre,
      LocalDate fechaDeNacimiento,
      Genero genero,
      String direccion,
      TipoDocumento tipoDocumento,
      String documento,
      TipoPersona tipoPersona,
      TipoJuridico tipoJuridico,
      String rubro,
      String email
  ) {
    this.id = null;
    this.usuarioId = usuarioId;
    setNombre(nombre);
    this.fechaDeNacimiento = fechaDeNacimiento;
    this.genero = genero;
    this.direccion = direccion;
    setTipoDocumento(tipoDocumento);
    setDocumento(documento);
    setTipoPersona(tipoPersona);
    this.tipoJuridico = tipoJuridico;
    setRubro(rubro);
    setEmail(email);
    this.fechaUltimaInteraccion = LocalDate.now();
    this.donaciones = new ArrayList<>();
    this.eliminado = false;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setUsuarioId(String nuevoUsuarioId) {
    Assert.hasText(nuevoUsuarioId, "El usuarioId no puede estar vacío al vincular");
    this.usuarioId = nuevoUsuarioId;
  }

  public void setNombre(String nuevoNombre) {
    Assert.hasText(nuevoNombre, "El nombre del donante es obligatorio");
    this.nombre = nuevoNombre;
  }

  public void setFechaDeNacimiento(LocalDate nuevaFecha) {
    if (nuevaFecha != null) {
      Assert.isTrue(!nuevaFecha.isAfter(LocalDate.now()),
          "La fecha de nacimiento no puede ser futura");
    }
    this.fechaDeNacimiento = nuevaFecha;
  }

  public void setTipoDocumento(TipoDocumento nuevoTipo) {
    Assert.notNull(nuevoTipo, "El tipo de documento es obligatorio");
    this.tipoDocumento = nuevoTipo;
  }

  public void setDocumento(String nuevoDocumento) {
    Assert.hasText(nuevoDocumento, "El número de documento es obligatorio");
    this.documento = nuevoDocumento;
  }

  public void setTipoPersona(TipoPersona nuevoTipoPersona) {
    Assert.notNull(nuevoTipoPersona, "El tipo de persona (HUMANO | JURIDICO) es obligatorio");
    this.tipoPersona = nuevoTipoPersona;
  }

  public void setRubro(String nuevoRubro) {
    Optional.ofNullable(nuevoRubro)
        .ifPresent(r -> Assert.hasText(r, "El rubro no puede estar vacío si se especifica"));
    this.rubro = nuevoRubro;
  }

  public void setEmail(String nuevoEmail) {
    Assert.hasText(nuevoEmail, "El email es obligatorio");
    String emailLimpio = nuevoEmail.replace("\"", "").trim().toLowerCase();
    Assert.isTrue(Pattern.compile("^[a-zA-Z0-9+_.-áéíóúñüäëïöüâêîôûàèìòù]+@[a-zA-Z0-9.-]+\\.[A-Za-z]{2,}$").matcher(emailLimpio).matches(), "El formato del email es inválido");
    this.email = emailLimpio;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void eliminar() {
    this.eliminado = true;
  }
}
