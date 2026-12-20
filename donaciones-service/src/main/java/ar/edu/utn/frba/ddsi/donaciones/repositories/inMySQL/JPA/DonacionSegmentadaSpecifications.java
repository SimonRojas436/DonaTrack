package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.donaciones.dtos.graphql.DonacionFilterInput;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import jakarta.persistence.criteria.Predicate;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;

public final class DonacionSegmentadaSpecifications {
  private DonacionSegmentadaSpecifications() {}

  public static Specification<DonacionSegmentada> conFiltros(DonacionFilterInput filter) {
    return (root, query, cb) -> {
      if (filter == null) {
        return cb.conjunction();
      }

      List<Predicate> predicates = new ArrayList<>();

      EstadoDonacion estado = parseEstado(filter.estado());
      LocalDate fechaDesde = parseFecha(filter.fechaDesde(), "fechaDesde");
      LocalDate fechaHasta = parseFecha(filter.fechaHasta(), "fechaHasta");

      if (estado != null) {
        predicates.add(cb.equal(root.get("estado"), estado));
      }
      if (filter.categoriaId() != null && !filter.categoriaId().isBlank()) {
        predicates.add(cb.equal(root.get("subcategoria").get("categoria").get("id"), filter.categoriaId()));
      }
      if (filter.subcategoriaId() != null && !filter.subcategoriaId().isBlank()) {
        predicates.add(cb.equal(root.get("subcategoria").get("id"), filter.subcategoriaId()));
      }
      if (filter.donanteId() != null && !filter.donanteId().isBlank()) {
        predicates.add(cb.equal(root.get("donacionTotal").get("donante").get("id"), filter.donanteId()));
      }
      if (filter.beneficiarioId() != null && !filter.beneficiarioId().isBlank()) {
        predicates.add(cb.equal(root.get("necesidadSatisfecha").get("entidadBeneficiaria").get("id"), filter.beneficiarioId()));
      }
      if (fechaDesde != null) {
        predicates.add(cb.greaterThanOrEqualTo(root.get("fechaHoraCreacion"), fechaDesde.atStartOfDay()));
      }
      if (fechaHasta != null) {
        predicates.add(cb.lessThan(root.get("fechaHoraCreacion"), fechaHasta.plusDays(1).atStartOfDay()));
      }

      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }

  private static EstadoDonacion parseEstado(String estado) {
    if (estado == null || estado.isBlank()) {
      return null;
    }
    try {
      return EstadoDonacion.valueOf(estado.trim().toUpperCase());
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Estado de donación inválido: " + estado);
    }
  }

  private static LocalDate parseFecha(String fecha, String campo) {
    if (fecha == null || fecha.isBlank()) {
      return null;
    }
    try {
      return LocalDate.parse(fecha.trim());
    } catch (DateTimeParseException e) {
      throw new IllegalArgumentException("Fecha inválida en " + campo + ": " + fecha + " (formato esperado AAAA-MM-DD)");
    }
  }
}
