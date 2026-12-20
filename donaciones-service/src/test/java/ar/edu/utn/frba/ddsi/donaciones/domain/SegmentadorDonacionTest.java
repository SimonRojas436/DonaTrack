package ar.edu.utn.frba.ddsi.donaciones.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SegmentadorDonacionTest {
  /*
  private SegmentadorDonacion segmentador;


  private Categoria alimentos;
  private Categoria ropa;

  private Subcategoria lacteos;
  private Subcategoria camisas;

  private LocalDate fechaHoy;
  private LocalDate fechaManana;
  private EstadoBien estadoNuevo;
  private EstadoBien estadoUsado;

  /*<---------------------------------------------------------------------------------------------------------------->

  @BeforeEach
  void setUp() {
    this.segmentador = new SegmentadorDonacion();

    this.alimentos = new Categoria("Alimentos");
    this.ropa = new Categoria("Ropa");
    this.fechaHoy = LocalDate.now();
    this.fechaMañana = LocalDate.now().plusDays(1);
    this.estadoBueno = EstadoBien.BUENO;
    this.estadoRegular = EstadoBien.REGULAR;
  }

  @Test
  @DisplayName("1. Debe lanzar IllegalArgumentException si la donación total es nula")
  void deberiaLanzarExcepcionSiDonacionEsNula() {
    IllegalArgumentException exception = assertThrows(
        IllegalArgumentException.class,
        () -> segmentador.segmentar(null)
    );

    assertEquals("La donación total a segmentar no puede ser nula", exception.getMessage());
  }

  @Test
  @DisplayName("2. Debe retornar una lista vacía si la donación no contiene bienes")
  void deberiaRetornarVacioSiNoHayBienes() {
    DonacionTotal donacionTotal = new DonacionTotal(Collections.emptyList());

    List<DonacionSegmentada> resultado = segmentador.segmentar(donacionTotal);

    assertNotNull(resultado);
    assertTrue(resultado.isEmpty());
  }

  @Test
  @DisplayName("3. Debe agrupar bienes idénticos en la misma DonacionSegmentada")
  void deberiaAgruparBienesIdenticosEnMismaSegmentacion() {
    Bien bien1 = new Bien(alimentos, fechaHoy, estadoBueno);
    Bien bien2 = new Bien(alimentos, fechaHoy, estadoBueno);
    DonacionTotal donacionTotal = new DonacionTotal(List.of(bien1, bien2));

    List<DonacionSegmentada> resultado = segmentador.segmentar(donacionTotal);

    assertEquals(1, resultado.size());

    DonacionSegmentada segmentada = resultado.get(0);
    assertEquals(donacionTotal, segmentada.getDonacionTotal());
    assertEquals(alimentos, segmentada.getSubcategoria());
    assertEquals(2, segmentada.getBienes().size());
    assertTrue(segmentada.getBienes().containsAll(List.of(bien1, bien2)));
  }

  @Test
  @DisplayName("4. Debe separar en distintas segmentaciones si difiere la Subcategoría")
  void deberiaSepararPorSubcategoria() {
    Bien bienAlimento = new Bien(alimentos, fechaHoy, estadoBueno);
    Bien bienRopa = new Bien(ropa, fechaHoy, estadoBueno);
    DonacionTotal donacionTotal = new DonacionTotal(List.of(bienAlimento, bienRopa));

    List<DonacionSegmentada> resultado = segmentador.segmentar(donacionTotal);

    assertEquals(2, resultado.size());
  }

  @Test
  @DisplayName("5. Debe separar en distintas segmentaciones si difiere la Fecha de Vencimiento")
  void deberiaSepararPorFechaDeVencimiento() {
    Bien bienHoy = new Bien(alimentos, fechaHoy, estadoBueno);
    Bien bienMañana = new Bien(alimentos, fechaMañana, estadoBueno);
    DonacionTotal donacionTotal = new DonacionTotal(List.of(bienHoy, bienMañana));

    List<DonacionSegmentada> resultado = segmentador.segmentar(donacionTotal);

    assertEquals(2, resultado.size());
  }

  @Test
  @DisplayName("6. Debe separar en distintas segmentaciones si difiere el Estado del Bien")
  void deberiaSepararPorEstadoBien() {
    Bien bienBueno = new Bien(alimentos, fechaHoy, estadoBueno);
    Bien bienRegular = new Bien(alimentos, fechaHoy, estadoRegular);
    DonacionTotal donacionTotal = new DonacionTotal(List.of(bienBueno, bienRegular));

    List<DonacionSegmentada> resultado = segmentador.segmentar(donacionTotal);

    assertEquals(2, resultado.size());
  }

  /*private SegmentadorDonacion segmentador;
  private Subcategoria lacteos;
  private Subcategoria ropa;

  @BeforeEach
  void setUp() {
    segmentador = new SegmentadorDonacion();

    Categoria alimentos = new Categoria("Alimentos", true);
    lacteos = new Subcategoria("Lácteos", alimentos);

    Categoria vestimenta = new Categoria("Vestimenta", false);
    ropa = new Subcategoria("Ropa", vestimenta);
  }

  @Test
  void testSegmentarAgrupaBienesCorrectamente() {
    Donante donanteMock = mock(Donante.class);

    Bien leche1 = new Bien(
        "Leche",
        "Serenisima",
        LocalDate.of(2099, 12, 31),
        null,
        new Cantidad(3, UnidadMedida.LITROS),
        "foto_leche",
        lacteos);

    Bien leche2 = new Bien(
        "Leche",
        "Serenisima",
        LocalDate.of(2099, 12, 31),
        null,
        new Cantidad(8, UnidadMedida.LITROS),
        "foto_leche",
        lacteos);

    Bien remera = new Bien(
        "Remera",
        "Nike",
        null,
        EstadoBien.NUEVO,
        new Cantidad(5, UnidadMedida.UNIDADES),
        "foto_remera",
        ropa);

    Bien leche3 = new Bien(
        "Leche",
        "Serenisima",
        LocalDate.of(2050, 12, 31),
        null,
        new Cantidad(20, UnidadMedida.LITROS),
        "foto_leche",
        lacteos);

    DonacionTotal donacionTotal = new DonacionTotal(
        donanteMock,
        "Donación de campaña invierno",
        List.of(leche1, leche2, remera, leche3)
    );

    List<DonacionSegmentada> resultado = segmentador.segmentar(donacionTotal);

    assertEquals(3, resultado.size(), "Debería haber creado 3 segmentos");

    long cantidadLacteosNuevos = resultado.stream()
        .filter(ds -> ds.getSubcategoria().equals(lacteos))
        .filter(ds -> ds.getBienes().size() == 2)
        .count();

    assertEquals(1, cantidadLacteosNuevos, "Debería haber un segmento de Lácteos con 2 bienes");
  }*/
}
