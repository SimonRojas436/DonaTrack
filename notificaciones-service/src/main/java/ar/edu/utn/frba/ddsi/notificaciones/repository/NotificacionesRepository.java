package ar.edu.utn.frba.ddsi.notificaciones.repository;

import ar.edu.utn.frba.ddsi.notificaciones.entities.notificaciones.Notificacion;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface NotificacionesRepository {

  Notificacion save(Notificacion entidadBeneficiaria);

  Optional<Notificacion> findById(String id);

  Page<Notificacion> findByDestinatarioIdAndLeidaFalse(String destinatarioId, Pageable pageable);
}
