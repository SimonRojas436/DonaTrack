package ar.edu.utn.frba.ddsi.incentivos.events.publishers;

import ar.edu.utn.frba.ddsi.incentivos.events.dtos.salientes.MisionCumplidaEvent;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Progreso;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class MisionEventPublisher {
  private final ApplicationEventPublisher applicationEventPublisher;

  public MisionEventPublisher(
      ApplicationEventPublisher applicationEventPublisher
  ) {
    this.applicationEventPublisher = applicationEventPublisher;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void publicarMisionCumplida(Progreso progreso) {
    applicationEventPublisher.publishEvent(new MisionCumplidaEvent(
        progreso.getDonante().getId(), progreso.getMision().getNombre(), progreso.getMision().getDescripcion()
    ));
  }
}
