package ar.edu.utn.frba.ddsi.frontend.adapters.notificacionesServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.notificacionesServiceAdapters.CatalogosNotificacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.catalogos.CatalogoDTO;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mock")
public class MockCatalogosNotificaciones implements CatalogosNotificacionesAdapter {

  @Override
  public List<CatalogoDTO> obtenerMediosContacto() {
    return List.of(
        new CatalogoDTO("EMAIL", "Correo electrónico"),
        new CatalogoDTO("SMS", "sms"),
        new CatalogoDTO("WHATSAPP", "Whatsapp")
    );
  }
}
