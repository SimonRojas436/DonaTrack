package ar.edu.utn.frba.ddsi.incentivos.events.publishers;

import ar.edu.utn.frba.ddsi.incentivos.events.dtos.salientes.CategoriaCambioEvent;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class CategoriaEventPublisher {
  private final ApplicationEventPublisher applicationEventPublisher;

  public CategoriaEventPublisher(
      ApplicationEventPublisher applicationEventPublisher
  ) {
    this.applicationEventPublisher = applicationEventPublisher;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void publicarCategoriaCambio(Donante donante) {
    applicationEventPublisher.publishEvent(new CategoriaCambioEvent(
        donante.getId(), donante.getCategoriaDonante().getId(), donante.getNombre()
    ));
  }
}
