package ar.edu.utn.frba.ddsi.autenticacion.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "refresh_token")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RefreshToken {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "token", nullable = false, unique = true, columnDefinition = "VARCHAR(255)")
  private String token;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "usuario_id", nullable = false)
  private Usuario usuario;

  @Column(name = "expiry_date", nullable = false)
  private LocalDateTime expiryDate;

  @Column(name = "revoked", nullable = false)
  private Boolean revoked = false;

  public RefreshToken(
      String token,
      Usuario usuario,
      LocalDateTime expiryDate
  ) {
    this.id = null;
    setToken(token);
    setUsuario(usuario);
    setExpiryDate(expiryDate);
    this.revoked = false;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setId(String id) {
    Assert.hasText(id, "El ID no puede ser nulo ni estar vacío");
    this.id = id;
  }

  public void setToken(String token) {
    Assert.hasText(token, "El token es obligatorio");
    this.token = token;
  }

  public void setUsuario(Usuario usuario) {
    Assert.notNull(usuario, "El usuario es obligatorio");
    this.usuario = usuario;
  }

  public void setExpiryDate(LocalDateTime expiryDate) {
    Assert.notNull(expiryDate, "La fecha de expiración es obligatoria");
    this.expiryDate = expiryDate;
  }

  public void setRevoked(Boolean revoked) {
    Assert.notNull(revoked, "El estado de revocación es obligatorio");
    this.revoked = revoked;
  }

  public boolean isExpired() {
    return LocalDateTime.now().isAfter(expiryDate);
  }

  public boolean isValid() {
    return !revoked && !isExpired();
  }

  public void revoke() {
    this.revoked = true;
  }
}
