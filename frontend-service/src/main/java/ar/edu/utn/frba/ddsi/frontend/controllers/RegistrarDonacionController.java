package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.dtos.archivos.ArchivoSubidoDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.DonacionCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.bienes.BienCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.services.ArchivosService;
import ar.edu.utn.frba.ddsi.frontend.services.CatalogosService;
import ar.edu.utn.frba.ddsi.frontend.services.CategoriasService;
import ar.edu.utn.frba.ddsi.frontend.services.DonacionesService;
import ar.edu.utn.frba.ddsi.frontend.services.DonantesService;
import ar.edu.utn.frba.ddsi.frontend.services.SubcategoriasService;
import ar.edu.utn.frba.ddsi.frontend.session.UserSession;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/dashboard-admin/registrar-donacion")
@PreAuthorize("hasRole('ADMINISTRADOR')")
public class RegistrarDonacionController {
  private final DonantesService donantesService;
  private final CategoriasService categoriasService;
  private final SubcategoriasService subcategoriasService;
  private final CatalogosService catalogosService;
  private final DonacionesService donacionesService;
  private final ArchivosService archivosService;

  public RegistrarDonacionController(
      DonantesService donantesService,
      CategoriasService categoriasService,
      SubcategoriasService subcategoriasService,
      CatalogosService catalogosService,
      DonacionesService donacionesService,
      ArchivosService archivosService
  ) {
    this.donantesService = donantesService;
    this.categoriasService = categoriasService;
    this.subcategoriasService = subcategoriasService;
    this.catalogosService = catalogosService;
    this.donacionesService = donacionesService;
    this.archivosService = archivosService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping
  public String mostrarRegistrarDonacion(Model model) {
    try {
      model.addAttribute("categorias", categoriasService.obtenerCategorias());
    } catch (ServiceNotAvailableException e) {
      model.addAttribute("categorias", List.of());
      model.addAttribute("mensajeErrorCategorias", e.getMessage());
    }

    try {
      model.addAttribute("subcategorias", subcategoriasService.obtenerSubcategorias());
    } catch (ServiceNotAvailableException e) {
      model.addAttribute("subcategorias", List.of());
      model.addAttribute("mensajeErrorSubcategorias", e.getMessage());
    }

    try {
      model.addAttribute("estadosBien", catalogosService.obtenerEstadosBien());
    } catch (Exception e) {
      model.addAttribute("estadosBien", List.of());
    }

    try {
      model.addAttribute("unidadesMedida", catalogosService.obtenerUnidadesMedida());
    } catch (Exception e) {
      model.addAttribute("unidadesMedida", List.of());
    }

    return "views/registrarDonacion/registrar-donacion";
  }

  @ResponseBody
  @GetMapping("/buscar-donante")
  public ResponseEntity<?> buscarDonante(@RequestParam String email) {
    try {
      return donantesService.obtenerDonantePorEmail(email)
          .<ResponseEntity<?>>map(ResponseEntity::ok)
          .orElseGet(() -> ResponseEntity.notFound().build());
    } catch (ServiceNotAvailableException e) {
      return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
          .body(Map.of("mensaje", e.getMessage()));
    }
  }

  @PostMapping
  public String procesarFormulario(
      @ModelAttribute DonacionCreateDTO dto,
      MultipartHttpServletRequest request,
      RedirectAttributes redirectAttributes
  ) {
    try {
      List<BienCreateDTO> bienesConFoto = new ArrayList<>();

      if (dto.bienes() != null) {
        for (int i = 0; i < dto.bienes().size(); i++) {
          BienCreateDTO bien = dto.bienes().get(i);
          MultipartFile foto = request.getFile("bienes[" + i + "].foto");

          String urlFotoFinal = bien.urlFoto();
          if (foto != null && !foto.isEmpty()) {
            ArchivoSubidoDTO archivoSubido = archivosService.subirFoto(foto, "bienes");
            urlFotoFinal = archivoSubido.url();
          }

          bienesConFoto.add(new BienCreateDTO(
              bien.nombre(),
              bien.descripcion(),
              bien.marca(),
              bien.fechaVencimiento(),
              bien.estado(),
              bien.cantidad(),
              bien.pesoKg(),
              bien.volumenM3(),
              bien.altoCm(),
              bien.anchoCm(),
              bien.largoCm(),
              bien.unidadMedida(),
              urlFotoFinal,
              bien.subcategoriaId()
          ));
        }
      }

      DonacionCreateDTO dtoFinal = new DonacionCreateDTO(
          dto.donanteId(),
          dto.descripcion(),
          bienesConFoto
      );

      donacionesService.crearDonacion(dtoFinal);
      redirectAttributes.addFlashAttribute("mensaje", "¡Donación registrada con éxito en depósito!");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
      return "redirect:/dashboard-admin";
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("mensaje", "Error al registrar la donación: " + e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
      return "redirect:/dashboard-admin/registrar-donacion";
    }
  }
}
