package ar.edu.utn.frba.ddsi.donaciones.repositories.inMemory;

import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.CambioEstadoDonacion;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import ar.edu.utn.frba.ddsi.donaciones.repositories.DonacionesSegmentadasRepository;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

//@Service
public class InMemoryDonacionesSegmentadas implements DonacionesSegmentadasRepository {
  private final List<DonacionSegmentada> donaciones = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public DonacionSegmentada save(DonacionSegmentada donacionSegmentada) {
    if (donacionSegmentada.getId() == null) {
      //donacionSegmentada.setId(UUID.randomUUID().toString());
      donaciones.add(donacionSegmentada);
      return donacionSegmentada;
    }
    quitarDeLaListaPorID(donacionSegmentada.getId());
    donaciones.add(donacionSegmentada);
    return donacionSegmentada;
  }

  @Override
  public void saveAll(List<DonacionSegmentada> donacionesSegmentadas) {
    donacionesSegmentadas.forEach(this::save);
  }

  @Override
  public List<DonacionSegmentada> findAll() {
    return List.copyOf(this.donaciones);
  }

  @Override
  public List<DonacionSegmentada> findByEstado(EstadoDonacion estado) {
    return donaciones.stream()
        .filter(d -> d.getEstado() == estado)
        .collect(Collectors.toList());
  }

  @Override
  public Page<DonacionSegmentada> findByEstado(EstadoDonacion estado, Pageable pageable) {
    return null;
  }

  @Override
  public List<DonacionSegmentada> findTop3EntregadasRecientes() {
    return donaciones.stream()
        .filter(d -> d.getEstado() == EstadoDonacion.ENTREGADA)
        .sorted((a, b) -> {
          int cmp = fechaEntrega(b).compareTo(fechaEntrega(a));
          return cmp != 0 ? cmp : b.getFechaHoraCreacion().compareTo(a.getFechaHoraCreacion());
        })
        .limit(3)
        .collect(Collectors.toList());
  }

  private LocalDate fechaEntrega(DonacionSegmentada donacion) {
    return donacion.getCambiosDeEstado().stream()
        .filter(c -> c.getEstado() == EstadoDonacion.ENTREGADA)
        .map(CambioEstadoDonacion::getFecha)
        .max(LocalDate::compareTo)
        .orElse(LocalDate.MIN);
  }

  @Override
  public Page<DonacionSegmentada> findDonacionesSegmentadasEnDepositoVencidas(LocalDate fechaActual, Pageable pageable) {
    return null;
  }

  @Override
  public Page<DonacionSegmentada> findByDonanteYFiltros(String donanteId, EstadoDonacion estado, String categoriaId, String subcategoriaId, Pageable pageable) {
    return null;
  }

  @Override
  public Page<DonacionSegmentada> findAsignadasByBeneficiarioYFiltros(String beneficiarioId, EstadoDonacion estado, String categoriaId, String subcategoriaId, Pageable pageable) {
    return null;
  }

  @Override
  public List<DonacionSegmentada> findVinculadasABeneficiarioYFiltrosBase(String beneficiarioId, String categoriaId, String subcategoriaId) {
    return donaciones.stream()
        .filter(d -> {
          boolean esActual = d.esBeneficiarioActual(beneficiarioId);
          boolean estaEnHistorial = d.getHistorialAsignaciones() != null && d.getHistorialAsignaciones().stream()
              .anyMatch(h -> beneficiarioId != null && beneficiarioId.equals(h.getBeneficiarioId()));
          if (!esActual && !estaEnHistorial) {
            return false;
          }
          if (categoriaId != null && !categoriaId.isBlank()) {
            if (d.getSubcategoria() == null || d.getSubcategoria().getCategoria() == null
                || !categoriaId.equals(d.getSubcategoria().getCategoria().getId())) {
              return false;
            }
          }
          if (subcategoriaId != null && !subcategoriaId.isBlank()) {
            if (d.getSubcategoria() == null || !subcategoriaId.equals(d.getSubcategoria().getId())) {
              return false;
            }
          }
          return true;
        })
        .collect(Collectors.toList());
  }

  @Override
  public List<DonacionSegmentada> findAll(Specification<DonacionSegmentada> specification) {
    return null;
  }

  @Override
  public Optional<DonacionSegmentada> findById(String id) {
    return donaciones.stream()
        .filter(d -> d.getId().equals(id))
        .findFirst();
  }

  public void quitarDeLaListaPorID(String id) {
    donaciones.removeIf(d -> d.getId().equals(id));
  }
}