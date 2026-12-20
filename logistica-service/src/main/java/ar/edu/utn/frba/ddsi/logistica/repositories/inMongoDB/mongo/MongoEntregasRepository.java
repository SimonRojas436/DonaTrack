package ar.edu.utn.frba.ddsi.logistica.repositories.inMongoDB.mongo;

import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.EstadoEntrega;
import java.util.List;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoEntregasRepository extends MongoRepository<Entrega, String> {

  List<Entrega> findByEstadoEntrega(EstadoEntrega estadoEntrega);

  List<Entrega> findByDonanteIdAndEstadoEntrega(String donanteId, EstadoEntrega estadoEntrega);

  List<Entrega> findByDestinoBeneficiarioIdAndEstadoEntrega(String beneficiarioId, EstadoEntrega estadoEntrega);

  List<Entrega> findByDonacionId(String donacionId);
}
