package ar.edu.utn.frba.ddsi.frontend.adapters.notificacionesServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.notificaciones.NotificacionPageDTO;

public interface NotificacionesAdapter {

  NotificacionPageDTO obtenerNotificacionesNoLeidasPorDestinatario(int page, int size);

  void marcarNotificacionComoLeida(String notificacionId);
}
