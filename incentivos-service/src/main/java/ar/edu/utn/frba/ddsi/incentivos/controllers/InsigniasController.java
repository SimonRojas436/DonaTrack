package ar.edu.utn.frba.ddsi.incentivos.controllers;

import ar.edu.utn.frba.ddsi.incentivos.dtos.insignias.InsigniaCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.dtos.insignias.InsigniaResponse;
import ar.edu.utn.frba.ddsi.incentivos.services.InsigniasService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-incentivos/insignias")
public class InsigniasController {
  private final InsigniasService insigniasService;

  public InsigniasController(
      InsigniasService insigniasService
  ) {
    this.insigniasService = insigniasService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public InsigniaResponse crearInsignia(
      @Valid @RequestBody InsigniaCreateRequest categoriaCreateRequest
  ) {
    return insigniasService.crearInsignia(categoriaCreateRequest);
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE')")
  public InsigniaResponse obtenerInsigniaPorId(@PathVariable String id) {
    return insigniasService.obtenerInsigniaPorId(id);
  }

  @GetMapping
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE')")
  public List<InsigniaResponse> obtenerInsignias() {
    return insigniasService.obtenerInsignias();
  }
}
