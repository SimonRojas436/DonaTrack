package ar.edu.utn.frba.ddsi.incentivos.controllers;

import ar.edu.utn.frba.ddsi.incentivos.dtos.ranking.RankingMensualResponse;
import ar.edu.utn.frba.ddsi.incentivos.services.RankingMensualService;
import java.time.YearMonth;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-incentivos/rankings")
public class RankingMensualController {
  private final RankingMensualService rankingMensualService;

  public RankingMensualController(
      RankingMensualService rankingMensualService
  ) {
    this.rankingMensualService = rankingMensualService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping("/generar")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public void crearRankingMensual(
      @RequestParam @DateTimeFormat(pattern = "yyyy-MM") YearMonth periodo
  ) {
    rankingMensualService.crearRankingMensual(periodo);
  }

  @GetMapping("/actual")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public RankingMensualResponse obtenerRankingActual() {
    return rankingMensualService.obtenerRankingActual();
  }

  @GetMapping("/periodo")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public RankingMensualResponse obtenerRankingPorPeriodo(
      @RequestParam @DateTimeFormat(pattern = "yyyy-MM") YearMonth periodo
  ) {
    return rankingMensualService.obtenerRankingPorPeriodo(periodo);
  }

  @GetMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public Page<RankingMensualResponse> obtenerRankingsHistoricos(
      @PageableDefault(size = 5) Pageable pageable
  ) {
    return rankingMensualService.obtenerRankings(pageable);
  }
}
