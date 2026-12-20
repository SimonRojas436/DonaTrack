package ar.edu.utn.frba.ddsi.donaciones.repositories.inMemory;

import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionTotal;
import ar.edu.utn.frba.ddsi.donaciones.repositories.DonacionesTotalesRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//@Service
public class InMemoryDonacionesTotales implements DonacionesTotalesRepository {
  private final List<DonacionTotal> donaciones = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public DonacionTotal save(DonacionTotal donacionTotal) {
    if (donacionTotal.getId() == null) {
      //donacionTotal.setId(UUID.randomUUID().toString());
      donaciones.add(donacionTotal);
      return donacionTotal;
    }
    quitarDeLaListaPorID(donacionTotal.getId());
    donaciones.add(donacionTotal);
    return donacionTotal;
  }

  @Override
  public Optional<DonacionTotal> findById(String id) {
    return donaciones.stream()
        .filter(d ->  d.getId().equals(id) )
        .findFirst();
  }

  @Override
  public List<DonacionTotal> findAll() {
    return this.donaciones;
  }

  public void quitarDeLaListaPorID(String id) {
    donaciones.removeIf(d -> d.getId().equals(id));
  }

}