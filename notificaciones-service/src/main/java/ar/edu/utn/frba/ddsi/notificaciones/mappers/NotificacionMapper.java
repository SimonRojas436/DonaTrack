package ar.edu.utn.frba.ddsi.notificaciones.mappers;

import ar.edu.utn.frba.ddsi.notificaciones.dtos.notificaciones.NotificacionCreateRequest;
import ar.edu.utn.frba.ddsi.notificaciones.dtos.notificaciones.NotificacionResponse;
import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.Destinatario;
import ar.edu.utn.frba.ddsi.notificaciones.entities.notificaciones.Notificacion;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NotificacionMapper {

  @Mapping(source = "req.asunto", target = "mensaje.asunto")
  @Mapping(source = "req.cuerpo", target = "mensaje.cuerpo")
  @Mapping(source = "destinatario", target = "destinatario")
  @Mapping(source = "destinatario.medioContactoPredeterminado.tipo", target = "tipoContacto")
  @Mapping(source = "destinatario.medioContactoPredeterminado.valor", target = "valorContacto")
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "completada", ignore = true)
  @Mapping(target = "motivoError", ignore = true)
  @Mapping(target = "intentos", ignore = true)
  @Mapping(target = "fechaEmision", ignore = true)
  @Mapping(target = "fechaEnvio", ignore = true)
  Notificacion toEntity(NotificacionCreateRequest req, Destinatario destinatario);

  @Mapping(source = "destinatario.id", target = "destinatarioId")
  @Mapping(source = "mensaje.asunto", target = "asunto")
  @Mapping(source = "mensaje.cuerpo", target = "cuerpo")
  NotificacionResponse toResponse(Notificacion notificacion);
}
