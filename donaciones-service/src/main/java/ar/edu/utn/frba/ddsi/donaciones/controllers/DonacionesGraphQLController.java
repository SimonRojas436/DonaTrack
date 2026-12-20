package ar.edu.utn.frba.ddsi.donaciones.controllers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.graphql.DonacionFilterInput;
import ar.edu.utn.frba.ddsi.donaciones.dtos.graphql.DonacionGqlResponse;
import ar.edu.utn.frba.ddsi.donaciones.services.DonacionesSegmentadasService;
import java.util.List;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class DonacionesGraphQLController {
  private final DonacionesSegmentadasService donacionesSegmentadasService;

  public DonacionesGraphQLController(
      DonacionesSegmentadasService donacionesSegmentadasService
  ) {
    this.donacionesSegmentadasService = donacionesSegmentadasService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @QueryMapping("donaciones")
  public List<DonacionGqlResponse> donaciones(
      @Argument DonacionFilterInput filter,
      @Argument Integer limit
  ) {
    return donacionesSegmentadasService.buscarDonacionesConFiltros(filter, limit);
  }

  @QueryMapping("donacion")
  public DonacionGqlResponse donacion(@Argument String id) {
    return donacionesSegmentadasService.obtenerDonacionGraphQLPorId(id);
  }
}
