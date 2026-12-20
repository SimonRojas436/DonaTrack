package ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesTotales;

import ar.edu.utn.frba.ddsi.donaciones.dtos.bienes.BienCreateRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record DonacionTotalCreateRequest(

  @NotNull(message = "El ID del donante es obligatorio")
  String donanteId,

  @NotBlank(message = "La descripción de la donación es obligatoria")
  String descripcion,

  @NotNull(message = "La lista de bienes no puede ser nula")
  List<@Valid BienCreateRequest> bienes
) {}
