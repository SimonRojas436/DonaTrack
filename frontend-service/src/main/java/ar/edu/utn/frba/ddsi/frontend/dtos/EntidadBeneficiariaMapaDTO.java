package ar.edu.utn.frba.ddsi.frontend.dtos;

import java.util.List;

public record EntidadBeneficiariaMapaDTO(
    String id,
    String razonSocial,
    String direccion,
    double latitud,
    double longitud,
    List<NecesidadSimpleDTO> necesidades
) {}
