package ar.edu.utn.frba.ddsi.incentivos.entities.rankings;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Mision;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class GeneradorRankingMensual {
  private int topSize = 3;

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public RankingMensual obtenerRanking(Map<Donante, List<Mision>> misionesDelMesPorDonante, YearMonth periodo) {
    List<Map.Entry<Donante, List<Mision>>> topDonantesOrdenado = misionesDelMesPorDonante.entrySet().stream()
        .filter(entry -> !entry.getValue().isEmpty())
        .sorted((e1, e2) -> Integer.compare(e2.getValue().size(), e1.getValue().size()))
        .limit(topSize)
        .toList();

    List<DonanteRanking> posiciones = new ArrayList<>();
    for (int i = 0; i < topDonantesOrdenado.size(); i++) {
      Map.Entry<Donante, List<Mision>> donanteTop = topDonantesOrdenado.get(i);

      Donante donante = donanteTop.getKey();
      int cantidadMisiones = donanteTop.getValue().size();
      int puesto = i + 1;

      posiciones.add(new DonanteRanking(donante, cantidadMisiones, puesto));
    }

    return new RankingMensual(periodo, posiciones);
  }
}
