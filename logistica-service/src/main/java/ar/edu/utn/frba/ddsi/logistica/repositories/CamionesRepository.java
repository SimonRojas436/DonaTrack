package ar.edu.utn.frba.ddsi.logistica.repositories;

import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface CamionesRepository {

  Camion save(Camion camion);

  void saveAll(List<Camion> camiones);

  Optional<Camion> findById(String camionId);

  Optional<Camion> findByPatente(String placa);

  List<Camion> findAll();

  Page<Camion> findAll(Pageable pageable);

  List<Camion> findAllById(List<String> ids);

  List<Camion> findByDisponible(boolean disponible);

  long countTotal();

  long countByDisponible(boolean disponible);
}
