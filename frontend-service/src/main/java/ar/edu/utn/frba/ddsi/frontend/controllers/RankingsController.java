package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.dtos.rankings.RankingDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.rankings.RankingPageDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.services.RankingsService;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/dashboard-admin/rankings")
@PreAuthorize("hasAnyRole('ADMINISTRADOR')")
public class RankingsController {
  private final RankingsService rankingsService;

  public RankingsController(
      RankingsService rankingsService
  ) {
    this.rankingsService = rankingsService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping
  public String mostrarRanking(
      @RequestParam(name = "periodo", required = false) String periodo,
      Model model
  ) {
    try {
      RankingDTO ranking;
      if (periodo != null && !periodo.isBlank()) {
        ranking = rankingsService.obtenerRankingPorPeriodo(periodo);
        model.addAttribute("periodoBuscado", periodo);
      } else {
        ranking = rankingsService.obtenerRankingActual();
      }
      model.addAttribute("ranking", ranking);
      RankingPageDTO historicoPage = rankingsService.obtenerRankingsHistoricos(0, 5);
      model.addAttribute("historicos", historicoPage.content());
    } catch (ServiceNotAvailableException e) {
      model.addAttribute("ranking", new RankingDTO(null, periodo != null && !periodo.isBlank() ? periodo : "Actual", List.of()));
      if (periodo != null && !periodo.isBlank()) {
        model.addAttribute("periodoBuscado", periodo);
      }
      model.addAttribute("historicos", List.of());
      model.addAttribute("mensaje", e.getMessage());
      model.addAttribute("tipoMensaje", "danger");
    }

    return "views/rankings/rankings";
  }
}