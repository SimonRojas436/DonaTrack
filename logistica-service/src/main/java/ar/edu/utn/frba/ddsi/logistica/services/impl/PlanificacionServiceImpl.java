package ar.edu.utn.frba.ddsi.logistica.services.impl;

import ar.edu.utn.frba.ddsi.logistica.adapters.GeneradorRutasAdapter;
import ar.edu.utn.frba.ddsi.logistica.dtos.paradas.ParadaCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.planificaciones.PlanificacionResultRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.planificaciones.PlanificacionResponse;
import ar.edu.utn.frba.ddsi.logistica.dtos.rutas.RutaCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.events.publishers.EntregaEventPublisher;
import ar.edu.utn.frba.ddsi.logistica.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.logistica.mappers.ParadaMapper;
import ar.edu.utn.frba.ddsi.logistica.mappers.PlanificacionMapper;
import ar.edu.utn.frba.ddsi.logistica.mappers.RutaMapper;
import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.EstadoEntrega;
import ar.edu.utn.frba.ddsi.logistica.entities.planificaciones.Planificacion;
import ar.edu.utn.frba.ddsi.logistica.entities.rutas.Parada;
import ar.edu.utn.frba.ddsi.logistica.entities.rutas.Ruta;
import ar.edu.utn.frba.ddsi.logistica.repositories.CamionesRepository;
import ar.edu.utn.frba.ddsi.logistica.repositories.EntregasRepository;
import ar.edu.utn.frba.ddsi.logistica.repositories.RutasRepository;
import ar.edu.utn.frba.ddsi.logistica.repositories.PlanificacionRepository;
import ar.edu.utn.frba.ddsi.logistica.services.PlanificacionService;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
public class PlanificacionServiceImpl implements PlanificacionService {
  private final PlanificacionRepository planificacionRepository;
  private final EntregasRepository entregasRepository;
  private final CamionesRepository camionesRepository;
  private final RutasRepository rutasRepository;
  private final PlanificacionMapper planificacionMapper;
  private final GeneradorRutasAdapter generadorRutasAdapter;
  private final RutaMapper rutaMapper;
  private final ParadaMapper paradaMapper;
  private final EntregaEventPublisher entregaEventPublisher;

  public PlanificacionServiceImpl(
      PlanificacionRepository planificacionRepository,
      EntregasRepository entregasRepository,
      CamionesRepository camionesRepository,
      RutasRepository rutasRepository,
      PlanificacionMapper planificacionMapper,
      GeneradorRutasAdapter generadorRutasAdapter,
      RutaMapper rutaMapper,
      ParadaMapper paradaMapper,
      EntregaEventPublisher entregaEventPublisher
  ) {
    this.planificacionRepository = planificacionRepository;
    this.entregasRepository = entregasRepository;
    this.camionesRepository = camionesRepository;
    this.rutasRepository = rutasRepository;
    this.planificacionMapper = planificacionMapper;
    this.generadorRutasAdapter = generadorRutasAdapter;
    this.rutaMapper = rutaMapper;
    this.paradaMapper = paradaMapper;
    this.entregaEventPublisher = entregaEventPublisher;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional
  public void crearPlanificacion() {
    log.info("[PLANIFICACIÓN] [CREACIÓN] Iniciando - Evaluando entregas pendientes y camiones disponibles");

    List<Entrega> entregas = entregasRepository.findByEstado(EstadoEntrega.PENDIENTE);
    List<Camion> camiones = camionesRepository.findByDisponible(true);

    if (entregas.isEmpty() || (camiones.isEmpty())) {
      log.warn("[PLANIFICACIÓN] [CREACIÓN] Omitida - Entregas pendientes: <{}>, Camiones disponibles: <{}>", entregas.size(), camiones.size());
      return;
    }

    List<Entrega> lote = entregas.subList(0, Math.min(100, entregas.size()));
    lote.forEach(Entrega::enviarAPlanificar);
    entregasRepository.saveAll(lote);

    Planificacion planificacion = new Planificacion();
    planificacion.iniciar();
    planificacion = planificacionRepository.save(planificacion);

    log.info("## [PLANIFICACIÓN] [CREACIÓN] Enviando a generador - ID: <{}>, Lote entregas: <{}> (máx 100), Camiones: <{}>", planificacion.getId(), lote.size(), camiones.size());

    try {
      generadorRutasAdapter.solicitarPlanificacion(planificacion.getId(), lote, camiones);
      camiones.forEach(Camion::marcarComoNoDisponible);
      camionesRepository.saveAll(camiones);
    } catch (Exception e) {
      planificacion.fallar();
      lote.forEach(Entrega::rebotarDePlanificacion);
      entregasRepository.saveAll(lote);
    }

    planificacionRepository.save(planificacion);
  }

  @Override
  @Transactional(readOnly = true)
  public PlanificacionResponse obtenerPlanificacionPorId(String id) {
    log.info("[PLANIFICACIÓN] [CONSULTA] Buscando - ID: <{}>", id);
    PlanificacionResponse planificacionResponse = planificacionRepository.findById(id)
        .map(planificacionMapper::toResponse)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró planificación con ID: " + id));
    log.info("[PLANIFICACIÓN] [CONSULTA] Encontrada - ID: <{}>", id);
    return planificacionResponse;
  }

  @Override
  @Transactional(readOnly = true)
  public List<PlanificacionResponse> obtenerPlanificaciones() {
    log.info("[PLANIFICACIÓN] [CONSULTA] Buscando todas las planificaciones");
    List<PlanificacionResponse> planificacionesResponse = planificacionRepository.findAll().stream()
        .map(planificacionMapper::toResponse)
        .toList();
    log.info("[PLANIFICACIÓN] [CONSULTA] Completada - Cantidad: <{}>", planificacionesResponse.size());
    return planificacionesResponse;
  }

  @Async
  @Override
  @Transactional
  public void procesarPlanificacion(PlanificacionResultRequest req) {
    Planificacion planificacion = planificacionRepository.findById(req.requestId())
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró la solicitud: " + req.requestId()));

    if (req.esExitosa()) {
      planificacion.completar();
      Set<String> camionesNoDisponibles = procesarRutasAsignadas(req.rutas());
      procesarElementosNoAsignados(req.entregasNoAsignadasIds(), camionesNoDisponibles);
    } else  {
      planificacion.fallar();
      if (req.entregasNoAsignadasIds() != null && !req.entregasNoAsignadasIds().isEmpty()) {
        List<Entrega> entregasNoAsignadas = entregasRepository.findAllById(req.entregasNoAsignadasIds());
        entregasNoAsignadas.forEach(Entrega::rebotarDePlanificacion);
        entregasRepository.saveAll(entregasNoAsignadas);
      }
    }

    planificacionRepository.save(planificacion);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  private Set<String> procesarRutasAsignadas(List<RutaCreateRequest> req) {
    if (req == null || req.isEmpty()) {
      return Collections.emptySet();
    }

    Map<String, Camion> camionesPorId = camionesRepository.findAllById(req.stream()
            .map(RutaCreateRequest::camionId).toList()).stream()
        .collect(Collectors.toMap(Camion::getId, c -> c));

    Map<String, Entrega> entregasPorId = entregasRepository.findAllById(req.stream()
            .flatMap(r -> r.paradas().stream()).map(ParadaCreateRequest::entregaId)
            .toList()).stream()
        .collect(Collectors.toMap(Entrega::getId, e -> e));

    List<Ruta> rutas = req.stream().map(r -> {
      Camion camion = camionesPorId.get(r.camionId());
      if (camion == null) { throw new ResourceNotFoundException("No se encontró camión con ID: " + r.camionId()); }
      List<Parada> paradas = r.paradas().stream().map(p -> {
        Entrega entrega = entregasPorId.get(p.entregaId());
        if (entrega == null) { throw new ResourceNotFoundException("No se encontró entrega con ID: " + p.entregaId()); }
        entrega.prepararParaEntrega(camion);
        entregaEventPublisher.publicarEntregaPreparada(entrega);
        return paradaMapper.toEntity(p, entrega);
      }).toList();

      return rutaMapper.toEntity(r, camion, paradas);
    }).toList();

    entregasRepository.saveAll(entregasPorId.values().stream().toList());
    rutasRepository.saveAll(rutas);

    return camionesPorId.keySet();
  }

  private void procesarElementosNoAsignados(List<String> unassignedCodes, Set<String> camionesNoDisponibles) {
    if (unassignedCodes != null && !unassignedCodes.isEmpty()) {
      List<Entrega> entregasNoAsignadas = entregasRepository.findAllById(unassignedCodes);
      entregasNoAsignadas.forEach(Entrega::rebotarDePlanificacion);
      entregasRepository.saveAll(entregasNoAsignadas);
    }

    List<Camion> camionesALiberar = camionesRepository.findByDisponible(false).stream()
        .filter(c -> !camionesNoDisponibles.contains(c.getId()))
        .toList();
    camionesALiberar.forEach(Camion::marcarComoDisponible);

    if (!camionesALiberar.isEmpty()) {
      camionesRepository.saveAll(camionesALiberar);
    }
  }
}