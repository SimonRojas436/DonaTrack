package ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios;

import java.util.List;

public record BeneficiarioPageDTO(
    List<BeneficiarioDTO> content,
    int number,
    int size,
    long totalElements,
    int totalPages,
    boolean first,
    boolean last
) {}
