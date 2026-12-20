package ar.edu.utn.frba.ddsi.notificaciones.services;

import ar.edu.utn.frba.ddsi.notificaciones.dtos.destinatarios.DestinatarioCreateRequest;
import ar.edu.utn.frba.ddsi.notificaciones.dtos.destinatarios.DestinatarioResponse;
import ar.edu.utn.frba.ddsi.notificaciones.dtos.notificaciones.NotificacionResponse;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.BeneficiarioCreadoEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.CredencialesGeneradasEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.DonanteCreadoEvent;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DestinatariosService {

  DestinatarioResponse crearDestinatario(DestinatarioCreateRequest req);

  void crearDestinatario(DonanteCreadoEvent event);

  void crearDestinatario(CredencialesGeneradasEvent event);

  void crearDestinatario(BeneficiarioCreadoEvent event);

  Page<NotificacionResponse> obtenerNotificacionesNoLeidasPorUsuarioId(String usuarioId, Pageable pageable);

  List<DestinatarioResponse> obtenerDestinatarios();

  void eliminarDestinatarioPorId(String id);

  void eliminarMedioContactoPorId(String destinatarioId, String medioContactoId);
}
