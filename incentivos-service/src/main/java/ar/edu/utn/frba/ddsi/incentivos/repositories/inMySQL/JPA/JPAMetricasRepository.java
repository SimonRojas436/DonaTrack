package ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.incentivos.entities.metricas.Metricas;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPAMetricasRepository extends JpaRepository<Metricas, String> {

  List<Metricas> findByDonanteId(String donanteId);

  Optional<Metricas> findByDonanteIdAndPeriodo(String donanteId, YearMonth periodo);
}
