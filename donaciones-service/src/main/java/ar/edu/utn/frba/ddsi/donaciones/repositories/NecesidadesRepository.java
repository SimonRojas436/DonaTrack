package ar.edu.utn.frba.ddsi.donaciones.repositories;

import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.Necesidad;
import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.TipoNecesidad;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface NecesidadesRepository {

  Necesidad save(Necesidad necesidad);

  List<Necesidad> saveAll(List<Necesidad> necesidades);

  Optional<Necesidad> findById(String id);

  List<Necesidad> findAll();

  List<Necesidad> findByTipoNecesidadAndSatisfechaFalseAndEliminadaFalse(TipoNecesidad tipoNecesidad);

  List<Necesidad> findByTipoNecesidadAndFueDuplicadoFalseAndEliminadaFalse(TipoNecesidad tipoNecesidad);

  List<Necesidad> findBySubcategoriaIdAndSatisfecha(String subcategoriaId, boolean satisfecha);

  Page<Necesidad> findByBeneficiarioId(String beneficiarioId, Pageable pageable);

  void softDeleteByBeneficiarioId(String beneficiarioId);
}
