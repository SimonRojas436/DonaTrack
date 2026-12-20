package ar.edu.utn.frba.ddsi.incentivos;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(MockitoExtension.class)
public class CambiadorCategoriaDonanteTest {
  /*@InjectMocks
  private CambiadorCategoriaDonante cambiador;

  @Mock private CategoriaDonante categoriaBronce;
  @Mock private CategoriaDonante categoriaPlata;
  @Mock private Mision mision1;
  @Mock private Mision mision2;
  @Mock private Progreso progresoMock;

  private Donante donante;

  @BeforeEach
  void setUp() {
    // Inicializamos un donante real. Nace con misionActual = null y categoría Bronce
    donante = new Donante("Santi", new ArrayList<>(), categoriaBronce);
  }

  @Test
  @DisplayName("No debería hacer nada si el progreso de la misión no está completado")
  void evaluarCambioCategoriaNoCompletado() {
    // GIVEN: Le asignamos un progreso inicial para que simule ser un donante en juego
    donante.setMisionActual(new Progreso(mision1));
    when(progresoMock.isCompletada()).thenReturn(false);

    // WHEN: Evaluamos el cambio con la función principal
    cambiador.evaluarCambioCategoria(donante, progresoMock);

    // THEN: El donante mantiene su categoría intacta y no saltó a otra misión
    assertEquals(categoriaBronce, donante.getCategoriaDonante());
  }

  @Test
  @DisplayName("Debería pasar a la siguiente misión dentro de la misma categoría si existe")
  void cambiarMisionMismaCategoria() {
    // GIVEN: Donante en juego, progreso completado y hay otra misión interna
    donante.setMisionActual(new Progreso(mision1));
    when(progresoMock.isCompletada()).thenReturn(true);
    when(progresoMock.getMision()).thenReturn(mision1);

    when(categoriaBronce.tieneSiguiente(mision1)).thenReturn(true);
    when(categoriaBronce.obtenerSiguiente(mision1)).thenReturn(mision2);

    // WHEN: Evaluamos el impacto
    cambiador.evaluarCambioCategoria(donante, progresoMock);

    // THEN: Mantiene la categoría pero cambia el progreso a la misión 2
    assertEquals(categoriaBronce, donante.getCategoriaDonante());
    assertNotNull(donante.getMisionActual());
    assertEquals(mision2, donante.getMisionActual().getMision());
  }

  @Test
  @DisplayName("Debería subir de categoría y activar su primera misión si no quedan misiones internas")
  void subirDeCategoriaDonante() {
    // GIVEN: Donante en juego, progreso terminado, se acabaron las misiones de Bronce pero hay Plata
    donante.setMisionActual(new Progreso(mision1));
    when(progresoMock.isCompletada()).thenReturn(true);
    when(progresoMock.getMision()).thenReturn(mision1);

    when(categoriaBronce.tieneSiguiente(mision1)).thenReturn(false);
    when(categoriaBronce.getSiguienteCategoria()).thenReturn(categoriaPlata);
    when(categoriaPlata.obtenerPrimeraMision()).thenReturn(mision2);

    // WHEN: Evaluamos el impacto
    cambiador.evaluarCambioCategoria(donante, progresoMock);

    // THEN: ¡El donante ascendió a Plata y tiene la primera misión del nuevo nivel!
    assertEquals(categoriaPlata, donante.getCategoriaDonante());
    assertNotNull(donante.getMisionActual());
    assertEquals(mision2, donante.getMisionActual().getMision());
  }*/
}
