package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.EntregaDTO;
import ar.edu.utn.frba.ddsi.frontend.services.EntregasService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class SeguimientoController {
  private final EntregasService entregasService;

  public SeguimientoController(EntregasService entregasService) {
    this.entregasService = entregasService;
  }

  @GetMapping("/seguimiento/{donacionId}")
  public String mostrarSeguimiento(@PathVariable String donacionId, Model model) {
    EntregaDTO entrega = entregasService.obtenerEntregaPorDonacionId(donacionId);
    model.addAttribute("entrega", entrega);
    model.addAttribute("donacionId", donacionId);
    return "views/seguimiento/seguimiento";
  }

  @GetMapping("/seguimiento/{donacionId}/datos")
  @ResponseBody
  public ResponseEntity<EntregaDTO> obtenerDatosSeguimiento(@PathVariable String donacionId) {
    EntregaDTO entrega = entregasService.obtenerEntregaPorDonacionId(donacionId);
    if (entrega == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(entrega);
  }
}
