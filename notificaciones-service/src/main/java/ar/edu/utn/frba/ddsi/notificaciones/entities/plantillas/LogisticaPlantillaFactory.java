package ar.edu.utn.frba.ddsi.notificaciones.entities.plantillas;

import ar.edu.utn.frba.ddsi.notificaciones.dtos.notificaciones.NotificacionCreateRequest;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.EntregaExitosaEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.EntregaFallidaEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.EntregaTrasladoEvent;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class LogisticaPlantillaFactory {
  private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public List<NotificacionCreateRequest> crearEntregaTraslado(EntregaTrasladoEvent event) {
    String asunto = "🚚 ¡Tu entrega está en camino!";
    String cuerpo = String.format("""
        El chofer ha iniciado la ruta de entrega.
        
        Podés seguir el recorrido en tiempo real mediante el siguiente mapa interactivo:
        %s""", event.urlMapa());

    return List.of(
        new NotificacionCreateRequest(event.donanteId(), asunto, cuerpo),
        new NotificacionCreateRequest(event.beneficiarioId(), asunto, cuerpo)
    );
  }

  public List<NotificacionCreateRequest> crearEntregaExitosa(EntregaExitosaEvent event) {
    String asunto = "Confirmación de Entrega Exitosa";
    String comprobante = String.format("""
        --- COMPROBANTE DE ENTREGA ---
          • Fecha y Hora: %s
          • Vehículo Responsable: %s
        ------------------------------""",
        event.fechaHora().format(DATE_FORMATTER),
        event.camionPatente()
    );

    String cuerpoDonante = String.format("""
        ¡Hola!
        
        Nos alegra informarte que la entidad beneficiaria confirmó la recepción de tus bienes.
        
        %s""", comprobante);

    String cuerpoBeneficiario = String.format("""
        ¡Hola!
        
        Registramos la recepción satisfactoria de los bienes asignados a tu entidad.
        
        %s""", comprobante);

    return List.of(
        new NotificacionCreateRequest(event.donanteId(), asunto, cuerpoDonante),
        new NotificacionCreateRequest(event.beneficiarioId(), asunto, cuerpoBeneficiario)
    );
  }

  public List<NotificacionCreateRequest> crearEntregaFallida(EntregaFallidaEvent event) {
    String asunto = "⚠️ Novedad sobre el estado de la entrega";
    String cuerpo = String.format("""
        Informamos que la entrega de la donación #%s no pudo concretarse.
        
        Motivo registrado: %s
        
        El estado ha sido actualizado para evaluar una eventual replanificación.""",
        event.donacionId(),
        event.motivo()
    );

    return List.of(
        new NotificacionCreateRequest(event.donanteId(), asunto, cuerpo),
        new NotificacionCreateRequest(event.beneficiarioId(), asunto, cuerpo)
        // new NotificacionCreateRequest(ADMIN_RECIPIENT_ID, asunto, cuerpo)
    );
  }
}
