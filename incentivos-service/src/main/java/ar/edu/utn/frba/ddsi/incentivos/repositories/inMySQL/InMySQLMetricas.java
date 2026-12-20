package ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.incentivos.entities.metricas.Metricas;
import ar.edu.utn.frba.ddsi.incentivos.repositories.MetricasRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL.JPA.JPAMetricasRepository;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLMetricas implements MetricasRepository {
  private final JPAMetricasRepository jpaMetricasRepository;

  public InMySQLMetricas(
      JPAMetricasRepository jpaMetricasRepository
  ) {
    this.jpaMetricasRepository = jpaMetricasRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Metricas save(Metricas metricas) {
    return jpaMetricasRepository.save(metricas);
  }

  @Override
  public void saveAll(List<Metricas> metricas) {
    jpaMetricasRepository.saveAll(metricas);
  }

  @Override
  public Optional<Metricas> findById(String id) {
    return jpaMetricasRepository.findById(id);
  }

  @Override
  public List<Metricas> findByDonanteId(String donanteId) {
    return jpaMetricasRepository.findByDonanteId(donanteId);
  }

  @Override
  public Optional<Metricas> findByDonanteIdAndPeriodo(String donanteId, YearMonth periodo) {
    return jpaMetricasRepository.findByDonanteIdAndPeriodo(donanteId, periodo);
  }

  @Override
  public List<Metricas> findAll() {
    return jpaMetricasRepository.findAll();
  }

  @Override
  public void deleteById(String id) {
    jpaMetricasRepository.deleteById(id);
  }
}
