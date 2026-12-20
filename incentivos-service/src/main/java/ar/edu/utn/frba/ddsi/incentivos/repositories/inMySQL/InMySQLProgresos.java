package ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Progreso;
import ar.edu.utn.frba.ddsi.incentivos.repositories.ProgresosRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL.JPA.JPAProgresosRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLProgresos implements ProgresosRepository {
  private final JPAProgresosRepository jpaProgresosRepository;

  public InMySQLProgresos(
      JPAProgresosRepository jpaProgresosRepository
  ) {
    this.jpaProgresosRepository = jpaProgresosRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Progreso save(Progreso progreso) {
    return jpaProgresosRepository.save(progreso);
  }

  @Override
  public void saveAll(List<Progreso> progresos) {
    jpaProgresosRepository.saveAll(progresos);
  }

  @Override
  public List<Progreso> findByDonanteId(String id) {
    return jpaProgresosRepository.findByDonanteId(id);
  }

  @Override
  public List<Progreso> findByCompletadoTrueAndFechaCompletadoBetween(LocalDateTime inicio, LocalDateTime fin) {
    return jpaProgresosRepository.findByCompletadoTrueAndFechaHoraCompletadoBetween(inicio, fin);
  }

  @Override
  public List<Progreso> findAllByDonanteIdAndCompletadoTrue(String id) {
    return jpaProgresosRepository.findByDonanteIdAndCompletadoTrue(id);
  }

  @Override
  public Optional<Progreso> findFirstByDonanteIdAndCompletadoTrueOrderByFechaHoraCompletadoDesc(String id) {
    return jpaProgresosRepository.findFirstByDonanteIdAndCompletadoTrueOrderByFechaHoraCompletadoDesc(id);
  }

  @Override
  public void deleteById(String id) {
    jpaProgresosRepository.deleteById(id);
  }
}
