package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.dtos.categoriasDonante.CategoriaDonanteDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.insignias.InsigniaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.misiones.SecuenciaMisionesDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.services.CategoriasDonanteService;
import ar.edu.utn.frba.ddsi.frontend.services.InsigniasService;
import ar.edu.utn.frba.ddsi.frontend.services.MisionesService;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/incentivos")
@PreAuthorize("hasRole('DONANTE')")
public class IncentivosController {
  private final InsigniasService insigniasService;
  private final MisionesService misionesService;
  private final CategoriasDonanteService categoriasDonanteService;

  public IncentivosController(
      InsigniasService insigniasService,
      MisionesService misionesService,
      CategoriasDonanteService categoriasDonanteService
  ) {
    this.insigniasService = insigniasService;
    this.misionesService = misionesService;
    this.categoriasDonanteService = categoriasDonanteService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping
  public String mostrarIncentivos(
      Authentication authentication,
      Model model
  ) {
    String donanteId = authentication.getName();

    try {
      List<InsigniaDTO> todasLasInsignias = insigniasService.obtenerInsignias();
      List<InsigniaDTO> insigniasObtenidas = insigniasService.obtenerInsigniasPorDonante(donanteId);
      SecuenciaMisionesDTO secuencia = misionesService.obtenerSecuenciaMisionesPorDonante(donanteId);
      CategoriaDonanteDTO categoria = categoriasDonanteService.obtenerCategoriaDonante();

      model.addAttribute("todasLasInsignias", todasLasInsignias != null ? todasLasInsignias : List.of());
      model.addAttribute("insigniasObtenidas", insigniasObtenidas != null ? insigniasObtenidas : List.of());
      model.addAttribute("secuencia", secuencia);

      if (categoria != null) {
        model.addAttribute("categoriaActual", categoria.descripcion());
        model.addAttribute("donacionesRealizadas", categoria.donacionesRealizadas());
        model.addAttribute("donacionesParaSiguienteNivel", categoria.donacionesParaSiguienteNivel());
        model.addAttribute("siguienteCategoriaDescripcion", categoria.siguienteCategoriaDescripcion());
      } else {
        model.addAttribute("categoriaActual", "No disponible");
        model.addAttribute("donacionesRealizadas", 0);
        model.addAttribute("donacionesParaSiguienteNivel", 0);
        model.addAttribute("siguienteCategoriaDescripcion", "No disponible");
      }
    } catch (ServiceNotAvailableException e) {
      model.addAttribute("todasLasInsignias", List.of());
      model.addAttribute("insigniasObtenidas", List.of());
      model.addAttribute("secuencia", null);
      model.addAttribute("categoriaActual", "No disponible");
      model.addAttribute("donacionesRealizadas", 0);
      model.addAttribute("donacionesParaSiguienteNivel", 0);
      model.addAttribute("siguienteCategoriaDescripcion", "No disponible");
      model.addAttribute("mensaje", e.getMessage());
      model.addAttribute("tipoMensaje", "danger");
    }

    return "views/incentivos/incentivos";
  }
}