package ar.edu.utn.frba.ddsi.logistica.repositories;

import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.EstadoEntrega;
import java.util.List;
import java.util.Optional;

public interface EntregasRepository {

  Entrega save(Entrega entrega);

  void saveAll(List<Entrega> entregas);

  Optional<Entrega> findById(String entregaId);

  List<Entrega> findAll();

  List<Entrega> findAllById(List<String> ids);

  List<Entrega> findByEstado(EstadoEntrega estado);

  List<Entrega> findByDonanteIdAndEstado(String donanteId, EstadoEntrega estado);

  List<Entrega> findByBeneficiarioIdAndEstado(String beneficiarioId, EstadoEntrega estado);

  Optional<Entrega> findByDonacionId(String donacionId);
}
