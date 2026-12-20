package ar.edu.utn.frba.ddsi.notificaciones.repository.inMySQL;

import ar.edu.utn.frba.ddsi.notificaciones.entities.notificaciones.Notificacion;
import ar.edu.utn.frba.ddsi.notificaciones.repository.NotificacionesRepository;
import ar.edu.utn.frba.ddsi.notificaciones.repository.inMySQL.JPA.JPANotificacionesRepository;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLNotificaciones implements NotificacionesRepository {
  private final JPANotificacionesRepository jpaRepository;

  public InMySQLNotificaciones(
      JPANotificacionesRepository jpaRepository
  ) {
    this.jpaRepository = jpaRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Notificacion save(Notificacion notificacion) {
    return jpaRepository.save(notificacion);
  }

  @Override
  public Optional<Notificacion> findById(String id) {
    return jpaRepository.findById(id);
  }

  @Override
  public Page<Notificacion> findByDestinatarioIdAndLeidaFalse(String destinatarioId, Pageable pageable) {
    return jpaRepository.findByDestinatarioIdAndLeidaFalseOrderByFechaEmisionDesc(destinatarioId, pageable);
  }
}
