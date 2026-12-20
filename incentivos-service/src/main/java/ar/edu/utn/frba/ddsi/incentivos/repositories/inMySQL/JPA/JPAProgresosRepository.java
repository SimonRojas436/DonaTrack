package ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Progreso;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPAProgresosRepository extends JpaRepository<Progreso, String> {

  List<Progreso> findByDonanteId(String donanteId);

  List<Progreso> findByCompletadoTrueAndFechaHoraCompletadoBetween(LocalDateTime inicio, LocalDateTime fin);

  List<Progreso> findByDonanteIdAndCompletadoTrue(String donanteId);

  Optional<Progreso> findFirstByDonanteIdAndCompletadoTrueOrderByFechaHoraCompletadoDesc(String donanteId);
}
