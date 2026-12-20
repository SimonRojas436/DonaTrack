package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.dtos.importaciones.ImportacionPageDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.services.ImportacionesService;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/dashboard-admin/importaciones")
@PreAuthorize("hasRole('ADMINISTRADOR')")
public class ImportacionesController {
  private final ImportacionesService importacionesService;

  public ImportacionesController(
      ImportacionesService importacionesService
  ) {
    this.importacionesService = importacionesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping("/subir")
  public String subirArchivo(
      @RequestParam("file") MultipartFile file,
      RedirectAttributes redirectAttributes
  ) {
    try {
      System.out.println("📤 [FRONTEND] Archivo seleccionado: " + file.getOriginalFilename()
          + " | Tamaño: " + file.getSize() + " bytes");
      importacionesService.subirArchivo(file);
      redirectAttributes.addFlashAttribute("mensaje", "Archivo subido correctamente. Listo para procesar.");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("mensaje", "Error al subir el archivo: " + e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
    }

    return "redirect:/dashboard-admin/importaciones";
  }

  @GetMapping
  public String mostrarImportaciones(
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "5") int size,
      Model model
  ) {
    try {
      ImportacionPageDTO pageDTO = importacionesService.obtenerImportaciones(page, size);
      model.addAttribute("importaciones", pageDTO.content());
      model.addAttribute("paginaActual", pageDTO.number());
      model.addAttribute("totalPaginas", pageDTO.totalPages());
    } catch (ServiceNotAvailableException e) {
      model.addAttribute("importaciones", List.of());
      model.addAttribute("paginaActual", 0);
      model.addAttribute("totalPaginas", 0);
      if (!model.containsAttribute("mensaje")) {
        model.addAttribute("mensaje", e.getMessage());
        model.addAttribute("tipoMensaje", "danger");
      }
    }

    return "views/importaciones/importaciones";
  }
}
