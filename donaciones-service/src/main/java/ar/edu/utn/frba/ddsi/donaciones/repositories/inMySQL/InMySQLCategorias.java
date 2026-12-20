package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Categoria;
import ar.edu.utn.frba.ddsi.donaciones.repositories.CategoriasRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA.JPACategoriasRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLCategorias implements CategoriasRepository {
  private final JPACategoriasRepository jpaRepository;

  public InMySQLCategorias(
      JPACategoriasRepository jpaRepository
  ) {
    this.jpaRepository = jpaRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Categoria save(Categoria categoria) {
    return jpaRepository.save(categoria);
  }

  @Override
  public Optional<Categoria> findById(String id) {
    return jpaRepository.findByIdAndEliminadaFalse(id);
  }

  @Override
  public List<Categoria> findAll() {
    return jpaRepository.findAllByEliminadaFalse();
  }
}
