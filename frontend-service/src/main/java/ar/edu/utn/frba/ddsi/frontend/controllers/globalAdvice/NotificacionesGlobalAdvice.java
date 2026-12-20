package ar.edu.utn.frba.ddsi.frontend.controllers.globalAdvice;

import ar.edu.utn.frba.ddsi.frontend.dtos.notificaciones.NotificacionDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.services.NotificacionesService;
import jakarta.servlet.DispatcherType;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class NotificacionesGlobalAdvice {
  private final NotificacionesService notificacionesService;

  public NotificacionesGlobalAdvice(
      NotificacionesService notificacionesService
  ) {
    this.notificacionesService = notificacionesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @ModelAttribute
  public void cargarNotificacionesGlobales(
      Authentication authentication,
      HttpServletRequest request,
      Model model
  ) {
    if (request.getDispatcherType() == DispatcherType.ERROR) {
      model.addAttribute("notificaciones", List.of());
      model.addAttribute("notificacionesCaidas", true);
      return;
    }

    if (authentication != null && authentication.isAuthenticated()) {
      try {
        List<NotificacionDTO> notificaciones = notificacionesService.obtenerNotificacionesNoLeidasPorDestinatario(5);
        model.addAttribute("notificaciones", notificaciones);
        model.addAttribute("notificacionesCaidas", false);
      } catch (ServiceNotAvailableException e) {
        model.addAttribute("notificaciones", List.of());
        model.addAttribute("notificacionesCaidas", true);
      }
    } else {
      model.addAttribute("notificaciones", List.of());
      model.addAttribute("notificacionesCaidas", false);
    }
  }
}