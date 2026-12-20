package ar.edu.utn.frba.ddsi.logistica.repositories.inMemory;

import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import ar.edu.utn.frba.ddsi.logistica.repositories.CamionesRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

//@Service
public class InMemoryCamiones implements CamionesRepository {
  private final List<Camion> camiones = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Camion save(Camion camion) {
    if (camion.getId() == null) {
      // camion.setId(UUID.randomUUID().toString());
      camiones.add(camion);
      return camion;
    }
    camiones.removeIf(c -> c.getId().equals(camion.getId()));
    camiones.add(camion);
    return camion;
  }

  @Override
  public void saveAll(List<Camion> camiones) {
    camiones.forEach(this::save);
  }

  @Override
  public Optional<Camion> findById(String id) {
    return camiones.stream()
        .filter(c -> c.getId().equals(id) && !c.isEliminado())
        .findFirst();
  }

  @Override
  public List<Camion> findAll() {
    return this.camiones.stream()
        .filter(n -> !n.isEliminado())
        .collect(Collectors.toList());
  }

  @Override
  public Page<Camion> findAll(Pageable pageable) {
    return null;
  }

  @Override
  public Optional<Camion> findByPatente(String placa) {
    return camiones.stream()
        .filter(c -> c.getPatente().equalsIgnoreCase(placa) && !c.isEliminado())
        .findFirst();
  }

  @Override
  public List<Camion> findAllById(List<String> ids) {
    return this.camiones.stream()
        .filter(c -> ids.contains(c.getId()) && !c.isEliminado())
        .collect(Collectors.toList());
  }

  @Override
  public List<Camion> findByDisponible(boolean disponible) {
    return this.camiones.stream()
        .filter(c -> c.isDisponible() == disponible && !c.isEliminado())
        .collect(Collectors.toList());
  }

  @Override
  public long countTotal() {
    return 0;
  }

  @Override
  public long countByDisponible(boolean disponible) {
    return 0;
  }
}
