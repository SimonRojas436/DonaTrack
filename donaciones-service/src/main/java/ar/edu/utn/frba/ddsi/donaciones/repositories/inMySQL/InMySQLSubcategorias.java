package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Categoria;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Subcategoria;
import ar.edu.utn.frba.ddsi.donaciones.repositories.SubcategoriasRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA.JPASubcategoriasRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLSubcategorias implements SubcategoriasRepository {
  private final JPASubcategoriasRepository jpaRepository;

  public InMySQLSubcategorias(
      JPASubcategoriasRepository jpaRepository
  ) {
    this.jpaRepository = jpaRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Subcategoria save(Subcategoria subcategoria) {
    return jpaRepository.save(subcategoria);
  }

  @Override
  public Optional<Subcategoria> findById(String id) {
    return jpaRepository.findByIdAndEliminadaFalse(id);
  }

  @Override
  public List<Subcategoria> findAll() {
    return jpaRepository.findAllByEliminadaFalse();
  }

  @Override
  public void softDeleteByCategoriaId(String id) {
    jpaRepository.softDeleteByCategoriaId(id);
  }
}
