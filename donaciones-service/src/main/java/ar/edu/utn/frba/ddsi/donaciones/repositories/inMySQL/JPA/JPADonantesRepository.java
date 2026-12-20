package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.Donante;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPADonantesRepository extends JpaRepository<Donante, String> {

  Optional<Donante> findByIdAndEliminadoFalse(String id);

  Optional<Donante> findByUsuarioIdAndEliminadoFalse(String usuarioId);

  List<Donante> findAllByEliminadoFalse();

  Optional<Donante> findByEmailAndEliminadoFalse(String email);

  List<Donante> findByFechaUltimaInteraccionBeforeAndEliminadoFalse(LocalDate fechaLimite);
}
