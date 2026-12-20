package ar.edu.utn.frba.ddsi.logistica.repositories;

import ar.edu.utn.frba.ddsi.logistica.entities.rutas.Ruta;
import java.util.List;
import java.util.Optional;

public interface RutasRepository {

  Ruta save(Ruta ruta);

  void saveAll(List<Ruta> rutas);

  Optional<Ruta> findById(String id);

  List<Ruta> findAll();

  List<Ruta> findByCamionId(String camionId);
}
