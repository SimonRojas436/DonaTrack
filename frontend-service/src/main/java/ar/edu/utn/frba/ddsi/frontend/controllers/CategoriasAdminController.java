package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.dtos.categorias.CategoriaCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.categorias.CategoriaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.categorias.CategoriaUpdateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.subcategorias.SubcategoriaCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.subcategorias.SubcategoriaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.subcategorias.SubcategoriaUpdateDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.services.CategoriasService;
import ar.edu.utn.frba.ddsi.frontend.services.SubcategoriasService;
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
@RequestMapping("/dashboard-admin/categorias")
@PreAuthorize("hasRole('ADMINISTRADOR')")
public class CategoriasAdminController {
  private final CategoriasService categoriasService;
  private final SubcategoriasService subcategoriasService;

  public CategoriasAdminController(
      CategoriasService categoriasService,
      SubcategoriasService subcategoriasService
  ) {
    this.categoriasService = categoriasService;
    this.subcategoriasService = subcategoriasService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping
  public String mostrarCategorias(Model model) {
    try {
      List<CategoriaDTO> categorias = categoriasService.obtenerCategorias();
      List<SubcategoriaDTO> subcategorias = subcategoriasService.obtenerSubcategorias();
      model.addAttribute("categorias", categorias);
      model.addAttribute("subcategorias", subcategorias);
    } catch (ServiceNotAvailableException e) {
      model.addAttribute("mensaje", "En este momento está función no se encuentra disponible inténtelo más tarde");
      model.addAttribute("tipoMensaje", "danger");
      model.addAttribute("categorias", List.of());
      model.addAttribute("subcategorias", List.of());
    }
    return "views/categorias/categorias-admin";
  }

  @PostMapping("/crear")
  public String crearCategoria(
      @ModelAttribute CategoriaCreateDTO dto,
      RedirectAttributes redirectAttributes
  ) {
    try {
      categoriasService.crearCategoria(dto);
      redirectAttributes.addFlashAttribute("mensaje", "Categoría creada correctamente");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("mensaje", "Error al crear categoría: " + e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
    }
    return "redirect:/dashboard-admin/categorias";
  }

  @PostMapping("/{id}/editar")
  public String editarCategoria(
      @PathVariable String id,
      @ModelAttribute CategoriaUpdateDTO dto,
      RedirectAttributes redirectAttributes
  ) {
    try {
      categoriasService.actualizarCategoria(id, dto);
      redirectAttributes.addFlashAttribute("mensaje", "Categoría actualizada correctamente");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar categoría: " + e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
    }
    return "redirect:/dashboard-admin/categorias";
  }

  @PostMapping("/{id}/eliminar")
  public String eliminarCategoria(
      @PathVariable String id,
      RedirectAttributes redirectAttributes
  ) {
    try {
      categoriasService.eliminarCategoria(id);
      redirectAttributes.addFlashAttribute("mensaje", "Categoría eliminada correctamente");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar categoría: " + e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
    }
    return "redirect:/dashboard-admin/categorias";
  }

  @PostMapping("/subcategorias/crear")
  public String crearSubcategoria(
      @RequestParam String nombre,
      @RequestParam String categoriaId,
      @RequestParam String unidadMedida,
      @RequestParam(value = "perecedera", required = false) String perecederaParam,
      RedirectAttributes redirectAttributes
  ) {
    try {
      boolean perecedera = perecederaParam != null;
      SubcategoriaCreateDTO dto = new SubcategoriaCreateDTO(
          nombre,
          categoriaId,
          unidadMedida,
          perecedera
      );
      subcategoriasService.crearSubcategoria(dto);
      redirectAttributes.addFlashAttribute("mensaje", "Subcategoría creada correctamente");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("mensaje", "Error al crear subcategoría: " + e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
    }
    return "redirect:/dashboard-admin/categorias";
  }

  @PostMapping("/subcategorias/{id}/editar")
  public String editarSubcategoria(
      @PathVariable String id,
      @RequestParam String nombre,
      @RequestParam String categoriaId,
      @RequestParam String unidadMedida,
      @RequestParam(value = "perecedera", required = false) String perecederaParam,
      RedirectAttributes redirectAttributes
  ) {
    try {
      boolean perecedera = perecederaParam != null;
      SubcategoriaUpdateDTO dto = new SubcategoriaUpdateDTO(
          nombre,
          categoriaId,
          unidadMedida,
          perecedera
      );
      subcategoriasService.actualizarSubcategoria(id, dto);
      redirectAttributes.addFlashAttribute("mensaje", "Subcategoría actualizada correctamente");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar subcategoría: " + e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
    }
    return "redirect:/dashboard-admin/categorias";
  }

  @PostMapping("/subcategorias/{id}/eliminar")
  public String eliminarSubcategoria(
      @PathVariable String id,
      RedirectAttributes redirectAttributes
  ) {
    try {
      subcategoriasService.eliminarSubcategoria(id);
      redirectAttributes.addFlashAttribute("mensaje", "Subcategoría eliminada correctamente");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar subcategoría: " + e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
    }
    return "redirect:/dashboard-admin/categorias";
  }
}
