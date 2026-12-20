package ar.edu.utn.frba.ddsi.autenticacion.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.regex.Pattern;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "usuario")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Usuario {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "email", nullable = false, unique = true, columnDefinition = "VARCHAR(100)")
  private String email;

  @Column(name = "password", nullable = false, columnDefinition = "VARCHAR(100)")
  private String password;

  @Enumerated(EnumType.STRING)
  @Column(name = "rol", nullable = true)
  private Rol rol;

  public Usuario(
      String email,
      String passwordHash,
      Rol rol
  ) {
    this.id = null;
    setEmail(email);
    setPassword(passwordHash);
    setRol(rol);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setId(String id) {
    Assert.hasText(id, "El ID no puede ser nulo ni estar vacío");
    this.id = id;
  }

  public void setEmail(String nuevoEmail) {
    Assert.hasText(nuevoEmail, "El email es obligatorio");
    String emailLimpio = nuevoEmail.replace("\"", "").trim().toLowerCase();
    Assert.isTrue(Pattern.compile("^[\\p{L}0-9+_.-]+@[\\p{L}0-9.-]+\\.[A-Za-z]{2,}$").matcher(emailLimpio).matches(), "El formato del email es inválido");
    this.email = emailLimpio;
  }

  public void setPassword(String passwordHash) {
    Assert.hasText(passwordHash, "La contraseña no puede estar vacía");
    this.password = passwordHash;
  }

  public void setRol(Rol rol) {
    Assert.notNull(rol, "El rol es obligatorio");
    this.rol = rol;
  }
}
