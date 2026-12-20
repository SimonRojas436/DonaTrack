package ar.edu.utn.frba.ddsi.donaciones.repositories;

import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionTotal;
import java.util.List;
import java.util.Optional;

public interface DonacionesTotalesRepository {

  DonacionTotal save(DonacionTotal donacionTotal);

  Optional<DonacionTotal> findById(String id);

  List<DonacionTotal> findAll();
}
