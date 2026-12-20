package ar.edu.utn.frba.ddsi.incentivos.repositories.inMemory;

import ar.edu.utn.frba.ddsi.incentivos.entities.metricas.Metricas;
import ar.edu.utn.frba.ddsi.incentivos.repositories.MetricasRepository;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//@Service
public class InMemoryMetricas implements MetricasRepository {
  private final List<Metricas> metricasList = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Metricas save(Metricas metricas) {
    if (metricas.getId() == null) {
      // metricas.setId(UUID.randomUUID().toString());
      metricasList.add(metricas);
      return metricas;
    }
    deleteById(metricas.getId());
    metricasList.add(metricas);
    return metricas;
  }

  @Override
  public void saveAll(List<Metricas> metricas) {
    metricas.forEach(this::save);
  }

  @Override
  public Optional<Metricas> findById(String id) {
    return metricasList.stream()
        .filter(donante -> donante.getId().equals(id))
        .findFirst();
  }

  @Override
  public List<Metricas> findByDonanteId(String donanteId) {
    return this.metricasList.stream()
        .filter(m -> m.getDonante() != null && m.getDonante().getId().equals(donanteId))
        .toList();
  }

  @Override
  public Optional<Metricas> findByDonanteIdAndPeriodo(String donanteId, YearMonth periodo) {
    return this.metricasList.stream()
        .filter(m -> m.getDonante() != null
            && m.getDonante().getId().equals(donanteId)
            && m.getPeriodo() != null
            && m.getPeriodo().equals(periodo))
        .findFirst();
  }

  @Override
  public List<Metricas> findAll() {
    return List.copyOf(this.metricasList);
  }

  @Override
  public void deleteById(String id) {
    metricasList.removeIf(d -> d.getId().equals(id));
  }
}
