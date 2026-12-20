package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioPageDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.services.BeneficiariosService;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/entidades-beneficiarias")
@PreAuthorize("hasRole('DONANTE') or hasRole('BENEFICIARIO')")
public class EntidadesBeneficiariasController {
  private final BeneficiariosService beneficiariosService;

  public EntidadesBeneficiariasController(
      BeneficiariosService beneficiariosService
  ) {
    this.beneficiariosService = beneficiariosService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping
  public String mostrarEntidadesBeneficiarias(
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "6") int size,
      Model model
  ) {
    try {
      BeneficiarioPageDTO pageDTO = beneficiariosService.obtenerBeneficiarios(page, size);

      model.addAttribute("beneficiarios", pageDTO.content());
      model.addAttribute("paginaActual", pageDTO.number());
      model.addAttribute("totalPaginas", pageDTO.totalPages());
    } catch (ServiceNotAvailableException e) {
      model.addAttribute("beneficiarios", List.of());
      model.addAttribute("paginaActual", 0);
      model.addAttribute("totalPaginas", 0);
      model.addAttribute("mensaje", e.getMessage());
      model.addAttribute("tipoMensaje", "danger");
    }

    return "views/entidadesBeneficiarias/entidades-beneficiarias";
  }
}
