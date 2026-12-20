package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.donaciones.entities.importaciones.Importacion;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPAImportacionesRepository extends JpaRepository<Importacion, String> {

  List<Importacion> findTop3ByOrderByFechaCreacionDesc();
}
