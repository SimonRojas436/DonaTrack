package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.bienes.BienDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.DonacionSegmentadaDTO;
import ar.edu.utn.frba.ddsi.frontend.session.UserSession;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/necesidades")
public class NecesidadDetalleController {

  @GetMapping("/{entidadId}")
  public String verDonacionesPorNecesidad(@PathVariable String entidadId, Model model) {
    // MOCK: Donaciones segmentadas según tipo de necesidad para la entidad
    List<DonacionSegmentadaDTO> donaciones = List.of(
        new DonacionSegmentadaDTO(
            "101L",
            "1L",
            "5L",
            entidadId,
            List.of(
                new BienDTO("Fideos Secos", "Fideos de sémola 500g", "Lucchetti", "gf", "NUEVO", 100, 12, 13,"PAQUETES", null, "1L", true)
            ),
            "ENTREGADA",
            -34.5985,
            -58.4201,
            "Comedor Escobar Sonrisas"
        ),
        new DonacionSegmentadaDTO(
            "102L",
            "2L",
            "8L",
            entidadId,
            List.of(
                new BienDTO("Leche en polvo", "Leche entera en polvo 1kg", "La Serenísima", "Wtr", "NUEVO", 50, 12, 13,"PAQUETES", null, "2L", true)
            ),
            "ENTREGADA",
            -34.5985,
            -58.4201,
            "Comedor Escobar Sonrisas"
        ),
        new DonacionSegmentadaDTO(
            "103L",
            "3L",
            "10L",
            entidadId,
            List.of(
                new BienDTO("Arroz", "Arroz grano largo 1kg", "Gallo", "tr", "NUEVO", 80, 12, 13,"PAQUETES", null, "3L", true)
            ),
            "EN_TRANSITO",
            -34.5985,
            -58.4201,
            "Comedor Escobar Sonrisas"
        )
    );

    model.addAttribute("entidadId", entidadId);
    model.addAttribute("donaciones", donaciones);
    return "necesidad-detalle";
  }

  @ModelAttribute("user")
  public UserSession userSession() {
    return UserSession.getInstance();
  }
}
