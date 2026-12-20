package ar.edu.utn.frba.ddsi.donaciones.repositories.inMemory;

import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.Necesidad;
import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.TipoNecesidad;
import ar.edu.utn.frba.ddsi.donaciones.repositories.NecesidadesRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

//@Service
public class InMemoryNecesidades implements NecesidadesRepository {
  private final List<Necesidad> necesidades = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Necesidad save(Necesidad necesidad) {
    if (necesidad.getId() == null) {
      //necesidad.setId(UUID.randomUUID().toString());
      necesidades.add(necesidad);
      return necesidad;
    }
    quitarDeLaListaPorID(necesidad.getId());
    necesidades.add(necesidad);
    return necesidad;
  }

  @Override
  public List<Necesidad> saveAll(List<Necesidad> necesidades) {
    return List.of();
  }

  @Override
  public Optional<Necesidad> findById(String id) {
    return necesidades.stream()
        .filter(n -> n.getId().equals(id))
        .findFirst();
  }

  @Override
  public List<Necesidad> findAll() {
    return List.copyOf(this.necesidades);
  }

  @Override
  public List<Necesidad> findByTipoNecesidadAndSatisfechaFalseAndEliminadaFalse(TipoNecesidad tipoNecesidad) {
    return List.of();
  }

  @Override
  public List<Necesidad> findByTipoNecesidadAndFueDuplicadoFalseAndEliminadaFalse(TipoNecesidad tipoNecesidad) {
    return List.of();
  }

  @Override
  public List<Necesidad> findBySubcategoriaIdAndSatisfecha(String subcategoriaId, boolean satisfecha) {
    return necesidades.stream()
        .filter(n -> n.getSubcategoria() != null
            && n.getSubcategoria().getId().equals(subcategoriaId)
            && n.isSatisfecha() == satisfecha)
        .toList();
  }

  @Override
  public Page<Necesidad> findByBeneficiarioId(String beneficiarioId, Pageable pageable) {
    List<Necesidad> necesidadesFiltradas = necesidades.stream()
        .filter(n -> n.getEntidadBeneficiaria() != null
            && n.getEntidadBeneficiaria().getId().equals(beneficiarioId))
        .toList();
    int start = (int) pageable.getOffset();
    int end = Math.min((start + pageable.getPageSize()), necesidadesFiltradas.size());
    return new PageImpl<>(
        necesidadesFiltradas.subList(start, end),
        pageable,
        necesidadesFiltradas.size()
    );
  }

  @Override
  public void softDeleteByBeneficiarioId(String beneficiarioId) {

  }

  public void quitarDeLaListaPorID(String id) {
    necesidades.removeIf(n -> n.getId().equals(id));
  }
}
