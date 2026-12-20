package ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.Donacion;
import ar.edu.utn.frba.ddsi.incentivos.repositories.DonacionesRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL.JPA.JPADonacionesRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLDonaciones implements DonacionesRepository {
  private final JPADonacionesRepository jpaDonacionesRepository;

  public InMySQLDonaciones(
      JPADonacionesRepository jpaDonacionesRepository
  ) {
    this.jpaDonacionesRepository = jpaDonacionesRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Donacion save(Donacion donacion) {
    return jpaDonacionesRepository.save(donacion);
  }

  @Override
  public Optional<Donacion> findById(String id) {
    return jpaDonacionesRepository.findById(id);
  }

  @Override
  public List<Donacion> findAll() {
    return jpaDonacionesRepository.findAll();
  }

  @Override
  public List<Donacion> findByDonanteId(String donanteId) {
    return jpaDonacionesRepository.findByDonanteId(donanteId);
  }

  @Override
  public void deleteById(String id) {
    jpaDonacionesRepository.deleteById(id);
  }
}
