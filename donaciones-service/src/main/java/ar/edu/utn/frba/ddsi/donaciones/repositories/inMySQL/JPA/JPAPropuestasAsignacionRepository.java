package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.EstadoAsignacion;
import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.PropuestaAsignacion;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface JPAPropuestasAsignacionRepository extends JpaRepository<PropuestaAsignacion, String> {

  List<PropuestaAsignacion> findByEstado(EstadoAsignacion estado);

  Page<PropuestaAsignacion> findByEstado(EstadoAsignacion estado, Pageable pageable);
}
