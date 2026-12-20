package ar.edu.utn.frba.ddsi.notificaciones.entities.notificadores;

import ar.edu.utn.frba.ddsi.notificaciones.adapters.EstrategiaEnvioAdapter;
import ar.edu.utn.frba.ddsi.notificaciones.exceptions.BusinessRuleException;
import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.Destinatario;
import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.mediosContacto.MedioContacto;
import ar.edu.utn.frba.ddsi.notificaciones.entities.notificaciones.Mensaje;
import ar.edu.utn.frba.ddsi.notificaciones.entities.notificaciones.Notificacion;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class Notificador {
  private List<EstrategiaEnvioAdapter> estrategiasEnvioAdapters;

  public Notificador(
      List<EstrategiaEnvioAdapter> estrategiasEnvioAdapters
  ) {
    this.estrategiasEnvioAdapters = estrategiasEnvioAdapters;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void enviar(Notificacion notificacion) {
    try {
      Destinatario destinatario = notificacion.getDestinatario();
      MedioContacto medioContacto = destinatario.getMedioContactoPredeterminado();
      Mensaje mensaje = notificacion.getMensaje();

      EstrategiaEnvioAdapter estrategiaEnvioAdapter = estrategiasEnvioAdapters.stream()
          .filter(n -> n.soporta(medioContacto.getTipo()))
          .findFirst()
          .orElseThrow(() -> new BusinessRuleException("Protocolo no soportado: " + medioContacto.getTipo()));

      estrategiaEnvioAdapter.enviar(medioContacto.getValor(), mensaje.getAsunto(), mensaje.getCuerpo());

      notificacion.marcarComoCompletada();
    } catch (Exception e) {
      notificacion.marcarComoFallida(e.getMessage());
    }
  }
}
