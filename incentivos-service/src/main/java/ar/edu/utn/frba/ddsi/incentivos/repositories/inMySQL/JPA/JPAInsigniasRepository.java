package ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Insignia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPAInsigniasRepository extends JpaRepository<Insignia, String> {
}
