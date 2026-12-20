package ar.edu.utn.frba.ddsi.frontend.adapters.notificacionesServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.notificacionesServiceAdapters.NotificacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.notificaciones.NotificacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.notificaciones.NotificacionPageDTO;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mock")
public class MockNotificaciones implements NotificacionesAdapter {
  private final List<NotificacionDTO> mockNotificaciones = List.of(
      new NotificacionDTO(
          "n1", "d1", "EMAIL", "usuario@utn.edu.ar",
          "Donación asignada", "Tu donación #123 fue asignada a Comedor Escobar",
          true, null, 1, "2026-10-03T20:39:00", "2026-10-03T20:39:00"
      ),
      new NotificacionDTO(
          "n2", "d1", "WHATSAPP", "+541155555555",
          "¡Misión cumplida!", "Completaste la misión 'Donante Solidario'",
          true, null, 1, "2026-10-02T22:39:00", "2026-10-02T22:39:00"
      ),
      new NotificacionDTO(
          "n2", "d1", "WHATSAPP", "+541155555555",
          "¡Misión cumplida!", "Completaste la misión 'Donante Solidario'",
          true, null, 1, "2026-10-02T22:39:00", "2026-10-02T22:39:00"
      ),
      new NotificacionDTO(
          "n3", "b1", "EMAIL", "usuario@utn.edu.ar",
          "¡Subiste de categoría!", "Ahora sos 'Donante Plata'",
          true, null, 1, "2026-09-30T22:39:00", "2026-09-30T22:39:00"
      ),
      new NotificacionDTO(
          "n3", "b2", "EMAIL", "usuario@utn.edu.ar",
          "¡Subiste de nivel!", "Ahora sos 'Donante Mas Grande'",
          true, null, 1, "2026-09-30T22:39:00", "2026-09-30T22:39:00"
      )
  );

  @Override
  public NotificacionPageDTO obtenerNotificacionesNoLeidasPorDestinatario(int page, int size) {
    // En Sesiones Mixtas, el backend filtra por el usuario del token
    // Aquí retornamos las notificaciones del destinatario "d1" como ejemplo
    return new NotificacionPageDTO(
        mockNotificaciones.stream().filter(n -> n.destinatarioId().equals("d1")).toList(),
        page,
        size,
        mockNotificaciones.size(),
        1,
        true,
        true
    );
  }

  @Override
  public void marcarNotificacionComoLeida(String notificacionId) {
    System.out.println("🔔 Notificación marcada como leída (Mock): ID = " + notificacionId);
  }
}
