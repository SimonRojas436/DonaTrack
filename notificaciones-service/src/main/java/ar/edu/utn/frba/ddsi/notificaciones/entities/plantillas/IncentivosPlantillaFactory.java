package ar.edu.utn.frba.ddsi.notificaciones.entities.plantillas;

import ar.edu.utn.frba.ddsi.notificaciones.dtos.notificaciones.NotificacionCreateRequest;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.CategoriaCambioEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.MisionCumplidaEvent;
import org.springframework.stereotype.Component;

@Component
public class IncentivosPlantillaFactory {

  public NotificacionCreateRequest crearMisionCumplida(MisionCumplidaEvent event) {
    String asunto = "¡Misión Cumplida en DonaTrack! 🎉";
    String cuerpo = String.format(
        "¡Felicitaciones! Has completado con éxito la misión '%s'. Ingresá a la plataforma para ver tu nueva insignia.",
        event.nombreMision()
    );
    return new NotificacionCreateRequest(event.donanteId(), asunto, cuerpo);
  }

  public NotificacionCreateRequest crearCategoriaCambio(CategoriaCambioEvent event) {
    String asunto = "¡Subiste de Categoría! 🏆";
    String cuerpo = String.format(
        "¡Tu nivel de compromiso sigue creciendo! Ahora pertenecés a la categoría '%s'. ¡Gracias por tu impacto!",
        event.nombreCategoria()
    );
    return new NotificacionCreateRequest(event.donanteId(), asunto, cuerpo);
  }
}
