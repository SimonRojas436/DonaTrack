package ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.incentivos.entities.categorias.CategoriaDonante;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface JPACategoriasRepository extends JpaRepository<CategoriaDonante, String> {

  @Query("SELECT c FROM CategoriaDonante c WHERE c.id NOT IN " +
      "(SELECT sub.siguienteCategoria.id FROM CategoriaDonante sub WHERE sub.siguienteCategoria IS NOT NULL)")
  Optional<CategoriaDonante> findInicial();
}
