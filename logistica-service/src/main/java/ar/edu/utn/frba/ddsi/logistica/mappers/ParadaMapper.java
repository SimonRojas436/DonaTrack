package ar.edu.utn.frba.ddsi.logistica.mappers;

import ar.edu.utn.frba.ddsi.logistica.dtos.paradas.ParadaCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.paradas.ParadaResponse;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import ar.edu.utn.frba.ddsi.logistica.entities.rutas.Parada;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ParadaMapper {

  @Mapping(target = "fechaLlegadaEstimada", source = "request.llegadaEstimada")
  @Mapping(target = "entrega", source = "entrega")
  Parada toEntity(ParadaCreateRequest request, Entrega entrega);

  @Mapping(target = "llegadaEstimada", source = "fechaLlegadaEstimada")
  @Mapping(target = "entregaId", source = "entrega.id")
  ParadaResponse toResponse(Parada entity);

  default LocalDateTime map(Instant instant) {
    return instant == null ? null : LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
  }

  default Instant map(LocalDateTime localDateTime) {
    return localDateTime == null ? null : localDateTime.atZone(ZoneId.systemDefault()).toInstant();
  }
}
