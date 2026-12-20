package ar.edu.utn.frba.ddsi.logistica.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import ar.edu.utn.frba.ddsi.logistica.adapters.GeneradorRutasAdapter;
import ar.edu.utn.frba.ddsi.logistica.dtos.paradas.ParadaCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.planificaciones.PlanificacionResponse;
import ar.edu.utn.frba.ddsi.logistica.dtos.planificaciones.PlanificacionResultRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.rutas.RutaCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.logistica.mappers.ParadaMapper;
import ar.edu.utn.frba.ddsi.logistica.mappers.PlanificacionMapper;
import ar.edu.utn.frba.ddsi.logistica.mappers.RutaMapper;
import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.EstadoEntrega;
import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Destino;
import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Ubicacion;
import ar.edu.utn.frba.ddsi.logistica.entities.planificaciones.EstadoPlanificacion;
import ar.edu.utn.frba.ddsi.logistica.entities.planificaciones.Planificacion;
import ar.edu.utn.frba.ddsi.logistica.entities.rutas.Parada;
import ar.edu.utn.frba.ddsi.logistica.entities.rutas.Ruta;
import ar.edu.utn.frba.ddsi.logistica.repositories.CamionesRepository;
import ar.edu.utn.frba.ddsi.logistica.repositories.EntregasRepository;
import ar.edu.utn.frba.ddsi.logistica.repositories.PlanificacionRepository;
import ar.edu.utn.frba.ddsi.logistica.repositories.RutasRepository;
import ar.edu.utn.frba.ddsi.logistica.services.impl.PlanificacionServiceImpl;
import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas Unitarias del Service: PlanificacionServiceImpl")
public class PlanificacionServiceImplTest {
  @Mock
  private PlanificacionRepository planificacionRepository;

  @Mock
  private EntregasRepository entregasRepository;

  @Mock
  private CamionesRepository camionesRepository;

  @Mock
  private RutasRepository rutasRepository;

  @Mock
  private PlanificacionMapper planificacionMapper;

  @Mock
  private GeneradorRutasAdapter generadorRutasAdapter;

  @Mock
  private RutaMapper rutaMapper;

  @Mock
  private ParadaMapper paradaMapper;

  @Mock
  private PlanificacionResponse planificacionResponse;

  @Mock
  private Ruta ruta;

  @Mock
  private Parada parada;

  @InjectMocks
  private PlanificacionServiceImpl planificacionServiceImpl;

  private Entrega entrega;

  private Camion camion;

  private Planificacion planificacion;

  @BeforeEach
  void setUp() {
    Ubicacion ubicacion = new Ubicacion(-34.5985, -58.4201, "Av. Corrientes 1234, CABA");
    Destino destino = new Destino("BENEF-001", ubicacion);
    entrega = new Entrega("DON-001", "DONANTE-001", destino, 500.0, 5.0);
    camion = new Camion("AB123CD", 1500.0, 12.0, 2.5);
    planificacion = new Planificacion();
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Test
  @DisplayName("crearPlanificacion debe omitir la ejecución si no hay entregas pendientes")
  void crearPlanificacionSinEntregas() {
    when(entregasRepository.findByEstado(EstadoEntrega.PENDIENTE)).thenReturn(Collections.emptyList());
    when(camionesRepository.findByDisponible(true)).thenReturn(List.of(camion));

    planificacionServiceImpl.crearPlanificacion();

    verify(generadorRutasAdapter, never()).solicitarPlanificacion(any(), any(), any());
    verify(planificacionRepository, never()).save(any());
  }

  @Test
  @DisplayName("crearPlanificacion debe omitir la ejecución si no hay camiones disponibles")
  void crearPlanificacionSinCamiones() {
    when(entregasRepository.findByEstado(EstadoEntrega.PENDIENTE)).thenReturn(List.of(entrega));
    when(camionesRepository.findByDisponible(true)).thenReturn(Collections.emptyList());

    planificacionServiceImpl.crearPlanificacion();

    verify(generadorRutasAdapter, never()).solicitarPlanificacion(any(), any(), any());
    verify(planificacionRepository, never()).save(any());
  }

  @Test
  @DisplayName("crearPlanificacion debe enviar el lote al generador de rutas con éxito")
  void crearPlanificacionExito() {
    when(entregasRepository.findByEstado(EstadoEntrega.PENDIENTE)).thenReturn(List.of(entrega));
    when(camionesRepository.findByDisponible(true)).thenReturn(List.of(camion));
    when(planificacionRepository.save(any(Planificacion.class))).thenReturn(planificacion);

    planificacionServiceImpl.crearPlanificacion();

    verify(generadorRutasAdapter).solicitarPlanificacion(eq(planificacion.getId()), anyList(), anyList());
    verify(camionesRepository).saveAll(anyList());
    verify(planificacionRepository, times(2)).save(any(Planificacion.class));
  }

  @Test
  @DisplayName("crearPlanificacion debe rebotar entregas y marcar fallida si falla la comunicación con el generador")
  void crearPlanificacionFalloGenerador() {
    when(entregasRepository.findByEstado(EstadoEntrega.PENDIENTE)).thenReturn(List.of(entrega));
    when(camionesRepository.findByDisponible(true)).thenReturn(List.of(camion));
    
    when(planificacionRepository.save(any(Planificacion.class)))
        .thenAnswer(invocation -> invocation.getArgument(0));

    doThrow(new RuntimeException("Error adapter")).when(generadorRutasAdapter)
        .solicitarPlanificacion(any(), any(), any());

    planificacionServiceImpl.crearPlanificacion();

    assertEquals(EstadoEntrega.PENDIENTE, entrega.getEstadoEntrega());
    verify(entregasRepository, times(2)).saveAll(anyList());
    verify(planificacionRepository, times(2)).save(any(Planificacion.class));
  }

  @Test
  @DisplayName("obtenerPlanificacionPorId debe retornar DTO cuando existe")
  void obtenerPlanificacionPorIdExito() {
    when(planificacionRepository.findById("PLAN-001")).thenReturn(Optional.of(planificacion));
    when(planificacionMapper.toResponse(planificacion)).thenReturn(planificacionResponse);

    PlanificacionResponse response = planificacionServiceImpl.obtenerPlanificacionPorId("PLAN-001");

    assertNotNull(response);
    assertEquals(planificacionResponse, response);
  }

  @Test
  @DisplayName("obtenerPlanificacionPorId debe lanzar ResourceNotFoundException si no existe")
  void obtenerPlanificacionPorIdNoEncontrada() {
    when(planificacionRepository.findById("ID-INEXISTENTE")).thenReturn(Optional.empty());

    assertThrows(
        ResourceNotFoundException.class,
        () -> planificacionServiceImpl.obtenerPlanificacionPorId("ID-INEXISTENTE")
    );
  }

  @Test
  @DisplayName("obtenerPlanificaciones debe retornar lista de planificaciones mapeadas")
  void obtenerPlanificacionesExito() {
    when(planificacionRepository.findAll()).thenReturn(List.of(planificacion));
    when(planificacionMapper.toResponse(planificacion)).thenReturn(planificacionResponse);

    List<PlanificacionResponse> responses = planificacionServiceImpl.obtenerPlanificaciones();

    assertEquals(1, responses.size());
    verify(planificacionRepository).findAll();
  }

  @Test
  @DisplayName("procesarPlanificacion debe lanzar ResourceNotFoundException si la solicitud no existe")
  void procesarPlanificacionSolicitudInexistente() {
    PlanificacionResultRequest req = new PlanificacionResultRequest("REQ-404", true, List.of(), List.of());

    when(planificacionRepository.findById("REQ-404")).thenReturn(Optional.empty());

    assertThrows(
        ResourceNotFoundException.class,
        () -> planificacionServiceImpl.procesarPlanificacion(req)
    );
  }

  @Test
  @DisplayName("procesarPlanificacion exitosa debe completar planificación, procesar rutas y rebotar no asignadas")
  void procesarPlanificacionExitosaConRutas() {
    planificacion.iniciar();

    ReflectionTestUtils.setField(camion, "id", "CAM-001");
    ReflectionTestUtils.setField(entrega, "id", "ENT-001");

    Instant ahora = Instant.now();
    ParadaCreateRequest paradaReq = new ParadaCreateRequest(1, "ENT-001", ahora);

    RutaCreateRequest rutaReq = new RutaCreateRequest("CAM-001", "RUTA-001", ahora, ahora.plusSeconds(3600), 50.0, 60, List.of(paradaReq));

    PlanificacionResultRequest resultReq = new PlanificacionResultRequest("REQ-001", true, List.of(rutaReq), List.of("ENT-UNASSIGNED"));

    entrega.enviarAPlanificar();
    Entrega entregaNoAsignada = new Entrega("DON-002", "DONANTE-002", entrega.getDestino(), 100.0, 1.0);
    entregaNoAsignada.enviarAPlanificar();

    when(planificacionRepository.findById("REQ-001")).thenReturn(Optional.of(planificacion));
    when(camionesRepository.findAllById(any())).thenReturn(List.of(camion));
    when(entregasRepository.findAllById(List.of("ENT-001"))).thenReturn(List.of(entrega));
    when(entregasRepository.findAllById(List.of("ENT-UNASSIGNED"))).thenReturn(List.of(entregaNoAsignada));
    when(paradaMapper.toEntity(any(), any())).thenReturn(parada);
    when(rutaMapper.toEntity(any(), any(), any())).thenReturn(ruta);

    planificacionServiceImpl.procesarPlanificacion(resultReq);

    assertEquals(EstadoPlanificacion.COMPLETADA, planificacion.getEstado());
    assertEquals(EstadoEntrega.LISTA_PARA_ENTREGAR, entrega.getEstadoEntrega());
    assertEquals(EstadoEntrega.PENDIENTE, entregaNoAsignada.getEstadoEntrega());
    verify(rutasRepository).saveAll(anyList());
    verify(planificacionRepository).save(planificacion);
  }

  @Test
  @DisplayName("procesarPlanificacion fallida debe marcar la planificación como FALLIDA y rebotar entregas no asignadas")
  void procesarPlanificacionFallida() {
    planificacion.iniciar();

    PlanificacionResultRequest resultReq = new PlanificacionResultRequest("REQ-001", false, List.of(), List.of("ENT-UNASSIGNED"));

    entrega.enviarAPlanificar();

    when(planificacionRepository.findById("REQ-001")).thenReturn(Optional.of(planificacion));
    when(entregasRepository.findAllById(List.of("ENT-UNASSIGNED"))).thenReturn(List.of(entrega));

    planificacionServiceImpl.procesarPlanificacion(resultReq);

    assertEquals(EstadoPlanificacion.FALLIDA, planificacion.getEstado());
    assertEquals(EstadoEntrega.PENDIENTE, entrega.getEstadoEntrega());
    verify(entregasRepository).saveAll(List.of(entrega));
    verify(planificacionRepository).save(planificacion);
  }
}