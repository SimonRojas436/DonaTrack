package ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Mision;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPAMisionesRepository extends JpaRepository<Mision, String> {
}
