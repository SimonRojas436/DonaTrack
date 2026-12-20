package ar.edu.utn.frba.ddsi.incentivos.controllers;

import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.MisionCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.MisionResponse;
import ar.edu.utn.frba.ddsi.incentivos.services.MisionesService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-incentivos/misiones")
public class MisionesController {
  private final MisionesService misionesService;

  public MisionesController(
      MisionesService misionesService
  ) {
    this.misionesService = misionesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<MisionResponse> crearMision(
      @Valid @RequestBody MisionCreateRequest misionCreateRequest
  ) {
    MisionResponse misionResponse = misionesService.crearMision(misionCreateRequest);
    return ResponseEntity.status(HttpStatus.CREATED).body(misionResponse);
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE')")
  public ResponseEntity<MisionResponse> obtenerMisionPorId(@PathVariable String id) {
    MisionResponse misionResponse = misionesService.obtenerMisionPorId(id);
    return ResponseEntity.status(HttpStatus.OK).body(misionResponse);
  }

  @GetMapping
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE')")
  public ResponseEntity<List<MisionResponse>> obtenerMisiones() {
    List<MisionResponse> misionResponses = misionesService.obtenerMisiones();
    return ResponseEntity.status(HttpStatus.OK).body(misionResponses);
  }
}
