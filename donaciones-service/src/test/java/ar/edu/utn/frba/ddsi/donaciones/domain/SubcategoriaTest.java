//package ar.edu.utn.frba.ddsi.donaciones.domain;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertFalse;
//import static org.junit.jupiter.api.Assertions.assertNull;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//
//import ar.edu.utn.frba.ddsi.donaciones.models.entities.categorias.Categoria;
//import ar.edu.utn.frba.ddsi.donaciones.models.entities.categorias.Subcategoria;
//import ar.edu.utn.frba.ddsi.donaciones.models.entities.categorias.UnidadMedida;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//
//public class SubcategoriaTest {
//  private Categoria categoriaValida;
//  private UnidadMedida unidadValida;
//  private Subcategoria subcategoria;
//
//  @BeforeEach
//  void setUp() {
//    this.categoriaValida = new Categoria("Alimentos");
//    this.unidadValida = UnidadMedida.KILOGRAMOS;
//    this.subcategoria = new Subcategoria("Lácteos", categoriaValida, unidadValida, true);
//  }
//
//  /*<---------------------------------------------------------------------------------------------------------------->*/
//
//  @Test
//  @DisplayName("Debe inicializarse correctamente con perecedera en true y ID en null")
//  void deberiaCrearSubcategoriaPerecederaValida() {
//    assertNull(subcategoria.getId());
//    assertEquals("Lácteos", subcategoria.getNombre());
//    assertEquals(categoriaValida, subcategoria.getCategoria());
//    assertEquals(unidadValida, subcategoria.getUnidadMedida());
//    assertTrue(subcategoria.isPerecedera());
//  }
//
//  @Test
//  @DisplayName("Debe permitir crear una subcategoría no perecedera (perecedera = false)")
//  void deberiaCrearSubcategoriaNoPerecedera() {
//    Subcategoria noPerecedera = new Subcategoria("Zapatos", categoriaValida, unidadValida, false);
//    assertFalse(noPerecedera.isPerecedera());
//  }
//
//
//  @Test
//  @DisplayName("Debe permitir modificar el ID mediante su setter")
//  void deberiaActualizarIdCorrectamente() {
//    subcategoria.setId(5L);
//    assertEquals(5L, subcategoria.getId());
//  }
//
//  @Test
//  @DisplayName("Debe permitir cambiar el nombre por uno válido")
//  void deberiaActualizarNombreCorrectamente() {
//    subcategoria.setNombre("Quesos");
//    assertEquals("Quesos", subcategoria.getNombre());
//  }
//
//  @Test
//  @DisplayName("Debe permitir cambiar la categoría por otra válida")
//  void deberiaActualizarCategoriaCorrectamente() {
//    Categoria nuevaCategoria = new Categoria("Frescos");
//    subcategoria.setCategoria(nuevaCategoria);
//    assertEquals(nuevaCategoria, subcategoria.getCategoria());
//  }
//
//  @Test
//  @DisplayName("Debe permitir cambiar la unidad de medida por otra válida")
//  void deberiaActualizarUnidadMedidaCorrectamente() {
//    UnidadMedida nuevaUnidad = UnidadMedida.LITROS;
//    subcategoria.setUnidadMedida(nuevaUnidad);
//    assertEquals(nuevaUnidad, subcategoria.getUnidadMedida());
//  }
//
//  @Test
//  @DisplayName("Debe lanzar excepción si el nombre es nulo al crear")
//  void deberiaLanzarExcepcionConNombreNuloAlCrear() {
//    IllegalArgumentException ex = assertThrows(
//        IllegalArgumentException.class,
//        () -> new Subcategoria(null, categoriaValida, unidadValida, true)
//    );
//    assertEquals("El nombre de la subcategoría no puede estar vacío", ex.getMessage());
//  }
//
//  @Test
//  @DisplayName("Debe lanzar excepción si el nombre está vacío al crear")
//  void deberiaLanzarExcepcionConNombreVacioAlCrear() {
//    IllegalArgumentException ex = assertThrows(
//        IllegalArgumentException.class,
//        () -> new Subcategoria("", categoriaValida, unidadValida, true)
//    );
//    assertEquals("El nombre de la subcategoría no puede estar vacío", ex.getMessage());
//  }
//
//  @Test
//  @DisplayName("Debe lanzar excepción si el nombre contiene solo espacios en blanco")
//  void deberiaLanzarExcepcionConNombreEspaciosAlCrear() {
//    IllegalArgumentException ex = assertThrows(
//        IllegalArgumentException.class,
//        () -> new Subcategoria("   ", categoriaValida, unidadValida, true)
//    );
//    assertEquals("El nombre de la subcategoría no puede estar vacío", ex.getMessage());
//  }
//
//  @Test
//  @DisplayName("Debe lanzar excepción al actualizar el nombre por un texto inválido")
//  void deberiaLanzarExcepcionAlActualizarNombreInvalido() {
//    assertThrows(
//        IllegalArgumentException.class,
//        () -> subcategoria.setNombre("")
//    );
//  }
//
//  @Test
//  @DisplayName("Debe lanzar excepción si la categoría es nula al crear")
//  void deberiaLanzarExcepcionConCategoriaNulaAlCrear() {
//    IllegalArgumentException ex = assertThrows(
//        IllegalArgumentException.class,
//        () -> new Subcategoria("Lácteos", null, unidadValida, true)
//    );
//    assertEquals("La categoría no puede ser nula", ex.getMessage());
//  }
//
//  @Test
//  @DisplayName("Debe lanzar excepción al intentar actualizar la categoría por nulo")
//  void deberiaLanzarExcepcionAlActualizarCategoriaNula() {
//    assertThrows(
//        IllegalArgumentException.class,
//        () -> subcategoria.setCategoria(null)
//    );
//  }
//
//  @Test
//  @DisplayName("Debe lanzar excepción si la unidad de medida es nula al crear")
//  void deberiaLanzarExcepcionConUnidadMedidaNulaAlCrear() {
//    IllegalArgumentException ex = assertThrows(
//        IllegalArgumentException.class,
//        () -> new Subcategoria("Lácteos", categoriaValida, null, true)
//    );
//    assertEquals("La unidad de medida es obligatoria", ex.getMessage());
//  }
//
//  @Test
//  @DisplayName("Debe lanzar excepción al intentar actualizar la unidad de medida por nulo")
//  void deberiaLanzarExcepcionAlActualizarUnidadMedidaNula() {
//    assertThrows(
//        IllegalArgumentException.class,
//        () -> subcategoria.setUnidadMedida(null)
//    );
//  }
//}
