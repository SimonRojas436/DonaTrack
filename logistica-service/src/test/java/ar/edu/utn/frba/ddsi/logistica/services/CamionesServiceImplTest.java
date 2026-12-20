package ar.edu.utn.frba.ddsi.logistica.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionResponse;
import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionTrackingInput;
import ar.edu.utn.frba.ddsi.logistica.exceptions.DataConflictException;
import ar.edu.utn.frba.ddsi.logistica.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.logistica.mappers.CamionMapper;
import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import ar.edu.utn.frba.ddsi.logistica.repositories.CamionesRepository;
import ar.edu.utn.frba.ddsi.logistica.services.impl.CamionesServiceImpl;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas Unitarias del Service: CamionesServiceImpl")
public class CamionesServiceImplTest {

  @Mock
  private CamionesRepository camionesRepository;

  @Mock
  private CamionMapper camionMapper;

  @InjectMocks
  private CamionesServiceImpl camionesService;

  private Camion camion;

  private CamionResponse camionResponse;

  @BeforeEach
  void setUp() {
    camion = new Camion("AB123CD", 1500.0, 12.0, 2.5);
    camionResponse = new CamionResponse("CAM-001", "AB123CD", 1500.0, 12.0, 2.5, true);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Test
  @DisplayName("Debe crear un camión correctamente cuando la patente no está duplicada")
  void crearCamionExito() {
    CamionCreateRequest req = new CamionCreateRequest("AB123CD", 1500.0, 12.0, 2.5);

    when(camionesRepository.findByPatente("AB123CD")).thenReturn(Optional.empty());
    when(camionMapper.toEntity(req)).thenReturn(camion);
    when(camionesRepository.save(camion)).thenReturn(camion);
    when(camionMapper.toResponse(camion)).thenReturn(camionResponse);

    CamionResponse response = camionesService.crearCamion(req);

    assertNotNull(response);
    assertEquals("AB123CD", response.patente());
    verify(camionesRepository).findByPatente("AB123CD");
    verify(camionesRepository).save(camion);
  }

  @Test
  @DisplayName("Debe lanzar 'DataConflictException' al crear camión si la patente ya existe")
  void crearCamionPatenteDuplicada() {
    CamionCreateRequest req = new CamionCreateRequest("AB123CD", 1500.0, 12.0, 2.5);

    when(camionesRepository.findByPatente("AB123CD")).thenReturn(Optional.of(camion));

    assertThrows(
        DataConflictException.class,
        () -> camionesService.crearCamion(req)
    );
    verify(camionesRepository, never()).save(any());
  }

  @Test
  @DisplayName("Debe obtener un camión por ID correctamente")
  void obtenerCamionExito() {
    when(camionesRepository.findById("CAM-001")).thenReturn(Optional.of(camion));
    when(camionMapper.toResponse(camion)).thenReturn(camionResponse);

    CamionResponse response = camionesService.obtenerCamion("CAM-001");

    assertNotNull(response);
    assertEquals("CAM-001", response.id());
    verify(camionesRepository).findById("CAM-001");
  }

  @Test
  @DisplayName("Debe lanzar 'ResourceNotFoundException' al buscar un camión inexistente")
  void obtenerCamionNoEncontrado() {
    when(camionesRepository.findById("ID-INEXISTENTE")).thenReturn(Optional.empty());

    assertThrows(
        ResourceNotFoundException.class,
        () -> camionesService.obtenerCamion("ID-INEXISTENTE")
    );
  }

  @Test
  @DisplayName("Debe listar todos los camiones mapeados a DTO")
  void obtenerCamionesExito() {
    when(camionesRepository.findAll()).thenReturn(List.of(camion));
    when(camionMapper.toResponse(camion)).thenReturn(camionResponse);

    List<CamionResponse> response = camionesService.obtenerCamiones();

    assertEquals(1, response.size());
    assertEquals("AB123CD", response.getFirst().patente());
    verify(camionesRepository).findAll();
  }

  @Test
  @DisplayName("Debe actualizar la ubicación GPS de un camión existente")
  void actualizarUbicacionCamionExito() {
    LocalDateTime ahora = LocalDateTime.now();
    CamionTrackingInput camionTrackingInput = new CamionTrackingInput(-34.5985, -58.4201, ahora);

    when(camionesRepository.findById("CAM-001")).thenReturn(Optional.of(camion));
    when(camionesRepository.save(camion)).thenReturn(camion);

    camionesService.actualizarUbicacionCamion("CAM-001", camionTrackingInput);

    assertEquals(-34.5985, camion.getLatitudActual());
    assertEquals(-58.4201, camion.getLongitudActual());
    verify(camionesRepository).save(camion);
  }
}
