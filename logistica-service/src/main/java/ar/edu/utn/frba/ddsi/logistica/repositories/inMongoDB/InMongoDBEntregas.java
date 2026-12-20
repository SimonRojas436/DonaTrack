package ar.edu.utn.frba.ddsi.logistica.repositories.inMongoDB;

import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.EstadoEntrega;
import ar.edu.utn.frba.ddsi.logistica.repositories.EntregasRepository;
import ar.edu.utn.frba.ddsi.logistica.repositories.inMongoDB.mongo.MongoEntregasRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMongoDBEntregas implements EntregasRepository {
  private final MongoEntregasRepository mongoRepository;

  public InMongoDBEntregas(
      MongoEntregasRepository mongoRepository
  ) {
    this.mongoRepository = mongoRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Entrega save(Entrega entrega) {
    return mongoRepository.save(entrega);
  }

  @Override
  public void saveAll(List<Entrega> entregas) {
    mongoRepository.saveAll(entregas);
  }

  @Override
  public Optional<Entrega> findById(String entregaId) {
    return mongoRepository.findById(entregaId);
  }

  @Override
  public List<Entrega> findAll() {
    return mongoRepository.findAll();
  }

  @Override
  public List<Entrega> findAllById(List<String> ids) {
    return mongoRepository.findAllById(ids);
  }

  @Override
  public List<Entrega> findByEstado(EstadoEntrega estado) {
    return mongoRepository.findByEstadoEntrega(estado);
  }

  @Override
  public List<Entrega> findByDonanteIdAndEstado(String donanteId, EstadoEntrega estado) {
    return mongoRepository.findByDonanteIdAndEstadoEntrega(donanteId, estado);
  }

  @Override
  public List<Entrega> findByBeneficiarioIdAndEstado(String beneficiarioId, EstadoEntrega estado) {
    return mongoRepository.findByDestinoBeneficiarioIdAndEstadoEntrega(beneficiarioId, estado);
  }

  @Override
  public Optional<Entrega> findByDonacionId(String donacionId) {
    List<Entrega> entregas = mongoRepository.findByDonacionId(donacionId);
    return entregas.stream()
        .max((e1, e2) -> e1.getFechaCreacion().compareTo(e2.getFechaCreacion()));
  }
}
