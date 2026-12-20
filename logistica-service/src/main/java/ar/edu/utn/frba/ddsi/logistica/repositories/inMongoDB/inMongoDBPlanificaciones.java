package ar.edu.utn.frba.ddsi.logistica.repositories.inMongoDB;

import ar.edu.utn.frba.ddsi.logistica.entities.planificaciones.Planificacion;
import ar.edu.utn.frba.ddsi.logistica.repositories.PlanificacionRepository;
import ar.edu.utn.frba.ddsi.logistica.repositories.inMongoDB.mongo.MongoPlanificacionesRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class inMongoDBPlanificaciones implements PlanificacionRepository {
  private final MongoPlanificacionesRepository mongoRepository;

  public inMongoDBPlanificaciones(
      MongoPlanificacionesRepository mongoRepository
  ) {
    this.mongoRepository = mongoRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Planificacion save(Planificacion planificacion) {
    return mongoRepository.save(planificacion);
  }

  @Override
  public Optional<Planificacion> findById(String id) {
    return mongoRepository.findById(id);
  }

  @Override
  public List<Planificacion> findAll() {
    return mongoRepository.findAll();
  }
}
