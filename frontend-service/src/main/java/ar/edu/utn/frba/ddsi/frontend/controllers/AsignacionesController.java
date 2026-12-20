package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.dtos.propuestasAsignacion.PropuestaAsignacionPageDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.services.PropuestasAsignacionService;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/dashboard-admin/asignaciones")
@PreAuthorize("hasRole('ADMINISTRADOR')")
public class AsignacionesController {
  private final PropuestasAsignacionService propuestasAsignacionService;

  public AsignacionesController(
      PropuestasAsignacionService propuestasAsignacionService
  ) {
    this.propuestasAsignacionService = propuestasAsignacionService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping
  public String mostrarAsignaciones(
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "10") int size,
      Model model
  ) {
    try {
      PropuestaAsignacionPageDTO pageDto = propuestasAsignacionService.obtenerPropuestasPendientes(page, size);
      if (pageDto != null) {
        model.addAttribute("propuestas", pageDto.content());
        model.addAttribute("paginaActual", pageDto.number());
        model.addAttribute("totalPaginas", pageDto.totalPages());
        model.addAttribute("totalElementos", pageDto.totalElements());
      } else {
        model.addAttribute("propuestas", List.of());
        model.addAttribute("paginaActual", 0);
        model.addAttribute("totalPaginas", 0);
        model.addAttribute("totalElementos", 0);
      }
      model.addAttribute("asignacionesCaidas", false);
    } catch (ServiceNotAvailableException e) {
      model.addAttribute("propuestas", List.of());
      model.addAttribute("paginaActual", 0);
      model.addAttribute("totalPaginas", 0);
      model.addAttribute("totalElementos", 0);
      model.addAttribute("asignacionesCaidas", true);
      if (!model.containsAttribute("mensaje")) {
        model.addAttribute("mensaje", e.getMessage());
        model.addAttribute("tipoMensaje", "danger");
      }
    }
    return "views/asignaciones/asignaciones";
  }

  @PostMapping("/aceptar")
  public String aceptarAsignacion(
      @RequestParam("propuestaId") String propuestaId,
      @RequestParam("necesidadSugeridaId") String necesidadSugeridaId,
      RedirectAttributes redirectAttributes
  ) {
    try {
      propuestasAsignacionService.aceptarPropuestaAsignacionPorId(propuestaId, necesidadSugeridaId);
      redirectAttributes.addFlashAttribute("mensaje", "¡Entidad beneficiaria asignada correctamente!");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("mensaje", "Error al asignar la entidad: " + e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
    }
    return "redirect:/dashboard-admin/asignaciones";
  }
}