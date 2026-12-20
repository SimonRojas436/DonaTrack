package ar.edu.utn.frba.ddsi.autenticacion.events.publishers;

import ar.edu.utn.frba.ddsi.autenticacion.entities.Usuario;
import ar.edu.utn.frba.ddsi.autenticacion.events.dtos.salientes.CredencialesGeneradasEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class UsuarioEventPublisher {
  private final ApplicationEventPublisher applicationEventPublisher;

  public UsuarioEventPublisher(
      ApplicationEventPublisher applicationEventPublisher
  ) {
    this.applicationEventPublisher = applicationEventPublisher;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void publicarCredencialesGeneradas(Usuario usuario, String donanteId, String nombre, String telefono, String passwordTemporal) {
    applicationEventPublisher.publishEvent(
        new CredencialesGeneradasEvent(
            donanteId,
            usuario.getId(),
            nombre,
            usuario.getEmail(),
            telefono,
            passwordTemporal
        )
    );
  }
}
