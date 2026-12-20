package ar.edu.utn.frba.ddsi.donaciones.repositories.inMemory;

import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.EstadoAsignacion;
import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.PropuestaAsignacion;
import ar.edu.utn.frba.ddsi.donaciones.repositories.PropuestasAsignacionRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

//@Service
public class InMemoryPropuestasAsignacion implements PropuestasAsignacionRepository {
  private final List<PropuestaAsignacion> propuestas = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public PropuestaAsignacion save(PropuestaAsignacion propuesta) {
    if(propuesta.getId() == null) {
      //propuesta.setId(UUID.randomUUID().toString());
      propuestas.add(propuesta);
      return propuesta;
    }
    // deleteById(propuesta.getId());
    propuestas.add(propuesta);
    return propuesta;
  }

  @Override
  public void saveAll(List<PropuestaAsignacion> listaPropuestas) {
    listaPropuestas.forEach(this::save);
  }

  @Override
  public Optional<PropuestaAsignacion> findById(String id) {
    return propuestas.stream()
        .filter(s -> s.getId().equals(id))
        .findFirst();
  }

  @Override
  public List<PropuestaAsignacion> findAll() {
    return List.copyOf(this.propuestas);
  }

  @Override
  public Page<PropuestaAsignacion> findAll(Pageable pageable) {
    return null;
  }

  @Override
  public List<PropuestaAsignacion> findByEstado(EstadoAsignacion estado) {
    return propuestas.stream()
        .filter(p -> p.getEstado() == estado)
        .collect(Collectors.toList());
  }

  @Override
  public Page<PropuestaAsignacion> findByEstado(EstadoAsignacion estado, Pageable pageable) {
    return null;
  }
}
