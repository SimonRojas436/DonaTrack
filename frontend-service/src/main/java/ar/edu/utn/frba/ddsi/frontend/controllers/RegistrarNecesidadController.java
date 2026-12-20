package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.dtos.necesidades.NecesidadCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.services.NecesidadesService;
import ar.edu.utn.frba.ddsi.frontend.services.SubcategoriasService;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/registrar-necesidad")
@PreAuthorize("hasRole('BENEFICIARIO')")
public class RegistrarNecesidadController {
  private final SubcategoriasService subcategoriasService;
  private final NecesidadesService necesidadesService;

  public RegistrarNecesidadController(
      SubcategoriasService subcategoriasService,
      NecesidadesService necesidadesService
  ) {
    this.subcategoriasService = subcategoriasService;
    this.necesidadesService = necesidadesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping
  public String mostrarRegistrarNecesidad(
      Model model
  ) {
    try {
      model.addAttribute("subcategorias", subcategoriasService.obtenerSubcategorias());
      model.addAttribute("subcategoriasCaidas", false);
    } catch (ServiceNotAvailableException e) {
      model.addAttribute("subcategorias", List.of());
      model.addAttribute("subcategoriasCaidas", true);
      if (!model.containsAttribute("mensaje")) {
        model.addAttribute("mensaje", e.getMessage());
        model.addAttribute("tipoMensaje", "danger");
      }
    }
    return "views/registrarNecesidad/registrar-necesidad";
  }

  @PostMapping
  public String procesarFormulario(
      Authentication authentication,
      @ModelAttribute NecesidadCreateDTO dto,
      RedirectAttributes redirectAttributes
  ) {
    String usuarioId = authentication.getName();
    try {
      NecesidadCreateDTO necesidadCreateDTO = new NecesidadCreateDTO(
          usuarioId,
          dto.descripcion(),
          dto.subcategoriaId(),
          dto.cantidadRequerida(),
          dto.periodo(),
          dto.tipo()
      );
      necesidadesService.crearNecesidad(necesidadCreateDTO);
      redirectAttributes.addFlashAttribute("mensaje", "¡Necesidad publicada correctamente!");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
      return "redirect:/mis-necesidades";
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("mensaje", "Error al registrar la necesidad: " + e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
      return "redirect:/registrar-necesidad";
    }
  }
}