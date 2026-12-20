package ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import ar.edu.utn.frba.ddsi.incentivos.repositories.DonantesRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL.JPA.JPADonantesRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLDonantes implements DonantesRepository {
  private final JPADonantesRepository jpaDonantesRepository;

  public InMySQLDonantes(
      JPADonantesRepository jpaDonantesRepository
  ) {
    this.jpaDonantesRepository = jpaDonantesRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Donante save(Donante donante) {
    return jpaDonantesRepository.save(donante);
  }

  @Override
  public Optional<Donante> findById(String id) {
    return jpaDonantesRepository.findById(id);
  }

  @Override
  public Optional<Donante> findByUsuarioId(String usuarioId) {
    return jpaDonantesRepository.findByUsuarioId(usuarioId);
  }

  @Override
  public List<Donante> findAll() {
    return jpaDonantesRepository.findAll();
  }

  @Override
  public void deleteById(String id) {
    jpaDonantesRepository.deleteById(id);
  }
}
