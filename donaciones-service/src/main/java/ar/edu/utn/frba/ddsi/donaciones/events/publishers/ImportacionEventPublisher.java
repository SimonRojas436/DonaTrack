package ar.edu.utn.frba.ddsi.donaciones.events.publishers;

import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.NuevaImportacionEvent;
import ar.edu.utn.frba.ddsi.donaciones.entities.importaciones.Importacion;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class ImportacionEventPublisher {
  private final ApplicationEventPublisher applicationEventPublisher;

  public ImportacionEventPublisher(
      ApplicationEventPublisher applicationEventPublisher
  ) {
    this.applicationEventPublisher = applicationEventPublisher;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void publicarNuevaImportacion(Importacion importacion) {
    applicationEventPublisher.publishEvent(new NuevaImportacionEvent(importacion.getId()));
  }
}
