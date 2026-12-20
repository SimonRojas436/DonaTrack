package ar.edu.utn.frba.ddsi.incentivos.repositories;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Progreso;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ProgresosRepository {

  Progreso save(Progreso progreso);

  void saveAll(List<Progreso> progresos);

  List<Progreso> findByDonanteId(String id);

  List<Progreso> findByCompletadoTrueAndFechaCompletadoBetween(LocalDateTime inicio, LocalDateTime fin);

  List<Progreso> findAllByDonanteIdAndCompletadoTrue(String id);

  Optional<Progreso> findFirstByDonanteIdAndCompletadoTrueOrderByFechaHoraCompletadoDesc(String id);

  void deleteById(String id);
}
