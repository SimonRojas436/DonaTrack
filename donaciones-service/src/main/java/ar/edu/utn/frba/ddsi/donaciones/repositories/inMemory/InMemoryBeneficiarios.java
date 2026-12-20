package ar.edu.utn.frba.ddsi.donaciones.repositories.inMemory;

import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.EntidadBeneficiaria;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import ar.edu.utn.frba.ddsi.donaciones.repositories.BeneficiariosRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

//@Service
public class InMemoryBeneficiarios implements BeneficiariosRepository {
  private final List<EntidadBeneficiaria> beneficiarios = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public EntidadBeneficiaria save(EntidadBeneficiaria entidadBeneficiaria) {
    if (entidadBeneficiaria.getId() == null) {
      //entidadBeneficiaria.setId(UUID.randomUUID().toString());
      beneficiarios.add(entidadBeneficiaria);
      return entidadBeneficiaria;
    }
    quitarDeLaListaPorID(entidadBeneficiaria.getId());
    beneficiarios.add(entidadBeneficiaria);
    return entidadBeneficiaria;
  }

  @Override
  public Optional<EntidadBeneficiaria> findById(String id) {
    return beneficiarios.stream()
            .filter(d -> !d.isEliminada() && d.getId().equals(id))
            .findFirst();
  }

  @Override
  public Optional<EntidadBeneficiaria> findByUsuarioId(String usuarioId) {
    return Optional.empty();
  }

  @Override
  public Optional<EntidadBeneficiaria> findByEmail(String email) {
    return beneficiarios.stream()
        .filter(b -> !b.isEliminada() && b.getEmail() != null && b.getEmail().equalsIgnoreCase(email))
        .findFirst();
  }

  @Override
  public Page<EntidadBeneficiaria> findAll(Pageable pageable) {
    return null;
  }

  public void quitarDeLaListaPorID(String id) {
    beneficiarios.removeIf(d -> d.getId().equals(id));
  }
}
