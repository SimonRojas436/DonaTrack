package ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPADonantesRepository extends JpaRepository<Donante, String> {

  Optional<Donante> findByUsuarioId(String usuarioId);
}
