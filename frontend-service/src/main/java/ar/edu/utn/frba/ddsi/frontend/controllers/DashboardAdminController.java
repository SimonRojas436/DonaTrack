package ar.edu.utn.frba.ddsi.frontend.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dashboard-admin")
@PreAuthorize("hasRole('ADMINISTRADOR')")
public class DashboardAdminController {

  @GetMapping
  public String mostrarDashboardAdmin() {
    return "views/dashboardAdmin/dashboardAdmin";
  }
}
