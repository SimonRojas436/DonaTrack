package ar.edu.utn.frba.ddsi.donaciones.repositories;

import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.EstadoAsignacion;
import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.PropuestaAsignacion;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PropuestasAsignacionRepository {

  PropuestaAsignacion save(PropuestaAsignacion propuesta);

  void saveAll(List<PropuestaAsignacion> listaPropuestas);

  Optional<PropuestaAsignacion> findById(String id);

  List<PropuestaAsignacion> findAll();

  Page<PropuestaAsignacion> findAll(Pageable pageable);

  List<PropuestaAsignacion> findByEstado(EstadoAsignacion estado);

  Page<PropuestaAsignacion> findByEstado(EstadoAsignacion estado, Pageable pageable);
}