package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.DonacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.EntregasBeneficiarioDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.services.BeneficiariosService;
import ar.edu.utn.frba.ddsi.frontend.services.DonacionesService;
import ar.edu.utn.frba.ddsi.frontend.services.EntregasService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class LandingPageController {
  private final EntregasService entregasService;
  private final DonacionesService donacionesService;
  private final BeneficiariosService beneficiariosService;

  public LandingPageController(
      EntregasService entregasService,
      DonacionesService donacionesService,
      BeneficiariosService beneficiariosService
  ) {
    this.entregasService = entregasService;
    this.donacionesService = donacionesService;
    this.beneficiariosService = beneficiariosService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping
  public String mostrarLandingPage(Model model) {
    List<EntregasBeneficiarioDTO> entregasBeneficiarios;
    try {
      entregasBeneficiarios = entregasService.obtenerEntregasEntregadasPorBeneficiario(50);
    } catch (Exception e) {
      entregasBeneficiarios = List.of();
    }

    // Traducimos cada beneficiarioId a su razón social
    Map<String, String> nombresBeneficiarios = new HashMap<>();
    for (EntregasBeneficiarioDTO grupo : entregasBeneficiarios) {
      String id = grupo.beneficiarioId();
      if (id != null && !nombresBeneficiarios.containsKey(id)) {
        BeneficiarioDTO beneficiario = beneficiariosService.obtenerBeneficiarioPorId(id);
        if (beneficiario != null && beneficiario.razonSocial() != null) {
          nombresBeneficiarios.put(id, beneficiario.razonSocial());
        }
      }
    }

    List<DonacionDTO> donacionesRecientes;
    boolean donacionesCaidas;
    try {
      donacionesRecientes = donacionesService.obtenerDonacionesEntregadasRecientes();
      donacionesCaidas = false;
    } catch (ServiceNotAvailableException e) {
      donacionesRecientes = List.of();
      donacionesCaidas = true;
    }

    model.addAttribute("entregasPorBeneficiario", entregasBeneficiarios);
    model.addAttribute("nombresBeneficiarios", nombresBeneficiarios);
    model.addAttribute("donacionesRecientes", donacionesRecientes);
    model.addAttribute("donacionesCaidas", donacionesCaidas);
    return "views/landingPage/landing-page";
  }
}