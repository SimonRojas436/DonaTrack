package ar.edu.utn.frba.ddsi.notificaciones.entities.plantillas;

import ar.edu.utn.frba.ddsi.notificaciones.dtos.notificaciones.NotificacionCreateRequest;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.CredencialesGeneradasEvent;
import org.springframework.stereotype.Component;

@Component
public class AutenticacionPlantillaFactory {

  public NotificacionCreateRequest crearNotificacionCredenciales(CredencialesGeneradasEvent event) {
    String asunto = "🔑 ¡Bienvenido a DonaTrack! Tus credenciales de acceso";

    String cuerpo = String.format("""
        ¡Hola %s!

        Se ha creado tu cuenta con éxito en la plataforma DonaTrack.

        Tus datos de acceso son:
        • Usuario / Email: %s
        • Contraseña temporal: %s

        Por razones de seguridad, te recomendamos cambiar tu contraseña al ingresar por primera vez.

        ¡Gracias por sumarte!""", event.nombre(), event.email(), event.passwordTemporal()
    );

    return new NotificacionCreateRequest(event.donanteId(), asunto, cuerpo);
  }
}
