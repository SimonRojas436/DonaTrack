package ar.edu.utn.frba.ddsi.incentivos.repositories;

import ar.edu.utn.frba.ddsi.incentivos.entities.categorias.CategoriaDonante;
import java.util.List;
import java.util.Optional;

public interface CategoriasRepository {

  CategoriaDonante save(CategoriaDonante c);

  Optional<CategoriaDonante> findById(String id);

  Optional<CategoriaDonante> findInicial();

  List<CategoriaDonante> findAll();

  void deleteById(String id);
}
