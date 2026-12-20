package ar.edu.utn.frba.ddsi.incentivos.repositories.inMemory;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Progreso;
import ar.edu.utn.frba.ddsi.incentivos.repositories.ProgresosRepository;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//@Service
public class InMemoriaProgresos implements ProgresosRepository {
  private final List<Progreso> progresos = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Progreso save(Progreso progreso) {
    if (progreso.getId() == null) {
      // progreso.setId(UUID.randomUUID().toString());
      progresos.add(progreso);
      return progreso;
    }
    deleteById(progreso.getId());
    progresos.add(progreso);
    return progreso;
  }

  @Override
  public void saveAll(List<Progreso> progresos) {
    progresos.forEach(this::save);
  }

  public List<Progreso> findByDonanteId(String id) {
    return progresos.stream()
        .filter(p -> p.getDonante() != null && p.getDonante().getId().equals(id))
        .toList();
  }

  @Override
  public List<Progreso> findByCompletadoTrueAndFechaCompletadoBetween(LocalDateTime inicio, LocalDateTime fin) {
    return progresos.stream()
        .filter(p -> p.isCompletado()
            && p.getFechaHoraCompletado() != null
            && !p.getFechaHoraCompletado().isBefore(inicio)
            && !p.getFechaHoraCompletado().isAfter(fin))
        .toList();
  }

  @Override
  public List<Progreso> findAllByDonanteIdAndCompletadoTrue(String id) {
    if (id == null) { return new ArrayList<>(); }

    return this.progresos.stream()
        .filter(p -> p.getDonante() != null && id.equals(p.getDonante().getId()))
        .filter(Progreso::isCompletado)
        .toList();
  }

  @Override
  public Optional<Progreso> findFirstByDonanteIdAndCompletadoTrueOrderByFechaHoraCompletadoDesc(String id) {
    return Optional.empty();
  }

  @Override
  public void deleteById(String id) {
    progresos.removeIf(d -> d.getId().equals(id));
  }
}
