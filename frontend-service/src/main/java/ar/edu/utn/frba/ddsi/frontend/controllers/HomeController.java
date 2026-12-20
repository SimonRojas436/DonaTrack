package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.dtos.archivos.ArchivoSubidoDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioProfileDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.DonacionPageDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteProfileDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.EntregaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.EntregaEntregadaDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.services.ArchivosService;
import ar.edu.utn.frba.ddsi.frontend.services.BeneficiariosService;
import ar.edu.utn.frba.ddsi.frontend.services.CatalogosService;
import ar.edu.utn.frba.ddsi.frontend.services.CategoriasService;
import ar.edu.utn.frba.ddsi.frontend.services.DonacionesService;
import ar.edu.utn.frba.ddsi.frontend.services.DonantesService;
import ar.edu.utn.frba.ddsi.frontend.services.EntregasService;
import ar.edu.utn.frba.ddsi.frontend.services.SubcategoriasService;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@PreAuthorize("hasRole('DONANTE') or hasRole('BENEFICIARIO')")
public class HomeController {
  private final CategoriasService categoriasService;
  private final SubcategoriasService subcategoriasService;
  private final CatalogosService catalogosService;
  private final EntregasService entregasService;
  private final DonacionesService donacionesService;
  private final DonantesService donantesService;
  private final BeneficiariosService beneficiariosService;
  private final ArchivosService archivosService;

  public HomeController(
      CategoriasService categoriasService,
      SubcategoriasService subcategoriasService,
      CatalogosService catalogosService,
      EntregasService entregasService,
      DonacionesService donacionesService,
      DonantesService donantesService,
      BeneficiariosService beneficiariosService,
      ArchivosService archivosService
  ) {
    this.categoriasService = categoriasService;
    this.subcategoriasService = subcategoriasService;
    this.catalogosService = catalogosService;
    this.entregasService = entregasService;
    this.donacionesService = donacionesService;
    this.donantesService = donantesService;
    this.beneficiariosService = beneficiariosService;
    this.archivosService = archivosService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping("/home")
  public String mostrarHome(
      Authentication authentication,
      @RequestParam(required = false) String estado,
      @RequestParam(required = false) String categoriaId,
      @RequestParam(required = false) String subcategoriaId,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "10") int size,
      @RequestHeader(value = "X-Requested-With", required = false) String requestedWith,
      Model model
  ) {
    String usuarioId = authentication.getName();

    try {
      model.addAttribute("listaCategorias", categoriasService.obtenerCategorias());
    } catch (ServiceNotAvailableException e) {
      model.addAttribute("listaCategorias", List.of());
      model.addAttribute("mensajeErrorCategorias", e.getMessage());
    }

    try {
      model.addAttribute("listaSubcategorias", subcategoriasService.obtenerSubcategorias());
    } catch (ServiceNotAvailableException e) {
      model.addAttribute("listaSubcategorias", List.of());
      model.addAttribute("mensajeErrorSubcategorias", e.getMessage());
    }

    model.addAttribute("listaEstados", catalogosService.obtenerEstadosDonacion());

    boolean esDonante = authentication.getAuthorities().stream()
        .anyMatch(a -> a.getAuthority().equals("ROLE_DONANTE"));

    if (esDonante) {
      DonanteProfileDTO perfil = donantesService.obtenerPerfilDonante(usuarioId);
      model.addAttribute("perfil", perfil);
      DonacionPageDTO donacionesPage = donacionesService.obtenerDonacionesPorDonante(estado, categoriaId, subcategoriaId, page, size);
      model.addAttribute("donacionesPage", donacionesPage);
      model.addAttribute("donaciones", donacionesPage.content());
      String donanteId = (perfil != null) ? perfil.id() : usuarioId;
      List<EntregaDTO> entregasMapa = entregasService.obtenerEntregasEnTrasladoPorDonante(donanteId);
      model.addAttribute("entregasMapa", entregasMapa);
    } else {
      BeneficiarioProfileDTO perfil = beneficiariosService.obtenerPerfilBeneficiario(usuarioId);
      model.addAttribute("perfil", perfil);
      DonacionPageDTO donacionesAsignadasPage = donacionesService.obtenerDonacionesAsignadasPorBeneficiario(estado, categoriaId, subcategoriaId, page, size);
      model.addAttribute("donacionesPage", donacionesAsignadasPage);
      model.addAttribute("donaciones", donacionesAsignadasPage.content());
      String beneficiarioId = (perfil != null) ? perfil.id() : usuarioId;
      List<EntregaDTO> entregasMapa = entregasService.obtenerEntregasEnTrasladoPorBeneficiario(beneficiarioId);
      model.addAttribute("entregasMapa", entregasMapa);
    }

    // Si es una petición AJAX, retornar solo el fragmento de la tabla
    if ("XMLHttpRequest".equals(requestedWith)) {
      return "views/home/fragments/table :: table";
    }

    return "views/home/home";
  }

  @GetMapping("/home/entregas-mapa")
  @ResponseBody
  public List<EntregaDTO> obtenerEntregasMapaJson(Authentication authentication) {
    String usuarioId = authentication.getName();
    boolean esDonante = authentication.getAuthorities().stream()
        .anyMatch(a -> a.getAuthority().equals("ROLE_DONANTE"));

    if (esDonante) {
      DonanteProfileDTO perfil = donantesService.obtenerPerfilDonante(usuarioId);
      String donanteId = (perfil != null) ? perfil.id() : usuarioId;
      return entregasService.obtenerEntregasEnTrasladoPorDonante(donanteId);
    } else {
      BeneficiarioProfileDTO perfil = beneficiariosService.obtenerPerfilBeneficiario(usuarioId);
      String beneficiarioId = (perfil != null) ? perfil.id() : usuarioId;
      return entregasService.obtenerEntregasEnTrasladoPorBeneficiario(beneficiarioId);
    }
  }

  @PostMapping("/entregas/confirmar")
  public String confirmarEntrega(
      @RequestParam("donacionId") String donacionId,
      @RequestParam("foto") MultipartFile foto,
      RedirectAttributes redirectAttributes
  ) {
    try {
      ArchivoSubidoDTO archivoSubido = archivosService.subirFoto(foto, "comprobantes");
      EntregaEntregadaDTO entregaEntregadaDTO = new EntregaEntregadaDTO(List.of(archivoSubido.url()));
      entregasService.registrarExitoEntregaPorDonacionId(donacionId, entregaEntregadaDTO);
      redirectAttributes.addFlashAttribute("mensajeExito", "¡Recepción confirmada con éxito!");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("mensajeError", "Error al confirmar la recepción de la entrega.");
    }

    return "redirect:/home";
  }
}