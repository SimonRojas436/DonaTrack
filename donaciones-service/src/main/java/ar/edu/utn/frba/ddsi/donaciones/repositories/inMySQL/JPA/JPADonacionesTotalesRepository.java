package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionTotal;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface JPADonacionesTotalesRepository extends JpaRepository<DonacionTotal, String> {
}
