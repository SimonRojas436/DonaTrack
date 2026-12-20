package ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Insignia;
import ar.edu.utn.frba.ddsi.incentivos.repositories.InsigniasRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL.JPA.JPAInsigniasRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLInsignias implements InsigniasRepository {
  private final JPAInsigniasRepository jpaInsigniasRepository;

  public InMySQLInsignias(
      JPAInsigniasRepository jpaInsigniasRepository
  ) {
    this.jpaInsigniasRepository = jpaInsigniasRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Insignia save(Insignia insignia) {
    return jpaInsigniasRepository.save(insignia);
  }

  @Override
  public Optional<Insignia> findById(String id) {
    return jpaInsigniasRepository.findById(id);
  }

  @Override
  public List<Insignia> findAll() {
    return jpaInsigniasRepository.findAll();
  }

  @Override
  public void deleteById(String id) {
    jpaInsigniasRepository.deleteById(id);
  }
}
