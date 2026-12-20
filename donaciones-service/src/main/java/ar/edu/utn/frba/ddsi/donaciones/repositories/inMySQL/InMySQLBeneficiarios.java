package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.EntidadBeneficiaria;
import ar.edu.utn.frba.ddsi.donaciones.repositories.BeneficiariosRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA.JPABeneficiariosRepository;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLBeneficiarios implements BeneficiariosRepository {
  private final JPABeneficiariosRepository jpaRepository;

  public InMySQLBeneficiarios(
      JPABeneficiariosRepository jpaRepository
  ) {
    this.jpaRepository = jpaRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public EntidadBeneficiaria save(EntidadBeneficiaria entidadBeneficiaria) {
    return jpaRepository.save(entidadBeneficiaria);
  }

  @Override
  public Optional<EntidadBeneficiaria> findById(String id) {
    return jpaRepository.findByIdAndEliminadaFalse(id);
  }

  @Override
  public Optional<EntidadBeneficiaria> findByUsuarioId(String usuarioId) {
    return jpaRepository.findByUsuarioIdAndEliminadaFalse(usuarioId);
  }

  @Override
  public Optional<EntidadBeneficiaria> findByEmail(String email) {
    return jpaRepository.findByEmailAndEliminadaFalse(email);
  }

  @Override
  public Page<EntidadBeneficiaria> findAll(Pageable pageable) {
    return jpaRepository.findByEliminadaFalse(pageable);
  }
}
