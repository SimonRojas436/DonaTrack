package ar.edu.utn.frba.ddsi.frontend.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/informacion-legal")
public class StaticPagesController {

  @GetMapping
  public String mostrarInformacionLegal() {
    return "views/staticPages/informacion-legal";
  }
}
