package ar.edu.utn.frba.ddsi.logistica.repositories.inMongoDB.mongo;

import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoCamionesRepository extends MongoRepository<Camion, String> {

  Optional<Camion> findByIdAndEliminadoFalse(String id);

  Optional<Camion> findByPatenteAndEliminadoFalse(String patente);

  List<Camion> findAllByEliminadoFalse();

  Page<Camion> findAllByEliminadoFalse(Pageable pageable);

  List<Camion> findAllByDisponibleAndEliminadoFalse(boolean disponible);

  long countByEliminadoFalse();

  long countByDisponibleAndEliminadoFalse(boolean disponible);
}
