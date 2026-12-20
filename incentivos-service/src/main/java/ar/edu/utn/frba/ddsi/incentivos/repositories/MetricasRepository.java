package ar.edu.utn.frba.ddsi.incentivos.repositories;

import ar.edu.utn.frba.ddsi.incentivos.entities.metricas.Metricas;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

public interface MetricasRepository {

  Metricas save(Metricas metricas);

  void saveAll(List<Metricas> metricas);

  Optional<Metricas> findById(String id);

  List<Metricas> findByDonanteId(String donanteId);

  Optional<Metricas> findByDonanteIdAndPeriodo(String donanteId, YearMonth periodo);

  List<Metricas> findAll();

  void deleteById(String id);
}
