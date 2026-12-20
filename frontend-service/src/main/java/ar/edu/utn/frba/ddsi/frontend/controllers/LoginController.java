package ar.edu.utn.frba.ddsi.frontend.controllers;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/login")
public class LoginController {

  @GetMapping
  public String mostrarLogin(
      Authentication authentication,
      @RequestParam(value = "error", required = false) String error,
      @RequestParam(value = "unavailable", required = false) String unavailable,
      @RequestParam(value = "logout", required = false) String logout,
      Model model
  ) {
    if (authentication != null && authentication.isAuthenticated() && !(authentication instanceof AnonymousAuthenticationToken)) {
      boolean isAdmin = authentication.getAuthorities().stream()
          .anyMatch(a -> a.getAuthority().equals("ROLE_ADMINISTRADOR"));
      return "redirect:" + (isAdmin ? "/dashboard-admin" : "/home");
    }
    if (unavailable != null) {
      model.addAttribute("mensaje", "En este momento está función no se encuentra disponible inténtelo más tarde");
      model.addAttribute("tipoMensaje", "danger");
    }
    if (error != null) {
      model.addAttribute("mensaje", "Correo o contraseña incorrectos.");
      model.addAttribute("tipoMensaje", "danger");
    }
    if (logout != null) {
      model.addAttribute("mensaje", "Has cerrado sesión exitosamente.");
      model.addAttribute("tipoMensaje", "success");
    }
    return "views/login/login";
  }
}
