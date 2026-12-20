package ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.incentivos.entities.categorias.CategoriaDonante;
import ar.edu.utn.frba.ddsi.incentivos.repositories.CategoriasRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL.JPA.JPACategoriasRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLCategorias implements CategoriasRepository {
  private final JPACategoriasRepository jpaCategoriasRepository;

  public InMySQLCategorias(
      JPACategoriasRepository jpaCategoriasRepository
  ) {
    this.jpaCategoriasRepository = jpaCategoriasRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public CategoriaDonante save(CategoriaDonante categoriaDonante) {
    return jpaCategoriasRepository.save(categoriaDonante);
  }

  @Override
  public Optional<CategoriaDonante> findById(String id) {
    return jpaCategoriasRepository.findById(id);
  }

  @Override
  public Optional<CategoriaDonante> findInicial() {
    return jpaCategoriasRepository.findInicial();
  }

  @Override
  public List<CategoriaDonante> findAll() {
    return jpaCategoriasRepository.findAll();
  }

  @Override
  public void deleteById(String id) {
    jpaCategoriasRepository.deleteById(id);
  }
}
