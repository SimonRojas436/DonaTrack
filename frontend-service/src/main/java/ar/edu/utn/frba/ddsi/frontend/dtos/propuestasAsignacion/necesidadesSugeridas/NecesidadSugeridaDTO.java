package ar.edu.utn.frba.ddsi.frontend.dtos.propuestasAsignacion.necesidadesSugeridas;

public record NecesidadSugeridaDTO(
    String id,
    String necesidadId,
    String razonSocialBeneficiario,
    String descripcionNecesidad,
    double score,
    String tipoAlgoritmoAsignacion,
    boolean seleccionada
) {}
