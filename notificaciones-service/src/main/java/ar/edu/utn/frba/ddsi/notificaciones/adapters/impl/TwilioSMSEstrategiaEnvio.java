package ar.edu.utn.frba.ddsi.notificaciones.adapters.impl;

import ar.edu.utn.frba.ddsi.notificaciones.adapters.EstrategiaEnvioAdapter;
import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.mediosContacto.TipoContacto;
import com.twilio.Twilio;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class TwilioSMSEstrategiaEnvio implements EstrategiaEnvioAdapter {
  @Value("${twilio.account-sid}")
  private String accountSid;

  @Value("${twilio.auth-token}")
  private String authToken;

  @Value("${twilio.sms-number}")
  private String fromNumber;

  @PostConstruct
  public void initTwilio() {
    Twilio.init(accountSid, authToken);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public boolean soporta(TipoContacto tipo) {
    return tipo == TipoContacto.SMS;
  }

  @Override
  public void enviar(String destino, String asunto, String cuerpo) {
    com.twilio.rest.api.v2010.account.Message.creator(
        new com.twilio.type.PhoneNumber(destino),
        new com.twilio.type.PhoneNumber(fromNumber),
        asunto + ": " + cuerpo
    ).create();
  }
}
