package ar.edu.utn.frba.ddsi.incentivos.mappers;

import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.MisionCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.MisionProgresoResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.MisionResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.SecuenciaMisionesResponse;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Progreso;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Insignia;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Mision;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.TipoMisionFactory;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {InsigniaMapper.class, TipoMisionFactory.class})
public interface MisionMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "nombre", source = "req.nombre")
  @Mapping(target = "descripcion", source = "req.descripcion")
  @Mapping(target = "objetivo", source = "req.objetivo")
  @Mapping(target = "tipoMision", source = "req.tipo")
  @Mapping(target = "insignia", source = "insignia")
  @Mapping(target = "siguienteMision", source = "siguienteMision")
  Mision toEntity(MisionCreateRequest req, Insignia insignia, Mision siguienteMision);

  MisionResponse toResponse(Mision mision);

  List<MisionResponse> toResponseList(List<Mision> misiones);

  @Mapping(source = "donante.id", target = "donanteId")
  @Mapping(source = "mision", target = "mision")
  @Mapping(source = "mision.objetivo", target = "objetivo")
  @Mapping(source = "fechaHoraUltimaModificacion", target = "fechaUltimaModificacion")
  @Mapping(source = "fechaHoraCompletado", target = "fechaCompletado")
  MisionProgresoResponse toProgresoResponse(Progreso progreso);

  @Mapping(source = "misionAnterior", target = "misionAnterior")
  @Mapping(source = "progresoActual", target = "misionActual")
  @Mapping(source = "misionSiguiente", target = "misionSiguiente")
  SecuenciaMisionesResponse toSecuenciaResponse(
      Mision misionAnterior,
      Progreso progresoActual,
      Mision misionSiguiente
  );

  default LocalDate map(LocalDateTime localDateTime) {
    return localDateTime != null ? localDateTime.toLocalDate() : null;
  }
}
