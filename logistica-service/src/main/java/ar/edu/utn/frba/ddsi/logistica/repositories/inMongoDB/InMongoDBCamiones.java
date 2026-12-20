package ar.edu.utn.frba.ddsi.logistica.repositories.inMongoDB;

import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import ar.edu.utn.frba.ddsi.logistica.repositories.CamionesRepository;
import ar.edu.utn.frba.ddsi.logistica.repositories.inMongoDB.mongo.MongoCamionesRepository;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Repository;

@Repository
public class InMongoDBCamiones implements CamionesRepository {
  private final MongoCamionesRepository mongoRepository;

  public InMongoDBCamiones(
      MongoCamionesRepository mongoRepository
  ) {
    this.mongoRepository = mongoRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/
  
  @Override
  public Camion save(Camion camion) {
    return mongoRepository.save(camion);
  }

  @Override
  public void saveAll(List<Camion> camiones) {
    mongoRepository.saveAll(camiones);
  }

  @Override
  public Optional<Camion> findById(String camionId) {
    return mongoRepository.findByIdAndEliminadoFalse(camionId);
  }

  @Override
  public Optional<Camion> findByPatente(String patente) {
    return mongoRepository.findByPatenteAndEliminadoFalse(patente);
  }

  @Override
  public List<Camion> findAll() {
    return mongoRepository.findAllByEliminadoFalse();
  }

  @Override
  public Page<Camion> findAll(Pageable pageable) {
    return mongoRepository.findAllByEliminadoFalse(pageable);
  }

  @Override
  public List<Camion> findAllById(List<String> ids) {
    return mongoRepository.findAllById(ids).stream()
        .filter(c -> !c.isEliminado())
        .toList();
  }

  @Override
  public List<Camion> findByDisponible(boolean disponible) {
    return mongoRepository.findAllByDisponibleAndEliminadoFalse(disponible);
  }

  @Override
  public long countTotal() {
    return mongoRepository.countByEliminadoFalse();
  }

  @Override
  public long countByDisponible(boolean disponible) {
    return mongoRepository.countByDisponibleAndEliminadoFalse(disponible);
  }
}
