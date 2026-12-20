package ar.edu.utn.frba.ddsi.notificaciones.mappers;

import ar.edu.utn.frba.ddsi.notificaciones.dtos.destinatarios.DestinatarioCreateRequest;
import ar.edu.utn.frba.ddsi.notificaciones.dtos.destinatarios.DestinatarioResponse;
import ar.edu.utn.frba.ddsi.notificaciones.dtos.mediosContacto.MedioContactoDTO;
import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.mediosContacto.MedioContacto;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.BeneficiarioCreadoEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.CredencialesGeneradasEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.DonanteCreadoEvent;
import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.Destinatario;
import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.mediosContacto.TipoContacto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DestinatarioMapper {

  default Destinatario toEntity(DestinatarioCreateRequest req) {
    if (req == null) return null;
    Destinatario destinatario = new Destinatario(req.id(), req.usuarioId(), req.destinatario(), req.email(), req.telefono(), req.tipoContactoPredeterminado());
    destinatario.agregarMediosContactoAdicionales(req.correosRepresentantes(), TipoContacto.EMAIL);
    return destinatario;
  }

  DestinatarioResponse toResponse(Destinatario destinatario);

  MedioContactoDTO toDto(MedioContacto medioContacto);

  /*<---------------------------------------------------------------------------------------------------------------->*/

  default DestinatarioCreateRequest toRequest(DonanteCreadoEvent event) {
    TipoContacto tipoContacto = event.medioContactoPredeterminado() != null
        ? TipoContacto.valueOf(event.medioContactoPredeterminado().toUpperCase())
        : TipoContacto.EMAIL;
    return new DestinatarioCreateRequest(event.donanteId(), event.usuarioId(), event.nombre(), event.email(), event.telefono(), tipoContacto, event.correosRepresentantes());
  }

  default DestinatarioCreateRequest toRequest(CredencialesGeneradasEvent event) {
    return new DestinatarioCreateRequest(event.donanteId(), event.usuarioId(), event.nombre(), event.email(), event.telefono(), TipoContacto.EMAIL, null);
  }

  default DestinatarioCreateRequest toRequest(BeneficiarioCreadoEvent event) {
    return new DestinatarioCreateRequest(event.beneficiarioId(), event.usuarioId(), event.razonSocial(), event.email(), event.telefono(), TipoContacto.EMAIL, event.correosRepresentantes());
  }
}
