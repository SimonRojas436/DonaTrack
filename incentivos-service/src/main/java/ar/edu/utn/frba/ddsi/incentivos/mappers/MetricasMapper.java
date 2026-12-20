package ar.edu.utn.frba.ddsi.incentivos.mappers;

import ar.edu.utn.frba.ddsi.incentivos.dtos.metricas.MetricasAcumuladasResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.metricas.MetricasMensualesResponse;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import java.time.YearMonth;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MetricasMapper {

  @Mapping(source = "donante.id", target = "donanteId")
  @Mapping(source = "periodo", target = "periodo")
  @Mapping(source = "cantidadDonaciones", target = "cantidadDonaciones")
  @Mapping(source = "beneficiariosAyudados", target = "cantidadBeneficiariosAyudados")
  MetricasMensualesResponse toMensualesResponse(Donante donante, YearMonth periodo, int cantidadDonaciones, int beneficiariosAyudados);

  @Mapping(source = "donante.id", target = "donanteId")
  @Mapping(source = "totalDonaciones", target = "totalHistoricoDonaciones")
  @Mapping(source = "beneficiariosAyudados", target = "totalBeneficiariosAyudados")
  MetricasAcumuladasResponse toAcumuladasResponse(Donante donante, int totalDonaciones, int beneficiariosAyudados);
}
