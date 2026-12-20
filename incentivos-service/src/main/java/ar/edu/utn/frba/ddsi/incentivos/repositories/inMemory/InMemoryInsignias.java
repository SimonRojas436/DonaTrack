package ar.edu.utn.frba.ddsi.incentivos.repositories.inMemory;

import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Insignia;
import ar.edu.utn.frba.ddsi.incentivos.repositories.InsigniasRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//@Service
public class InMemoryInsignias implements InsigniasRepository {
  private final List<Insignia> insignias = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Insignia save(Insignia insignia) {
    if (insignia.getId() == null) {
      // insignia.setId(UUID.randomUUID().toString());
      insignias.add(insignia);
      return insignia;
    }
    deleteById(insignia.getId());
    insignias.add(insignia);
    return insignia;
  }

  @Override
  public Optional<Insignia> findById(String id) {
    return insignias.stream()
        .filter(insignia -> insignia.getId().equals(id))
        .findFirst();
  }

  @Override
  public List<Insignia> findAll() {
    return this.insignias;
  }

  @Override
  public void deleteById(String id) {
    insignias.removeIf(d -> d.getId().equals(id));
  }
}
