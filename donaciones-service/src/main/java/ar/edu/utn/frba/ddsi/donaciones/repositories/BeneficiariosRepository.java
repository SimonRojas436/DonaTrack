package ar.edu.utn.frba.ddsi.donaciones.repositories;

import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.EntidadBeneficiaria;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BeneficiariosRepository {

  EntidadBeneficiaria save(EntidadBeneficiaria entidadBeneficiaria);

  Optional<EntidadBeneficiaria> findById(String id);

  Optional<EntidadBeneficiaria> findByUsuarioId(String usuarioId);

  Optional<EntidadBeneficiaria> findByEmail(String email);

  Page<EntidadBeneficiaria> findAll(Pageable pageable);
}
