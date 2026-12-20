package ar.edu.utn.frba.ddsi.logistica.repositories.inMemory;

import ar.edu.utn.frba.ddsi.logistica.entities.planificaciones.Planificacion;
import ar.edu.utn.frba.ddsi.logistica.repositories.PlanificacionRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//@Service
public class InMemoryPlanificacion implements PlanificacionRepository {
  private final List<Planificacion> planificaciones = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Planificacion save(Planificacion planificacion) {
    if (planificacion.getId() == null) {
      // planificacion.setId(UUID.randomUUID().toString());
      planificaciones.add(planificacion);
      return planificacion;
    }
    planificaciones.removeIf(p -> p.getId().equals(planificacion.getId()));
    planificaciones.add(planificacion);
    return planificacion;
  }

  @Override
  public Optional<Planificacion> findById(String id) {
    return planificaciones.stream()
        .filter(p -> p.getId().equals(id))
        .findFirst();
  }

  @Override
  public List<Planificacion> findAll() {
    return this.planificaciones;
  }
}
