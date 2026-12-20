package ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.mediosContacto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TipoContacto {
  EMAIL("EMAIL", "Correo electrónico"),
  WHATSAPP("WHATSAPP", "Teléfono (Whatsapp)"),
  SMS("SMS", "Teléfono (SMS)");

  private final String codigo;
  private final String descripcion;
}
