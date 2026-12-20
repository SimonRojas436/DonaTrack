package ar.edu.utn.frba.ddsi.donaciones.events.listeners;

import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.NuevaImportacionEvent;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.donaciones.services.ImportacionesService;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RabbitListener(queues = "${tpa.donaciones.queues.importaciones}")
public class ImportacionesEventListener {
  private final ImportacionesService importacionesService;

  public ImportacionesEventListener(
      ImportacionesService importacionesService
  ) {
    this.importacionesService = importacionesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @RabbitHandler
  public void procesarNuevaImportacion(NuevaImportacionEvent event) {
    System.out.println("📨 Mensaje recibido en RabbitMQ - Importación ID: " + event.importacionId());
    try {
      System.out.println("🔄 Iniciando procesamiento de importación: " + event.importacionId());
      importacionesService.procesarArchivo(event.importacionId());
      System.out.println("✅ Importación procesada exitosamente: " + event.importacionId());
    } catch (ResourceNotFoundException e) {
      System.err.println("⚠️ Importación no encontrada en BD (mensaje antiguo), ignorando: " + event.importacionId());
    } catch (Exception e) {
      System.err.println("❌ ERROR PROCESANDO LA IMPORTACIÓN: " + event.importacionId());
      e.printStackTrace();
    }
  }
}
