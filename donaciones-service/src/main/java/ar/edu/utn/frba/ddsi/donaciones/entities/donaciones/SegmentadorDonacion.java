package ar.edu.utn.frba.ddsi.donaciones.entities.donaciones;

import ar.edu.utn.frba.ddsi.donaciones.entities.bienes.Bien;
import ar.edu.utn.frba.ddsi.donaciones.entities.bienes.EstadoBien;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Subcategoria;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class SegmentadorDonacion {

  public List<DonacionSegmentada> segmentar(DonacionTotal donacionTotal, List<Bien> bienes) {
    if (donacionTotal == null) { throw new IllegalArgumentException("La donación total a segmentar no puede ser nula"); }
    if (bienes == null) { throw new IllegalArgumentException("La lista de bienes a segmentar no puede ser nula"); }

    Map<ClaveSegmentacion, List<Bien>> bienesAgrupados = bienes.stream()
        .collect(Collectors.groupingBy(ClaveSegmentacion::new));

    return bienesAgrupados.entrySet().stream()
        .map(entry ->
            new DonacionSegmentada(donacionTotal, entry.getKey().subcategoria(), entry.getValue()))
        .toList();
  }

  private record ClaveSegmentacion(Subcategoria subcategoria, LocalDate fechaVencimiento, EstadoBien estadoBien) {
    ClaveSegmentacion(Bien bien) {
      this(bien.getSubcategoria(), bien.getFechaVencimiento(), bien.getEstado());
    }
  }
}
