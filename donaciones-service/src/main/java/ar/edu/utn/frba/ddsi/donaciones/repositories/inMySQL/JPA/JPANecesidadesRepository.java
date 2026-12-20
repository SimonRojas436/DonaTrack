package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.Necesidad;
import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.TipoNecesidad;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface JPANecesidadesRepository extends JpaRepository<Necesidad, String> {

  Optional<Necesidad> findByIdAndEliminadaFalse(String id);

  List<Necesidad> findAllByEliminadaFalseOrderByFechaCreacionDescSatisfechaAsc();

  List<Necesidad> findByTipoNecesidadAndSatisfechaFalseAndEliminadaFalse(TipoNecesidad tipoNecesidad);

  List<Necesidad> findByTipoNecesidadAndFueDuplicadoFalseAndEliminadaFalse(TipoNecesidad tipoNecesidad);

  List<Necesidad> findBySubcategoriaIdAndSatisfechaAndEliminadaFalse(String subcategoriaId, boolean satisfecha);

  Page<Necesidad> findByEntidadBeneficiariaIdAndEliminadaFalseOrderByFechaCreacionDescSatisfechaAsc(String beneficiarioId, Pageable pageable);

  @Modifying
  @Query("UPDATE Necesidad n SET n.eliminada = true WHERE n.entidadBeneficiaria.id = :beneficiarioId AND n.eliminada = false")
  void softDeleteByBeneficiarioId(@Param("usuarioId") String beneficiarioId);
}
