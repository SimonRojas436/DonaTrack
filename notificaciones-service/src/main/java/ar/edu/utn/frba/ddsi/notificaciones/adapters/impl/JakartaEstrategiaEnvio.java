package ar.edu.utn.frba.ddsi.notificaciones.adapters.impl;

import ar.edu.utn.frba.ddsi.notificaciones.adapters.EstrategiaEnvioAdapter;
import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.mediosContacto.TipoContacto;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class JakartaEstrategiaEnvio implements EstrategiaEnvioAdapter {
  private final JavaMailSender mailSender;

  public JakartaEstrategiaEnvio(
      JavaMailSender mailSender
  ) {
    this.mailSender = mailSender;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public boolean soporta(TipoContacto tipo) {
    return tipo == TipoContacto.EMAIL;
  }

  @Override
  public void enviar(String destino, String asunto, String cuerpo) {
    SimpleMailMessage mensaje = new SimpleMailMessage();

    mensaje.setTo(destino);
    mensaje.setSubject(asunto);
    mensaje.setText(cuerpo);

    mailSender.send(mensaje);
  }
}
