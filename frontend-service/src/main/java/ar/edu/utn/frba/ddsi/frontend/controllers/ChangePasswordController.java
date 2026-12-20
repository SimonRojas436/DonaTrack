package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.adapters.autenticacionServiceAdapters.AutenticacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.ChangePasswordDTO;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cambiar-contrasena")
public class ChangePasswordController {

  private final AutenticacionesAdapter autenticacionesAdapter;

  public ChangePasswordController(AutenticacionesAdapter autenticacionesAdapter) {
    this.autenticacionesAdapter = autenticacionesAdapter;
  }

  @GetMapping
  public String mostrarCambiarContrasena(Model model) {
    return "views/cambiar-contrasena/cambiar-contrasena";
  }

  @PostMapping
  public String cambiarContrasena(
      @RequestParam("oldPassword") String oldPassword,
      @RequestParam("newPassword") String newPassword,
      HttpSession session,
      RedirectAttributes redirectAttributes
  ) {
    try {
      String email = (String) session.getAttribute("email");
      if (email == null || email.isEmpty()) {
        throw new RuntimeException("No se pudo obtener el email del usuario autenticado");
      }
      ChangePasswordDTO dto = new ChangePasswordDTO(email, oldPassword, newPassword);
      autenticacionesAdapter.changePassword(dto);
      redirectAttributes.addFlashAttribute("mensaje", "Contraseña actualizada correctamente.");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
    }
    return "redirect:/cambiar-contrasena";
  }
}
