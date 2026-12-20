//package ar.edu.utn.frba.ddsi.logistica.services;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.never;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//
//import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaCreateRequest;
//import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaTrasladoBatchRequest;
//import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaEntregadaRequest;
//import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaFallidaRequest;
//import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaResponse;
//import ar.edu.utn.frba.ddsi.logistica.events.publishers.EntregaEventPublisher;
//import ar.edu.utn.frba.ddsi.logistica.exceptions.ResourceNotFoundException;
//import ar.edu.utn.frba.ddsi.logistica.mappers.EntregaMapper;
//import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
//import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
//import ar.edu.utn.frba.ddsi.logistica.entities.entregas.EstadoEntrega;
//import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Destino;
//import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Ubicacion;
//import ar.edu.utn.frba.ddsi.logistica.repositories.EntregasRepository;
//import ar.edu.utn.frba.ddsi.logistica.services.impl.EntregasServiceImpl;
//import java.util.List;
//import java.util.Optional;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//@ExtendWith(MockitoExtension.class)
//@DisplayName("Pruebas Unitarias del Service: EntregasServiceImpl")
//public class EntregasServiceImplTest {
//
//  @Mock
//  private EntregasRepository entregasRepository;
//
//  @Mock
//  private EntregaMapper entregaMapper;
//
//  @Mock
//  private EntregaEventPublisher entregaEventPublisher;
//
//  private EntregasServiceImpl entregasServiceImpl;
//
//  private Entrega entrega;
//
//  private Camion camion;
//
//  private EntregaResponse entregaResponse;
//
//  private static final String TRACKING_BASE_URL = "http://localhost:8080/seguimiento";
//
//  @BeforeEach
//  void setUp() {
//    entregasServiceImpl = new EntregasServiceImpl(entregasRepository, entregaMapper, entregaEventPublisher, TRACKING_BASE_URL);
//
//    Ubicacion ubicacion = new Ubicacion(-34.5985, -58.4201, "Av. Corrientes 1234, CABA");
//    Destino destino = new Destino("BENEF-001", ubicacion);
//    camion = new Camion("AB123CD", 1500.0, 12.0, 2.5);
//    entrega = new Entrega("DON-001", "DONANTE-001", destino, 500.0, 5.0);
//    entregaResponse = new EntregaResponse("ENT-001", "DON-001", "DONANTE-001", null, EstadoEntrega.PENDIENTE, 500.0, 5.0);
//  }
//
//  /*<---------------------------------------------------------------------------------------------------------------->*/
//
//  @Test
//  @DisplayName("Debe crear una entrega correctamente")
//  void crearEntregaExito() {
//    EntregaCreateRequest req = new EntregaCreateRequest("DON-001", "DONANTE-001", null, 500.0, 5.0);
//
//    when(entregaMapper.toEntity(req)).thenReturn(entrega);
//    when(entregasRepository.save(entrega)).thenReturn(entrega);
//    when(entregaMapper.toResponse(entrega)).thenReturn(entregaResponse);
//
//    EntregaResponse response = entregasServiceImpl.crearEntrega(req);
//
//    assertNotNull(response);
//    assertEquals("ENT-001", response.id());
//    verify(entregasRepository).save(entrega);
//  }
//
//  @Test
//  @DisplayName("Debe obtener una entrega por ID con éxito")
//  void obtenerEntregaPorIdExito() {
//    when(entregasRepository.findById("ENT-001")).thenReturn(Optional.of(entrega));
//    when(entregaMapper.toResponse(entrega)).thenReturn(entregaResponse);
//
//    EntregaResponse response = entregasServiceImpl.obtenerEntregaPorId("ENT-001");
//
//    assertNotNull(response);
//    assertEquals("ENT-001", response.id());
//    verify(entregasRepository).findById("ENT-001");
//  }
//
//  @Test
//  @DisplayName("Debe lanzar ResourceNotFoundException al buscar una entrega inexistente por ID")
//  void obtenerEntregaPorIdNoEncontrada() {
//    when(entregasRepository.findById("ID-INEXISTENTE")).thenReturn(Optional.empty());
//
//    assertThrows(
//        ResourceNotFoundException.class,
//        () -> entregasServiceImpl.obtenerEntregaPorId("ID-INEXISTENTE")
//    );
//    verify(entregaMapper, never()).toResponse(any());
//  }
//
//  @Test
//  @DisplayName("Debe obtener todas las entregas mapeadas a DTO")
//  void obtenerEntregasExitoPorId() {
//    when(entregasRepository.findAll()).thenReturn(List.of(entrega));
//    when(entregaMapper.toResponse(entrega)).thenReturn(entregaResponse);
//
//    List<EntregaResponse> responses = entregasServiceImpl.obtenerEntregas();
//
//    assertNotNull(responses);
//    assertEquals(1, responses.size());
//    assertEquals("ENT-001", responses.getFirst().id());
//    verify(entregasRepository).findAll();
//  }
//
//  @Test
//  @DisplayName("Debe registrar traslado de entrega y publicar evento con URL de mapa")
//  void registrarTrasladoEntregaExito() {
//    entrega.enviarAPlanificar();
//    entrega.prepararParaEntrega(camion);
//
//    EntregaTrasladoBatchRequest req = new EntregaTrasladoBatchRequest("AB123CD");
//
//    when(entregasRepository.findById("ENT-001")).thenReturn(Optional.of(entrega));
//    when(entregasRepository.save(entrega)).thenReturn(entrega);
//
//    entregasServiceImpl.registrarTrasladoEntrega("ENT-001", req);
//
//    assertEquals(EstadoEntrega.EN_TRASLADO, entrega.getEstadoEntrega());
//    verify(entregasRepository).save(entrega);
//    verify(entregaEventPublisher).publicarTrasladoEntrega(entrega, TRACKING_BASE_URL + "/ENT-001");
//  }
//
//  @Test
//  @DisplayName("Debe registrar éxito de entrega y publicar evento con fotos comprobantes")
//  void registrarExitoEntregaExito() {
//    entrega.enviarAPlanificar();
//    entrega.prepararParaEntrega(camion);
//    entrega.iniciarRuta("AB123CD");
//
//    List<String> fotos = List.of("https://s3.com/foto1.jpg");
//    EntregaEntregadaRequest req = new EntregaEntregadaRequest(fotos);
//
//    when(entregasRepository.findById("ENT-001")).thenReturn(Optional.of(entrega));
//    when(entregasRepository.save(entrega)).thenReturn(entrega);
//
//    entregasServiceImpl.registrarExitoEntrega("ENT-001", req);
//
//    assertEquals(EstadoEntrega.ENTREGADA, entrega.getEstadoEntrega());
//    verify(entregasRepository).save(entrega);
//    verify(entregaEventPublisher).publicarExitoEntrega(entrega, fotos);
//  }
//
//  @Test
//  @DisplayName("Debe registrar fallo de entrega y publicar evento con el motivo")
//  void registrarFalloEntregaExito() {
//    entrega.enviarAPlanificar();
//    entrega.prepararParaEntrega(camion);
//    entrega.iniciarRuta("AB123CD");
//
//    EntregaFallidaRequest req = new EntregaFallidaRequest("Beneficiario no encontrado");
//
//    when(entregasRepository.findById("ENT-001")).thenReturn(Optional.of(entrega));
//    when(entregasRepository.save(entrega)).thenReturn(entrega);
//
//    entregasServiceImpl.registrarFalloEntrega("ENT-001", req);
//
//    assertEquals(EstadoEntrega.NO_RECIBIDA, entrega.getEstadoEntrega());
//    verify(entregasRepository).save(entrega);
//    verify(entregaEventPublisher).publicarFalloEntrega(entrega, "Beneficiario no encontrado");
//  }
//
//  @Test
//  @DisplayName("Debe lanzar ResourceNotFoundException al registrar evento sobre entrega inexistente")
//  void registrarTrasladoEntregaNoEncontrada() {
//    EntregaTrasladoBatchRequest request = new EntregaTrasladoBatchRequest("AB123CD");
//
//    when(entregasRepository.findById("ID-INEXISTENTE")).thenReturn(Optional.empty());
//
//    assertThrows(
//        ResourceNotFoundException.class,
//        () -> entregasServiceImpl.registrarTrasladoEntrega("ID-INEXISTENTE", request)
//    );
//
//    verify(entregasRepository, never()).save(any());
//    verify(entregaEventPublisher, never()).publicarTrasladoEntrega(any(), any());
//  }
//}