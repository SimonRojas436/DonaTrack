package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.Necesidad;
import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.TipoNecesidad;
import ar.edu.utn.frba.ddsi.donaciones.repositories.NecesidadesRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA.JPANecesidadesRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLNecesidades implements NecesidadesRepository {
  private final JPANecesidadesRepository jpaRepository;

  public InMySQLNecesidades(
      JPANecesidadesRepository jpaRepository
  ) {
    this.jpaRepository = jpaRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Necesidad save(Necesidad necesidad) {
    return jpaRepository.save(necesidad);
  }

  @Override
  public List<Necesidad> saveAll(List<Necesidad> necesidades) {
    return jpaRepository.saveAll(necesidades);
  }

  @Override
  public Optional<Necesidad> findById(String id) {
    return jpaRepository.findByIdAndEliminadaFalse(id);
  }

  @Override
  public List<Necesidad> findAll() {
    return jpaRepository.findAllByEliminadaFalseOrderByFechaCreacionDescSatisfechaAsc();
  }

  @Override
  public List<Necesidad> findByTipoNecesidadAndSatisfechaFalseAndEliminadaFalse(TipoNecesidad tipoNecesidad) {
    return jpaRepository.findByTipoNecesidadAndSatisfechaFalseAndEliminadaFalse(tipoNecesidad);
  }

  @Override
  public List<Necesidad> findByTipoNecesidadAndFueDuplicadoFalseAndEliminadaFalse(TipoNecesidad tipoNecesidad) {
    return jpaRepository.findByTipoNecesidadAndFueDuplicadoFalseAndEliminadaFalse(tipoNecesidad);
  }

  @Override
  public List<Necesidad> findBySubcategoriaIdAndSatisfecha(String subcategoriaId, boolean satisfecha) {
    return jpaRepository.findBySubcategoriaIdAndSatisfechaAndEliminadaFalse(subcategoriaId, satisfecha);
  }

  @Override
  public Page<Necesidad> findByBeneficiarioId(String beneficiarioId, Pageable pageable) {
    return jpaRepository.findByEntidadBeneficiariaIdAndEliminadaFalseOrderByFechaCreacionDescSatisfechaAsc(beneficiarioId, pageable);
  }

  @Override
  public void softDeleteByBeneficiarioId(String beneficiarioId) {
    jpaRepository.softDeleteByBeneficiarioId(beneficiarioId);
  }
}
