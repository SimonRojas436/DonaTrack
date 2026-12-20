package ar.edu.utn.frba.ddsi.notificaciones.entities.plantillas;

import ar.edu.utn.frba.ddsi.notificaciones.dtos.notificaciones.NotificacionCreateRequest;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.DonacionAsignadaEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.DonanteInactivoEvent;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class DonacionesPlantillaFactory {

  public List<NotificacionCreateRequest> crearDonacionAsignada(DonacionAsignadaEvent event) {
    String asunto = "📦 Donación Asignada con Éxito";

    String cuerpoDonante = String.format("""
        ¡Hola!
        
        Tu donación ha sido asignada para cubrir una necesidad de la comunidad.
        
        ¡Muchas gracias por colaborar!""");

    String cuerpoBeneficiario = String.format("""
        ¡Hola!
        
        Se ha asignado una nueva donación para cubrir su necesidad registrada.
        
        Pronto nos pondremos en contacto para coordinar la logística.""");

    return List.of(
        new NotificacionCreateRequest(String.valueOf(event.donanteId()), asunto, cuerpoDonante),
        new NotificacionCreateRequest(String.valueOf(event.beneficiarioId()), asunto, cuerpoBeneficiario)
    );
  }

  public NotificacionCreateRequest crearInactivoEvent(DonanteInactivoEvent event) {
    String asunto = "❤️ ¡Te extrañamos en DonaTrack!";
    String cuerpo = String.format("""
        ¡Hola %s!
        
        Hace un tiempo no registramos actividad en tu cuenta. Hay muchas necesidades esperando ayuda.
        
        ¡Ingresá a DonaTrack y fijate cómo podés seguir transformando realidades hoy!""", event.nombre());

    return new NotificacionCreateRequest(String.valueOf(event.donanteId()), asunto, cuerpo);
  }
}
