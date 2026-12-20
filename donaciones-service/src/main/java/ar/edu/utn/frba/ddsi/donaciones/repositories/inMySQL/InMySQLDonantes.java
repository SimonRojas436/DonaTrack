package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.Donante;
import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.TipoDocumento;
import ar.edu.utn.frba.ddsi.donaciones.repositories.DonantesRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA.JPADonantesRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLDonantes implements DonantesRepository {
  private final JPADonantesRepository jpaRepository;

  public InMySQLDonantes(
      JPADonantesRepository jpaRepository
  ) {
    this.jpaRepository = jpaRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Donante save(Donante donante) {
    return jpaRepository.save(donante);
  }

  @Override
  public void saveAll(List<Donante> donantes) {
    jpaRepository.saveAll(donantes);
  }

  @Override
  public Optional<Donante> findById(String id) {
    return jpaRepository.findByIdAndEliminadoFalse(id);
  }

  @Override
  public Optional<Donante> findByUsuarioId(String usuarioId) {
    return jpaRepository.findByUsuarioIdAndEliminadoFalse(usuarioId);
  }

  @Override
  public List<Donante> findAll() {
    return jpaRepository.findAllByEliminadoFalse();
  }

  @Override
  public Optional<Donante> findByEmail(String email) {
    return jpaRepository.findByEmailAndEliminadoFalse(email);
  }

  @Override
  public List<Donante> findByFechaUltimaInteraccionBefore(LocalDate fechaLimite) {
    return jpaRepository.findByFechaUltimaInteraccionBeforeAndEliminadoFalse(fechaLimite);
  }
}
