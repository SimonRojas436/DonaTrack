package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.CamionCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.CamionPageDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.EstadoFlotaDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.services.CamionesService;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/dashboard-admin/camiones")
@PreAuthorize("hasRole('ADMINISTRADOR')")
public class CamionesController {
  private final CamionesService camionesService;

  public CamionesController(
      CamionesService camionService
  ) {
    this.camionesService = camionService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping
  public String guardarCamion(
      @ModelAttribute CamionCreateDTO camionCreateDTO,
      RedirectAttributes redirectAttributes
  ) {
    try {
      camionesService.crearCamion(camionCreateDTO);
      redirectAttributes.addFlashAttribute("mensaje", "Camión registrado correctamente");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("mensaje", "Error al registrar el camión: " + e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
    }
    return "redirect:/dashboard-admin/camiones";
  }

  @GetMapping
  public String mostrarCamiones(
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "10") int size,
      Model model
  ) {
    try {
      EstadoFlotaDTO estadoFlotaDTO = camionesService.obtenerEstadoFlota();
      CamionPageDTO camionPageDTO = camionesService.obtenerCamiones(page, size);

      model.addAttribute("estadoFlota", estadoFlotaDTO);
      model.addAttribute("camiones", camionPageDTO.content());
      model.addAttribute("paginaActual", camionPageDTO.number());
      model.addAttribute("totalPaginas", camionPageDTO.totalPages());
      model.addAttribute("servicioCaido", false);
    } catch (ServiceNotAvailableException e) {
      model.addAttribute("estadoFlota", new EstadoFlotaDTO(0, 0, 0));
      model.addAttribute("camiones", List.of());
      model.addAttribute("paginaActual", 0);
      model.addAttribute("totalPaginas", 0);
      model.addAttribute("servicioCaido", true);
      if (!model.containsAttribute("mensaje")) {
        model.addAttribute("mensaje", e.getMessage());
        model.addAttribute("tipoMensaje", "danger");
      }
    }

    return "views/camiones/camiones";
  }

  @PostMapping("/{id}/eliminar")
  public String eliminarCamion(
      @PathVariable("id") String id,
      RedirectAttributes redirectAttributes
  ) {
    try {
      camionesService.eliminarCamionPorId(id);
      redirectAttributes.addFlashAttribute("mensaje", "Camión eliminado correctamente");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar camión: " + e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
    }

    return "redirect:/dashboard-admin/camiones";
  }
}