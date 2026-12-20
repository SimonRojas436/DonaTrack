package ar.edu.utn.frba.ddsi.donaciones.services;

import ar.edu.utn.frba.ddsi.donaciones.dtos.asignaciones.propuestaAsignacion.AceptarPropuestaAsignacionRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.asignaciones.propuestaAsignacion.PropuestaAsignacionResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.EstadoAsignacion;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PropuestasAsignacionService {

  PropuestaAsignacionResponse obtenerPropuestaAsignacionPorId(String id);

  Page<PropuestaAsignacionResponse> obtenerPropuestasAsignacion(EstadoAsignacion estado, Pageable pageable);

  PropuestaAsignacionResponse aceptarPropuestaAsignacionPorId(String id, AceptarPropuestaAsignacionRequest req);
}
