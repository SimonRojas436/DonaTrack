package ar.edu.utn.frba.ddsi.donaciones.events.publishers;

import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonanteCreadoEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonanteImportadoEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonanteInactivoEvent;
import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.Donante;
import java.util.List;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class DonanteEventPublisher {
  private final ApplicationEventPublisher applicationEventPublisher;

  public DonanteEventPublisher(
      ApplicationEventPublisher applicationEventPublisher
  ) {
    this.applicationEventPublisher = applicationEventPublisher;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void publicarDonanteCreado(Donante donante, String telefono, String tipoMedioContactoPredeterminado, List<String> correosRepresentantes) {
    applicationEventPublisher.publishEvent(
        new DonanteCreadoEvent(
            donante.getId(),
            donante.getUsuarioId(),
            donante.getTipoPersona(),
            donante.getNombre(),
            donante.getEmail(),
            telefono,
            tipoMedioContactoPredeterminado,
            correosRepresentantes
        )
    );
  }

  public void publicarDonanteImportado(Donante donante, String telefono) {
    applicationEventPublisher.publishEvent(
        new DonanteImportadoEvent(
            donante.getId(),
            donante.getTipoPersona(),
            donante.getTipoDocumento(),
            donante.getDocumento(),
            donante.getNombre(),
            donante.getEmail(),
            telefono
        )
    );
  }

  public void publicarDonanteInactivo(Donante donante) {
    applicationEventPublisher.publishEvent(new DonanteInactivoEvent(donante.getId(), donante.getNombre()));
  }
}
