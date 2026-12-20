package ar.edu.utn.frba.ddsi.notificaciones.entities.notificaciones;

import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.Destinatario;
import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.mediosContacto.TipoContacto;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "notificacion")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Notificacion {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "destinatario_id", nullable = false)
  private Destinatario destinatario;

  @Enumerated(EnumType.STRING)
  @Column(name = "tipo_medio_contacto", nullable = false)
  private TipoContacto tipoContacto;

  @Column(name = "valor_medio_contacto", nullable = false, columnDefinition = "VARCHAR(255)")
  private String valorContacto;

  @Embedded
  private Mensaje mensaje;

  @CreationTimestamp
  @Column(name = "fecha_emision", nullable = false, updatable = false, columnDefinition = "DATETIME")
  private LocalDateTime fechaEmision;

  @Column(name = "fecha_envio", nullable = true, columnDefinition = "DATETIME")
  private LocalDateTime fechaEnvio;

  @Column(name = "completada", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean completada = false;

  @Column(name = "motivo_error", nullable = true, columnDefinition = "TEXT")
  private String motivoError;

  @Column(name = "intentos", nullable = false, columnDefinition = "INT")
  private int intentos = 0;

  @Column(name = "leida", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean leida = false;

  public Notificacion(
      Destinatario destinatario,
      Mensaje mensaje,
      TipoContacto tipoContacto,
      String valorContacto
  ) {
    this.id = null;
    setDestinatario(destinatario);
    setTipoContacto(tipoContacto);
    setValorContacto(valorContacto);
    setMensaje(mensaje);
    this.completada = false;
    this.motivoError = null;
    this.intentos = 0;
    this.leida = false;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setId(String nuevoId) {
    Assert.hasText(nuevoId, "El id de la notificacion es obligatorio");
    this.id = nuevoId;
  }

  public void setDestinatario(Destinatario nuevoDestinatario) {
    Assert.notNull(nuevoDestinatario, "El destinatario de la notificación es obligatorio");
    this.destinatario = nuevoDestinatario;
  }

  public void setMensaje(Mensaje nuevoMensaje) {
    Assert.notNull(nuevoMensaje, "El mensaje de la notificación es obligatorio");
    this.mensaje = nuevoMensaje;
  }

  public void setTipoContacto(TipoContacto nuevoTipoMedio) {
    Assert.notNull(nuevoTipoMedio, "El tipo de medio de contacto es obligatorio");
    this.tipoContacto = nuevoTipoMedio;
  }

  public void setValorContacto(String nuevoValorMedio) {
    Assert.hasText(nuevoValorMedio, "El valor del medio de contacto (email/teléfono) es obligatorio");
    this.valorContacto = nuevoValorMedio;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void marcarComoCompletada() {
    this.completada = true;
    this.motivoError = null;
    this.fechaEnvio = LocalDateTime.now();
    this.intentos++;
  }

  public void marcarComoFallida(String motivo) {
    this.completada = false;
    this.motivoError = motivo;
    this.intentos++;
  }

  public void marcarComoLeida() {
    this.leida = true;
  }
}
