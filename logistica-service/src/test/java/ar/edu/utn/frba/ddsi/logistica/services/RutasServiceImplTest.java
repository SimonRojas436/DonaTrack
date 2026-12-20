package ar.edu.utn.frba.ddsi.logistica.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import ar.edu.utn.frba.ddsi.logistica.dtos.rutas.RutaResponse;
import ar.edu.utn.frba.ddsi.logistica.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.logistica.mappers.RutaMapper;
import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Destino;
import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Ubicacion;
import ar.edu.utn.frba.ddsi.logistica.entities.rutas.Parada;
import ar.edu.utn.frba.ddsi.logistica.entities.rutas.Ruta;
import ar.edu.utn.frba.ddsi.logistica.repositories.RutasRepository;
import ar.edu.utn.frba.ddsi.logistica.services.impl.RutasServiceImpl;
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
@DisplayName("Pruebas Unitarias del Service: RutasServiceImpl")
public class RutasServiceImplTest {

  @Mock
  private RutasRepository rutasRepository;

  @Mock
  private RutaMapper rutaMapper;

  @Mock
  private RutaResponse rutaResponse;

  @InjectMocks
  private RutasServiceImpl rutasServiceImpl;

  private Ruta ruta;

  @BeforeEach
  void setUp() {
    Camion camion = new Camion("AB123CD", 1500.0, 12.0, 2.5);
    Ubicacion ubicacion = new Ubicacion(-34.5985, -58.4201, "Av. Corrientes 1234, CABA");
    Destino destino = new Destino("BENEF-001", ubicacion);
    Entrega entrega = new Entrega("DON-001", "DONANTE-001", destino, 500.0, 5.0);

    LocalDateTime inicio = LocalDateTime.now().plusHours(1);
    LocalDateTime fin = inicio.plusHours(2);
    Parada parada = new Parada(1, entrega, inicio.plusMinutes(30));

    ruta = new Ruta(camion, 45.5, 90, inicio, fin, List.of(parada));
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Test
  @DisplayName("Debe obtener una ruta por ID con éxito")
  void obtenerRutaPorIdExito() {
    when(rutasRepository.findById("RUTA-001")).thenReturn(Optional.of(ruta));
    when(rutaMapper.toResponse(ruta)).thenReturn(rutaResponse);

    RutaResponse response = rutasServiceImpl.obtenerRutaPorId("RUTA-001");

    assertNotNull(response);
    assertEquals(rutaResponse, response);
    verify(rutasRepository).findById("RUTA-001");
    verify(rutaMapper).toResponse(ruta);
  }

  @Test
  @DisplayName("Debe lanzar ResourceNotFoundException al buscar una ruta inexistente por ID")
  void obtenerRutaPorIdNoEncontrada() {
    when(rutasRepository.findById("ID-INEXISTENTE")).thenReturn(Optional.empty());

    assertThrows(
        ResourceNotFoundException.class,
        () -> rutasServiceImpl.obtenerRutaPorId("ID-INEXISTENTE")
    );

    verify(rutasRepository).findById("ID-INEXISTENTE");
    verify(rutaMapper, never()).toResponse(any());
  }

  @Test
  @DisplayName("Debe obtener todas las rutas mapeadas a DTO")
  void obtenerRutasExito() {
    when(rutasRepository.findAll()).thenReturn(List.of(ruta));
    when(rutaMapper.toResponse(ruta)).thenReturn(rutaResponse);

    List<RutaResponse> responses = rutasServiceImpl.obtenerRutas();

    assertNotNull(responses);
    assertEquals(1, responses.size());
    assertEquals(rutaResponse, responses.getFirst());
    verify(rutasRepository).findAll();
    verify(rutaMapper).toResponse(ruta);
  }
}