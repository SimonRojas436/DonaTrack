package ar.edu.utn.frba.ddsi.logistica.repositories.inMongoDB.mongo;

import ar.edu.utn.frba.ddsi.logistica.entities.planificaciones.Planificacion;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoPlanificacionesRepository extends MongoRepository<Planificacion, String> {
}
