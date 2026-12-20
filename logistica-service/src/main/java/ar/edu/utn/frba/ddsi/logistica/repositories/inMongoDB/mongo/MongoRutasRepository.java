package ar.edu.utn.frba.ddsi.logistica.repositories.inMongoDB.mongo;

import ar.edu.utn.frba.ddsi.logistica.entities.rutas.Ruta;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoRutasRepository extends MongoRepository<Ruta, String> {

  List<Ruta> findByCamionId(String camionId);
}
