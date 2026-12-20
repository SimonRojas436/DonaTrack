package ar.edu.utn.frba.ddsi.notificaciones.repository.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.notificaciones.entities.notificaciones.Notificacion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPANotificacionesRepository extends JpaRepository<Notificacion, String> {

  Page<Notificacion> findByDestinatarioIdAndLeidaFalseOrderByFechaEmisionDesc(String destinatarioId, Pageable pageable);
}
