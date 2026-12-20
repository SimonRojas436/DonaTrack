package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionTotal;
import ar.edu.utn.frba.ddsi.donaciones.repositories.DonacionesTotalesRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA.JPADonacionesTotalesRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLDonacionesTotales implements DonacionesTotalesRepository {
  private final JPADonacionesTotalesRepository jpaRepository;

  public InMySQLDonacionesTotales(
      JPADonacionesTotalesRepository jpaRepository
  ) {
    this.jpaRepository = jpaRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public DonacionTotal save(DonacionTotal donacionTotal) {
    return jpaRepository.save(donacionTotal);
  }

  @Override
  public Optional<DonacionTotal> findById(String id) {
    return jpaRepository.findById(id);
  }

  @Override
  public List<DonacionTotal> findAll() {
    return jpaRepository.findAll();
  }
}
