package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.dtos.metricas.MetricasAcumuladasDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.metricas.MetricasMensualesDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.services.MetricasService;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/mi-cuenta")
@PreAuthorize("hasRole('DONANTE')")
public class MiCuentaController {
  private final MetricasService metricasService;

  public MiCuentaController(
      MetricasService metricasService
  ) {
    this.metricasService = metricasService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping
  public String mostrarMiCuenta(Authentication authentication, Model model) {
    MetricasMensualesDTO actuales = null;
    MetricasAcumuladasDTO acumuladas = null;
    List<MetricasMensualesDTO> historial = List.of();

    try {
      actuales = metricasService.obtenerMetricasActuales();
      acumuladas = metricasService.obtenerMetricasAcumuladas();
      historial = metricasService.obtenerHistorialMetricas();
    } catch (ServiceNotAvailableException e) {
      model.addAttribute("mensaje", e.getMessage());
      model.addAttribute("tipoMensaje", "danger");
    }

    int totalDonaciones = acumuladas != null ? acumuladas.totalHistoricoDonaciones() : 0;
    int totalBeneficiarios = acumuladas != null ? acumuladas.totalBeneficiariosAyudados() : 0;
    int donacionesMes = actuales != null ? actuales.cantidadDonaciones() : 0;
    int beneficiariosMes = actuales != null ? actuales.cantidadBeneficiariosAyudados() : 0;
    String periodoActual = (actuales != null && actuales.periodo() != null)
        ? actuales.periodo().toString()
        : "Mes actual";

    List<String> historialLabels = historial.stream()
        .map(m -> m.periodo() != null ? m.periodo().toString() : "")
        .toList();

    List<Integer> historialDonaciones = historial.stream()
        .map(MetricasMensualesDTO::cantidadDonaciones)
        .toList();

    model.addAttribute("metricasActuales", actuales);
    model.addAttribute("metricasAcumuladas", acumuladas);
    model.addAttribute("totalDonaciones", totalDonaciones);
    model.addAttribute("totalBeneficiarios", totalBeneficiarios);
    model.addAttribute("donacionesMes", donacionesMes);
    model.addAttribute("beneficiariosMes", beneficiariosMes);
    model.addAttribute("periodoActual", periodoActual);
    model.addAttribute("historialLabels", historialLabels);
    model.addAttribute("historialDonaciones", historialDonaciones);
    model.addAttribute("tieneMetricas", actuales != null || acumuladas != null || !historial.isEmpty());

    return "views/mi-cuenta/mi-cuenta";
  }
}
