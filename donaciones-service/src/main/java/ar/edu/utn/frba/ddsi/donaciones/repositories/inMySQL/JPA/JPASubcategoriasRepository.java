package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Subcategoria;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface JPASubcategoriasRepository extends JpaRepository<Subcategoria, String> {

  Optional<Subcategoria> findByIdAndEliminadaFalse(String id);

  List<Subcategoria> findAllByEliminadaFalse();

  @Modifying
  @Query("UPDATE Subcategoria s SET s.eliminada = true WHERE s.categoria.id = :categoriaId AND s.eliminada = false")
  void softDeleteByCategoriaId(@Param("categoriaId") String categoriaId);
}
