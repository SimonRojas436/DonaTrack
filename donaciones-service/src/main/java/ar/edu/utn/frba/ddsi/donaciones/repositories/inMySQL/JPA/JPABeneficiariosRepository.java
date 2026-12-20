package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.EntidadBeneficiaria;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPABeneficiariosRepository extends JpaRepository<EntidadBeneficiaria, String> {

  Optional<EntidadBeneficiaria> findByIdAndEliminadaFalse(String id);

  Optional<EntidadBeneficiaria> findByUsuarioIdAndEliminadaFalse(String usuarioId);

  Optional<EntidadBeneficiaria> findByEmailAndEliminadaFalse(String email);

  Page<EntidadBeneficiaria> findByEliminadaFalse(Pageable pageable);
}
