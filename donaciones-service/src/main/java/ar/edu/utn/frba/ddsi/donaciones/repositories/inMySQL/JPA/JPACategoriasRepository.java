package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Categoria;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPACategoriasRepository extends JpaRepository<Categoria, String> {

  Optional<Categoria> findByIdAndEliminadaFalse(String id);

  List<Categoria> findAllByEliminadaFalse();
}
