package ar.edu.utn.frba.ddsi.donaciones.services.Impl;

import ar.edu.utn.frba.ddsi.donaciones.dtos.asignaciones.propuestaAsignacion.AceptarPropuestaAsignacionRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.asignaciones.propuestaAsignacion.PropuestaAsignacionResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.EstadoAsignacion;
import ar.edu.utn.frba.ddsi.donaciones.events.publishers.DonacionSegmentadaEventPublisher;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.donaciones.mappers.PropuestaAsignacionMapper;
import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.NecesidadSugerida;
import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.PropuestaAsignacion;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;
import ar.edu.utn.frba.ddsi.donaciones.repositories.DonacionesSegmentadasRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.PropuestasAsignacionRepository;
import ar.edu.utn.frba.ddsi.donaciones.services.PropuestasAsignacionService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PropuestasAsignacionServiceImpl implements PropuestasAsignacionService {
  private final PropuestasAsignacionRepository propuestasAsignacionRepository;
  private final DonacionesSegmentadasRepository donacionesSegmentadasRepository;
  private final PropuestaAsignacionMapper propuestaAsignacionMapper;
  private final DonacionSegmentadaEventPublisher donacionSegmentadaEventPublisher;

  public PropuestasAsignacionServiceImpl(
      PropuestasAsignacionRepository propuestasAsignacionRepository,
      DonacionesSegmentadasRepository donacionesSegmentadasRepository,
      PropuestaAsignacionMapper propuestaAsignacionMapper,
      DonacionSegmentadaEventPublisher donacionSegmentadaEventPublisher
  ) {
    this.propuestasAsignacionRepository = propuestasAsignacionRepository;
    this.donacionesSegmentadasRepository = donacionesSegmentadasRepository;
    this.propuestaAsignacionMapper = propuestaAsignacionMapper;
    this.donacionSegmentadaEventPublisher = donacionSegmentadaEventPublisher;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional(readOnly = true)
  public PropuestaAsignacionResponse obtenerPropuestaAsignacionPorId(String id) {
    return propuestasAsignacionRepository.findById(id)
        .map(propuestaAsignacionMapper::toResponse)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró propuesta con ID: " + id));
  }

  @Override
  @Transactional(readOnly = true)
  public Page<PropuestaAsignacionResponse> obtenerPropuestasAsignacion(EstadoAsignacion estado, Pageable pageable) {
    Page<PropuestaAsignacion> propuestasAsignaciones = (estado != null)
        ? propuestasAsignacionRepository.findByEstado(estado, pageable)
        : propuestasAsignacionRepository.findAll(pageable);
    return propuestasAsignaciones.map(propuestaAsignacionMapper::toResponse);
  }

  @Override
  @Transactional
  public PropuestaAsignacionResponse aceptarPropuestaAsignacionPorId(String id, AceptarPropuestaAsignacionRequest req) {
    PropuestaAsignacion propuestaAsignacion = propuestasAsignacionRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró propuesta con ID: " + id));
    NecesidadSugerida necesidadSugerida = propuestaAsignacion.getNecesidadesSugeridas().stream()
        .filter(ns -> ns.getId().equals(req.necesidadSugeridaId()))
        .findFirst()
        .orElseThrow(() -> new ResourceNotFoundException("La necesidad no pertenece a la propuesta."));
    propuestaAsignacion.aceptar(necesidadSugerida);
    DonacionSegmentada donacionSegmentada = propuestaAsignacion.getDonacionSegmentada();
    donacionSegmentada.asignar(necesidadSugerida.getNecesidad());
    donacionesSegmentadasRepository.save(donacionSegmentada);
    PropuestaAsignacion propuestaAsignacionGuardada = propuestasAsignacionRepository.save(propuestaAsignacion);
    donacionSegmentadaEventPublisher.publicarDonacionAsignada(donacionSegmentada);
    return propuestaAsignacionMapper.toResponse(propuestaAsignacionGuardada);
  }
}
