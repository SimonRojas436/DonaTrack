package ar.edu.utn.frba.ddsi.donaciones.entities.asignadores;

import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.NecesidadSugerida;
import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.PropuestaAsignacion;
import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.Necesidad;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class AsignadorDonaciones {
  private List<AlgoritmoAsignacion> algoritmosAsignacion;

  public AsignadorDonaciones(
      List<AlgoritmoAsignacion> algoritmosAsignacion
  ) {
    this.algoritmosAsignacion = algoritmosAsignacion;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public PropuestaAsignacion ejecutarMatchmaking(DonacionSegmentada donacionSegmentada, List<Necesidad> necesidades) {
    List<List<NecesidadSugerida>> necesidadesSugeridasPorAlgoritmo = algoritmosAsignacion.stream()
        .map(a -> obtenerTop10(a, donacionSegmentada, necesidades))
        .toList();

    Map<String, List<NecesidadSugerida>> necesidadesSugeridasPorId = necesidadesSugeridasPorAlgoritmo.stream()
        .flatMap(List::stream)
        .collect(Collectors.groupingBy(ns -> ns.getNecesidad().getId()));

    List<NecesidadSugerida> interseccion = necesidadesSugeridasPorId.values().stream()
        .filter(necesidadSugeridas -> necesidadSugeridas.size() == algoritmosAsignacion.size())
        .map(necesidadSugeridas -> {
          Necesidad necesidad = necesidadSugeridas.getFirst().getNecesidad();
          double scoreTotal = necesidadSugeridas.stream().mapToDouble(NecesidadSugerida::getScore).sum();

          return new NecesidadSugerida(necesidad, TipoAlgoritmoAsignacion.INTERSECCION, scoreTotal);
        })
        .toList();

    List<NecesidadSugerida> necesidadSugeridasFinales = interseccion.isEmpty()
        ? necesidadesSugeridasPorAlgoritmo.stream().flatMap(List::stream).toList()
        : interseccion;

    return new PropuestaAsignacion(donacionSegmentada, necesidadSugeridasFinales);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  private List<NecesidadSugerida> obtenerTop10(
      AlgoritmoAsignacion algoritmoAsignacion,
      DonacionSegmentada donacionSegmentada,
      List<Necesidad> necesidades
  ) {
    return necesidades.stream()
        .map(n -> new NecesidadSugerida(
            n,
            algoritmoAsignacion.getTipo(),
            algoritmoAsignacion.calcularScore(donacionSegmentada, n))
        )
        .sorted(Comparator.comparingDouble(NecesidadSugerida::getScore).reversed())
        .limit(10)
        .toList();
  }
}