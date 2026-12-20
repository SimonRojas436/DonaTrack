package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.EstadoAsignacion;
import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.PropuestaAsignacion;
import ar.edu.utn.frba.ddsi.donaciones.repositories.PropuestasAsignacionRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA.JPAPropuestasAsignacionRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLPropuestasAsignacion implements PropuestasAsignacionRepository {
  private final JPAPropuestasAsignacionRepository jpaRepository;

  public InMySQLPropuestasAsignacion(JPAPropuestasAsignacionRepository jpaRepository) {
    this.jpaRepository = jpaRepository;
  }

  @Override
  public PropuestaAsignacion save(PropuestaAsignacion propuesta) {
    return jpaRepository.save(propuesta);
  }

  @Override
  public void saveAll(List<PropuestaAsignacion> listaPropuestas) {
    jpaRepository.saveAll(listaPropuestas);
  }

  @Override
  public Optional<PropuestaAsignacion> findById(String id) {
    return jpaRepository.findById(id);
  }

  @Override
  public List<PropuestaAsignacion> findAll() {
    return jpaRepository.findAll();
  }

  @Override
  public Page<PropuestaAsignacion> findAll(Pageable pageable) {
    return jpaRepository.findAll(pageable);
  }

  @Override
  public List<PropuestaAsignacion> findByEstado(EstadoAsignacion estado) {
    return jpaRepository.findByEstado(estado);
  }

  @Override
  public Page<PropuestaAsignacion> findByEstado(EstadoAsignacion estado, Pageable pageable) {
    return jpaRepository.findByEstado(estado, pageable);
  }
}
