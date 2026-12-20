package ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Mision;
import ar.edu.utn.frba.ddsi.incentivos.repositories.MisionesRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL.JPA.JPAMisionesRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLMisiones implements MisionesRepository {
  private final JPAMisionesRepository jpaMisionesRepository;

  public InMySQLMisiones(
      JPAMisionesRepository jpaMisionesRepository
  ) {
    this.jpaMisionesRepository = jpaMisionesRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Mision save(Mision mision) {
    return jpaMisionesRepository.save(mision);
  }

  @Override
  public Optional<Mision> findById(String id) {
    return jpaMisionesRepository.findById(id);
  }

  @Override
  public List<Mision> findAll() {
    return jpaMisionesRepository.findAll();
  }

  @Override
  public List<Mision> findAllById(List<String> ids) {
    return jpaMisionesRepository.findAllById(ids);
  }

  @Override
  public void deleteById(String id) {
    jpaMisionesRepository.deleteById(id);
  }
}
