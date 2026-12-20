package ar.edu.utn.frba.ddsi.donaciones.events.publishers;

import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.BeneficiarioCreadoEvent;
import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.EntidadBeneficiaria;
import java.util.List;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class BeneficiarioEventPublisher {
  private final ApplicationEventPublisher applicationEventPublisher;

  public BeneficiarioEventPublisher(
      ApplicationEventPublisher applicationEventPublisher
  ) {
    this.applicationEventPublisher = applicationEventPublisher;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void publicarBeneficiarioCreado(EntidadBeneficiaria entidadBeneficiaria, String telefono, List<String> correosRepresentantes) {
    applicationEventPublisher.publishEvent(
        new BeneficiarioCreadoEvent(
            entidadBeneficiaria.getId(),
            entidadBeneficiaria.getUsuarioId(),
            entidadBeneficiaria.getRazonSocial(),
            entidadBeneficiaria.getDireccion(),
            telefono,
            entidadBeneficiaria.getEmail(),
            correosRepresentantes
        )
    );
  }
}
