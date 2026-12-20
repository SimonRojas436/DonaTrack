package ar.edu.utn.frba.ddsi.logistica.repositories;

import ar.edu.utn.frba.ddsi.logistica.entities.planificaciones.Planificacion;
import java.util.List;
import java.util.Optional;

public interface PlanificacionRepository {

  Planificacion save(Planificacion planificacion);

  Optional<Planificacion> findById(String id);

  List<Planificacion> findAll();
}
