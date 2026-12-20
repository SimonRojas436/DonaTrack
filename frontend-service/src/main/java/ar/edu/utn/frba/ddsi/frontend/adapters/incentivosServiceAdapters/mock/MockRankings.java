package ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.RankingsAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.rankings.DonanteRankingDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.rankings.RankingDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.rankings.RankingPageDTO;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mock")
public class MockRankings implements RankingsAdapter {
  private final List<RankingDTO> mockRankings = List.of(
      new RankingDTO(
          "r1",
          "Septiembre 2026",
          List.of(
              new DonanteRankingDTO("d1", "Simón Rojas", 48, 1),
              new DonanteRankingDTO("d2", "María González", 40, 2),
              new DonanteRankingDTO("d3", "Carlos López", 35, 3),
              new DonanteRankingDTO("d4", "Ana Martínez", 28, 4),
              new DonanteRankingDTO("d5", "Diego Torres", 22, 5)
          )
      ),
      new RankingDTO(
          "r2",
          "Agosto 2026",
          List.of(
              new DonanteRankingDTO("d2", "María González", 45, 1),
              new DonanteRankingDTO("d1", "Simón Rojas", 39, 2),
              new DonanteRankingDTO("d3", "Carlos López", 32, 3),
              new DonanteRankingDTO("d6", "Laura Fernández", 25, 4)
          )
      ),
      new RankingDTO(
          "r3",
          "Julio 2026",
          List.of(
              new DonanteRankingDTO("d4", "Ana Martínez", 52, 1),
              new DonanteRankingDTO("d1", "Simón Rojas", 41, 2),
              new DonanteRankingDTO("d5", "Diego Torres", 35, 3)
          )
      ),
      new RankingDTO(
          "r4",
          "Junio 2026",
          List.of(
              new DonanteRankingDTO("d6", "Laura Fernández", 48, 1),
              new DonanteRankingDTO("d5", "Diego Torres", 39, 2),
              new DonanteRankingDTO("d4", "Ana Martínez", 33, 3)
          )
      )
  );

  @Override
  public RankingDTO obtenerRankingActual() {
    // Retorna el ranking más reciente (primer elemento)
    return mockRankings.getFirst();
  }

  @Override
  public RankingDTO obtenerRankingPorPeriodo(String periodo) {
    return mockRankings.stream()
        .filter(r -> r.periodo().equalsIgnoreCase(periodo))
        .findFirst()
        .orElse(mockRankings.getFirst());
  }

  @Override
  public RankingPageDTO obtenerRankingsHistoricos(int page, int size) {
    int totalElements = mockRankings.size();
    int totalPages = (int) Math.ceil((double) totalElements / size);

    int fromIndex = Math.min(page * size, totalElements);
    int toIndex = Math.min(fromIndex + size, totalElements);

    List<RankingDTO> pageContent = mockRankings.subList(fromIndex, toIndex);

    return new RankingPageDTO(
        pageContent,
        page,
        size,
        totalElements,
        totalPages == 0 ? 1 : totalPages,
        page == 0,
        page >= totalPages - 1
    );
  }
}
