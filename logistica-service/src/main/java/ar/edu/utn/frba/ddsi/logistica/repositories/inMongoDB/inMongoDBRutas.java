package ar.edu.utn.frba.ddsi.logistica.repositories.inMongoDB;

import ar.edu.utn.frba.ddsi.logistica.entities.rutas.Ruta;
import ar.edu.utn.frba.ddsi.logistica.repositories.RutasRepository;
import ar.edu.utn.frba.ddsi.logistica.repositories.inMongoDB.mongo.MongoRutasRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class inMongoDBRutas implements RutasRepository {
  private final MongoRutasRepository mongoRepository;

  public inMongoDBRutas(
      MongoRutasRepository mongoRepository
  ) {
    this.mongoRepository = mongoRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Ruta save(Ruta ruta) {
    return mongoRepository.save(ruta);
  }

  @Override
  public void saveAll(List<Ruta> rutas) {
    mongoRepository.saveAll(rutas);
  }

  @Override
  public Optional<Ruta> findById(String id) {
    return mongoRepository.findById(id);
  }

  @Override
  public List<Ruta> findAll() {
    return mongoRepository.findAll();
  }

  @Override
  public List<Ruta> findByCamionId(String camionId) {
    return mongoRepository.findByCamionId(camionId);
  }
}
