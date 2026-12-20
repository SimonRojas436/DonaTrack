package ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.incentivos.entities.rankings.RankingMensual;
import java.time.YearMonth;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPARankingMensualRepository extends JpaRepository<RankingMensual, String> {

  Optional<RankingMensual> findByPeriodo(YearMonth periodo);

  Page<RankingMensual> findAllByOrderByPeriodoDesc(Pageable pageable);

  Optional<RankingMensual> findFirstByOrderByPeriodoDesc();
}
