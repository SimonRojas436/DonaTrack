package ar.edu.utn.frba.ddsi.logistica.repositories.inMemory;

import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.EstadoEntrega;
import ar.edu.utn.frba.ddsi.logistica.repositories.EntregasRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//@Service
public class InMemoryEntregas implements EntregasRepository {
  private final List<Entrega> entregas = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Entrega save(Entrega entrega) {
    if (entrega.getId() == null) {
      // entrega.setId(UUID.randomUUID().toString());
      entregas.add(entrega);
      return entrega;
    }
    entregas.removeIf(e -> e.getId().equals(entrega.getId()));
    entregas.add(entrega);
    return entrega;
  }

  @Override
  public void saveAll(List<Entrega> entregas) {
    entregas.forEach(this::save);
  }

  @Override
  public Optional<Entrega> findById(String id) {
    return entregas.stream()
        .filter(e -> e.getId().equals(id))
        .findFirst();
  }

  @Override
  public List<Entrega> findAll() {
    return this.entregas;
  }

  @Override
  public List<Entrega> findAllById(List<String> ids) {
    return this.entregas.stream()
        .filter(e -> ids.contains(e.getId()))
        .collect(Collectors.toList());
  }

  @Override
  public List<Entrega> findByEstado(EstadoEntrega estado) {
    return entregas.stream()
        .filter(e -> e.getEstadoEntrega() == estado)
        .collect(Collectors.toList());
  }

  @Override
  public List<Entrega> findByDonanteIdAndEstado(String donanteId, EstadoEntrega estado) {
    return List.of();
  }

  @Override
  public List<Entrega> findByBeneficiarioIdAndEstado(String beneficiarioId, EstadoEntrega estado) {
    return List.of();
  }

  @Override
  public Optional<Entrega> findByDonacionId(String donacionId) {
    return Optional.empty();
  }
}
