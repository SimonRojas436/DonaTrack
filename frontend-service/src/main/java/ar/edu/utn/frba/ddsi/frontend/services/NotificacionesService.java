package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.notificacionesServiceAdapters.NotificacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.notificaciones.NotificacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.notificaciones.NotificacionPageDTO;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class NotificacionesService {
  private final NotificacionesAdapter notificacionesAdapter;

  public NotificacionesService(
      NotificacionesAdapter notificacionesAdapter
  ) {
    this.notificacionesAdapter = notificacionesAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public List<NotificacionDTO> obtenerNotificacionesNoLeidasPorDestinatario(int limite) {
    NotificacionPageDTO pageDTO = notificacionesAdapter.obtenerNotificacionesNoLeidasPorDestinatario(0, limite);
    return (pageDTO != null && pageDTO.content() != null) ? pageDTO.content() : List.of();
  }

  public void marcarNotificacionComoLeida(String notificacionId) {
    notificacionesAdapter.marcarNotificacionComoLeida(notificacionId);
  }
}
