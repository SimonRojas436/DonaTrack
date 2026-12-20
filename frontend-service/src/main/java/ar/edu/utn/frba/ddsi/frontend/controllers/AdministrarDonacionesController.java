package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.DonacionDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.services.DonacionesService;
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
@RequestMapping("/dashboard-admin/administrar-donaciones")
@PreAuthorize("hasRole('ADMINISTRADOR')")
public class AdministrarDonacionesController {
  public final DonacionesService donacionesService;

  public AdministrarDonacionesController(
      DonacionesService donacionesService
  ) {
    this.donacionesService = donacionesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping
  public String mostrarDonacionesVencidas(
      Model model
  ) {
    boolean servicioCaido = false;

    try {
      List<DonacionDTO> donacionesSegmentadas = donacionesService.obtenerDonacionesSegmentadas();
      model.addAttribute("donaciones", donacionesSegmentadas);
      model.addAttribute("totalElementos", donacionesSegmentadas.size());
    } catch (ServiceNotAvailableException e) {
      servicioCaido = true;
      model.addAttribute("donaciones", List.of());
      model.addAttribute("totalElementos", 0L);
      if (!model.containsAttribute("mensaje")) {
        model.addAttribute("mensaje", e.getMessage());
        model.addAttribute("tipoMensaje", "danger");
      }
    } catch (Exception e) {
      servicioCaido = true;
      model.addAttribute("donaciones", List.of());
      model.addAttribute("totalElementos", 0L);
      if (!model.containsAttribute("mensaje")) {
        model.addAttribute("mensaje", "Error al obtener donaciones: " + e.getMessage());
        model.addAttribute("tipoMensaje", "danger");
      }
    }

    try {
      List<DonacionDTO> donacionesFallidas = donacionesService.obtenerDonacionesFallidas();
      model.addAttribute("donacionesFallidas", donacionesFallidas);
      model.addAttribute("totalElementosFallidas", donacionesFallidas.size());
    } catch (ServiceNotAvailableException e) {
      servicioCaido = true;
      model.addAttribute("donacionesFallidas", List.of());
      model.addAttribute("totalElementosFallidas", 0L);
      if (!model.containsAttribute("mensaje")) {
        model.addAttribute("mensaje", e.getMessage());
        model.addAttribute("tipoMensaje", "danger");
      }
    } catch (Exception e) {
      servicioCaido = true;
      model.addAttribute("donacionesFallidas", List.of());
      model.addAttribute("totalElementosFallidas", 0L);
      if (!model.containsAttribute("mensaje")) {
        model.addAttribute("mensaje", "Error al obtener donaciones fallidas: " + e.getMessage());
        model.addAttribute("tipoMensaje", "danger");
      }
    }

    model.addAttribute("donacionesCaidas", servicioCaido);
    return "views/administrarDonaciones/administrar-donaciones";
  }

  @PostMapping("/vencer")
  public String vencerDonacion(
      @RequestParam("donacionId") String donacionId,
      RedirectAttributes redirectAttributes
  ) {
    try {
      donacionesService.vencerDonacion(donacionId);
      redirectAttributes.addFlashAttribute("mensaje", "La donación fue marcada como vencida correctamente.");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar la donación: " + e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
    }
    return "redirect:/dashboard-admin/administrar-donaciones";
  }

  @PostMapping("/replanificar")
  public String replanificarDonacion(
      @RequestParam("donacionId") String donacionId,
      RedirectAttributes redirectAttributes
  ) {
    try {
      donacionesService.replanificarDonacion(donacionId);
      redirectAttributes.addFlashAttribute("mensaje", "La donación fue replanificada correctamente.");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("mensaje", "Error al replanificar la donación: " + e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
    }
    return "redirect:/dashboard-admin/administrar-donaciones";
  }
}