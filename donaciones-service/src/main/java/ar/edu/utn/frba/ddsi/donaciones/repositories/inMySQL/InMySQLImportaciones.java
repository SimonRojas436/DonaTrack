package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.donaciones.entities.importaciones.Importacion;
import ar.edu.utn.frba.ddsi.donaciones.repositories.ImportacionesRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA.JPAImportacionesRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLImportaciones implements ImportacionesRepository {
  private final JPAImportacionesRepository jpaRepository;

  public InMySQLImportaciones(
      JPAImportacionesRepository jpaRepository
  ) {
    this.jpaRepository = jpaRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Importacion save(Importacion entidadBeneficiaria) {
    return jpaRepository.save(entidadBeneficiaria);
  }

  @Override
  public Optional<Importacion> findById(String id) {
    return jpaRepository.findById(id);
  }

  @Override
  public List<Importacion> findTop3ByOrderByFechaCreacionDesc() {
    return jpaRepository.findTop3ByOrderByFechaCreacionDesc();
  }
}
