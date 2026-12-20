package ar.edu.utn.frba.ddsi.logistica.repositories.inMemory;

import ar.edu.utn.frba.ddsi.logistica.entities.rutas.Ruta;
import ar.edu.utn.frba.ddsi.logistica.repositories.RutasRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

//@Service
public class InMemoryRutas implements RutasRepository {
  private final List<Ruta> rutas = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Ruta save(Ruta ruta) {
    if (ruta.getId() == null) {
      ruta.setId(UUID.randomUUID().toString());
      rutas.add(ruta);
      return ruta;
    }
    rutas.removeIf(r -> r.getId().equals(ruta.getId()));
    rutas.add(ruta);
    return ruta;
  }

  @Override
  public void saveAll(List<Ruta> rutas) {
    rutas.forEach(this::save);
  }

  @Override
  public Optional<Ruta> findById(String id) {
    return rutas.stream()
        .filter(r -> r.getId().equals(id))
        .findFirst();
  }

  @Override
  public List<Ruta> findAll() {
    return this.rutas;
  }

  @Override
  public List<Ruta> findByCamionId(String camionId) {
    return rutas.stream()
        .filter(r -> r.getCamion() != null && r.getCamion().getId().equals(camionId))
        .toList();
  }
}
