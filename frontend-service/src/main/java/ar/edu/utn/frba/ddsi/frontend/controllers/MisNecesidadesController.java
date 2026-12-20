package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.dtos.necesidades.NecesidadPageDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.services.NecesidadesService;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/mis-necesidades")
@PreAuthorize("hasRole('BENEFICIARIO')")
public class MisNecesidadesController {
  private final NecesidadesService necesidadesService;

  public MisNecesidadesController(
      NecesidadesService necesidadesService
  ) {
    this.necesidadesService = necesidadesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping
  public String mostrarMisNecesidades(
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "10") int size,
      Model model
  ) {
    try {
      NecesidadPageDTO pagina = necesidadesService.obtenerNecesidadesPorBeneficiario(page, size);

      model.addAttribute("necesidades", pagina.content());
      model.addAttribute("totalElementos", pagina.totalElements());
      model.addAttribute("paginaActual", pagina.number());
      model.addAttribute("totalPaginas", pagina.totalPages());
      model.addAttribute("necesidadesCaidas", false);
    } catch (ServiceNotAvailableException e) {
      model.addAttribute("necesidades", List.of());
      model.addAttribute("totalElementos", 0L);
      model.addAttribute("paginaActual", 0);
      model.addAttribute("totalPaginas", 0);
      model.addAttribute("necesidadesCaidas", true);
      if (!model.containsAttribute("mensaje")) {
        model.addAttribute("mensaje", e.getMessage());
        model.addAttribute("tipoMensaje", "danger");
      }
    }

    return "views/misNecesidades/mis-necesidades";
  }
}