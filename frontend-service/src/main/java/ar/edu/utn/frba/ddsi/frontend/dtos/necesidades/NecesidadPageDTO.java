package ar.edu.utn.frba.ddsi.frontend.dtos.necesidades;

import java.util.List;

public record NecesidadPageDTO (
  List<NecesidadDTO> content,
  int number,
  int size,
  long totalElements,
  int totalPages,
  boolean first,
  boolean last
) {}
