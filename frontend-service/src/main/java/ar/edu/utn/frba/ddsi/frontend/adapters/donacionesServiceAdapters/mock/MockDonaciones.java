package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.DonacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.DonacionCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.DonacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.DonacionPageDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.bienes.BienDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.estados.CambioEstadoDTO;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mock")
public class MockDonaciones implements DonacionesAdapter {

  @Override
  public DonacionDTO crearDonacion(DonacionCreateDTO dto) {
    BienDTO bienMock = new BienDTO(
        "Bien de Prueba",
        "Categoría General",
        "Marca Mock",
        "2026-12-31",
        "NUEVO",
        10,
        25.3,
        70,
        "unidades",
        "https://picsum.photos/202",
        "bien-mock-1",
        true
    );

    CambioEstadoDTO evtInicial = new CambioEstadoDTO(
        "1",
        "EN_DEPOSITO",
        "Donación registrada exitosamente vía Mock.",
        "2026-10-05 10:00"
    );

    return new DonacionDTO(
        "100",
        "dt-100",
        "Donación Mock Registrada",
        "General",
        List.of(bienMock),
        "EN_DEPOSITO",
        List.of(evtInicial),
        "2026-10-05",
        null,
        null,
        null
    );
  }

  @Override
  public DonacionPageDTO obtenerDonacionesPorDonante(String estado, String categoriaId, String subcategoriaId, int page, int size) {
    BienDTO fideos = new BienDTO("Fideos Secos", "Paquetes", "Marolio", "2026-10-03", "NUEVO", 100, 12, 13, "paquetes", "https://picsum.photos/200", "fideos", true);
    BienDTO bancos = new BienDTO("Bancos y sillas", "Madera", "Genérica", null, "BUENO", 30, 12, 13,"unidades", "https://picsum.photos/201", "bancos", false);
    BienDTO arroz = new BienDTO("Arroz", "Largo fino", "Gallo", "2026-10-03", "NUEVO", 50, 12, 13,"kg", null, "arroz", true);

    // Historial
    CambioEstadoDTO evt1 = new CambioEstadoDTO("1", "EN_DEPOSITO", "Donación registrada.", "2026-10-01 10:00");
    CambioEstadoDTO evt2 = new CambioEstadoDTO("2", "ASIGNACION_REALIZADA", "Algoritmo asignó entidad.", "2026-10-01 14:00");
    CambioEstadoDTO evt3 = new CambioEstadoDTO("3", "LISTA_PARA_ENTREGAR", "Ruta planificada.", "2026-10-02 09:00");
    CambioEstadoDTO evt4 = new CambioEstadoDTO("4", "EN_TRASLADO", "Camión inició recorrido.", "2026-10-02 14:30");
    CambioEstadoDTO evt5 = new CambioEstadoDTO("5", "ENTREGADA", "Entidad confirmó entrega.", "2026-10-03 16:45");

    CambioEstadoDTO evtFalla = new CambioEstadoDTO("6", "ENTREGA_FALLIDA", "No había nadie en la sede.", "2026-10-04 10:00");
    CambioEstadoDTO evtRetorno = new CambioEstadoDTO("7", "EN_DEPOSITO", "Retorna al depósito.", "2026-10-04 12:00");

    DonacionDTO d1 = new DonacionDTO("1", "dt-1", "Fideos", "Alimentos", List.of(fideos), "ENTREGADA",
        List.of(evt1, evt2, evt3, evt4, evt5), "2026-10-01", "2026-10-02", "ns-1", null);

    DonacionDTO d2 = new DonacionDTO("2", "dt-2", "Mobiliario", "Muebles", List.of(bancos), "EN_DEPOSITO",
        List.of(evt1, evt2, evt3, evt4, evtFalla, evtRetorno), "2026-10-02", null, "ns-2", null);

    // 👈 Donación d3 configurada EN_TRASLADO
    DonacionDTO d3 = new DonacionDTO("3", "dt-3", "Arroz", "Alimentos", List.of(arroz), "EN_TRASLADO",
        List.of(evt1, evt2, evt3, evt4), "2026-10-03", null, "ENT-003", null);

    List<DonacionDTO> content = List.of(d1, d2, d3);
    return new DonacionPageDTO(content, page, size, content.size(), 1, true, true);
  }

  @Override
  public DonacionPageDTO obtenerDonacionesAsignadasPorBeneficiario(String estado, String categoriaId, String subcategoriaId, int page, int size) {
    BienDTO fideos = new BienDTO("Fideos Secos", "Paquetes", "Marolio", "2026-10-03", "NUEVO", 100, 12, 13,"paquetes", "https://picsum.photos/200", "fideos", true);
    BienDTO bancos = new BienDTO("Bancos y sillas", "Madera", "Genérica", null, "BUENO", 30, 12, 13,"unidades", "https://picsum.photos/201", "bancos", false);
    BienDTO arroz = new BienDTO("Arroz", "Largo fino", "Gallo", "2026-10-03", "NUEVO", 50, 12, 13,"kg", null, "arroz", true);

    // Historial
    CambioEstadoDTO evt1 = new CambioEstadoDTO("1", "EN_DEPOSITO", "Donación registrada.", "2026-10-01 10:00");
    CambioEstadoDTO evt2 = new CambioEstadoDTO("2", "ASIGNACION_REALIZADA", "Algoritmo asignó entidad.", "2026-10-01 14:00");
    CambioEstadoDTO evt3 = new CambioEstadoDTO("3", "LISTA_PARA_ENTREGAR", "Ruta planificada.", "2026-10-02 09:00");
    CambioEstadoDTO evt4 = new CambioEstadoDTO("4", "EN_TRASLADO", "Camión inició recorrido.", "2026-10-02 14:30");
    CambioEstadoDTO evt5 = new CambioEstadoDTO("5", "ENTREGADA", "Entidad confirmó entrega.", "2026-10-03 16:45");

    CambioEstadoDTO evtFalla = new CambioEstadoDTO("6", "ENTREGA_FALLIDA", "No había nadie en la sede.", "2026-10-04 10:00");
    CambioEstadoDTO evtRetorno = new CambioEstadoDTO("7", "EN_DEPOSITO", "Retorna al depósito.", "2026-10-04 12:00");

    DonacionDTO d1 = new DonacionDTO("1", "dt-1", "Fideos", "Alimentos", List.of(fideos), "ENTREGADA",
        List.of(evt1, evt2, evt3, evt4, evt5), "2026-10-01", "2026-10-02", "ns-1", null);

    DonacionDTO d2 = new DonacionDTO("2", "dt-2", "Mobiliario", "Muebles", List.of(bancos), "EN_DEPOSITO",
        List.of(evt1, evt2, evt3, evt4, evtFalla, evtRetorno), "2026-10-02", null, "ns-2", null);

    // 👈 Donación d3 EN_TRASLADO para probar el botón y el modal del Beneficiario
    DonacionDTO d3 = new DonacionDTO("3", "dt-3", "Arroz", "Alimentos", List.of(arroz), "EN_TRASLADO",
        List.of(evt1, evt2, evt3, evt4), "2026-10-03", null, "ENT-003", null);

    List<DonacionDTO> content = List.of(d1, d2, d3);
    return new DonacionPageDTO(content, page, size, content.size(), 1, true, true);
  }

  @Override
  public DonacionPageDTO obtenerDonacionesVencidas(int page, int size) {
    BienDTO leche = new BienDTO("Leche en polvo", "Lácteos", "La Serenísima", "2026-08-10", "VENCIDO", 50, 12, 13,"kg", null, "leche", true);
    BienDTO conservas = new BienDTO("Conservas de Tomate", "Latas", "Marolio", "2026-08-15", "VENCIDO", 30, 12, 13,"unidades", null, "conservas", true);

    CambioEstadoDTO evt = new CambioEstadoDTO("1", "EN_DEPOSITO", "Registrado en depósito", "2026-08-01");

    DonacionDTO d1 = new DonacionDTO("201", "dt-201", "Leche", "Alimentos", List.of(leche), "EN_DEPOSITO", List.of(evt), "2026-08-01", null, null, null);
    DonacionDTO d2 = new DonacionDTO("202", "dt-202", "Conservas", "Alimentos", List.of(conservas), "EN_DEPOSITO", List.of(evt), "2026-08-01", null, null, null);

    List<DonacionDTO> content = List.of(d1, d2);
    return new DonacionPageDTO(content, page, size, content.size(), 1, true, true);
  }

  @Override
  public void vencerDonacion(String donacionId) {
    System.out.println("Mock: La donación con ID " + donacionId + " ha sido marcada como VENCIDA exitosamente.");
  }

  @Override
  public List<DonacionDTO> obtenerDonacionesSegmentadas() {
    BienDTO fideos = new BienDTO("Fideos Secos", "Paquetes", "Marolio", "2026-10-03", "NUEVO", 100, 12, 13, "paquetes", "https://picsum.photos/200", "fideos", true);
    BienDTO arroz = new BienDTO("Arroz", "Largo fino", "Gallo", "2026-10-03", "NUEVO", 50, 12, 13, "kg", null, "arroz", true);

    CambioEstadoDTO evt = new CambioEstadoDTO("1", "EN_DEPOSITO", "Donación registrada.", "2026-10-01 10:00");

    DonacionDTO d1 = new DonacionDTO(
        "301", "dt-301", "Fideos", "Alimentos", List.of(fideos), "EN_DEPOSITO",
        List.of(evt), "2026-10-01 10:00", null, "ns-301", null
    );
    DonacionDTO d2 = new DonacionDTO(
        "302", "dt-302", "Arroz", "Alimentos", List.of(arroz), "EN_DEPOSITO",
        List.of(evt), "2026-10-02 11:00", null, "ns-302", null
    );

    return List.of(d1, d2);
  }

  @Override
  public List<DonacionDTO> obtenerDonacionesFallidas() {
    BienDTO leche = new BienDTO("Leche Entera", "Litros", "La Serenísima", "2026-10-05", "NUEVO", 20, 12, 13, "litros", null, "leche", true);

    CambioEstadoDTO evt = new CambioEstadoDTO("1", "ENTREGA_FALLIDA", "Entrega fallida por camión averiado.", "2026-10-05 15:00");

    DonacionDTO d1 = new DonacionDTO(
        "401", "dt-401", "Leche", "Lácteos", List.of(leche), "ENTREGA_FALLIDA",
        List.of(evt), "2026-10-05 10:00", null, "ns-401", null
    );

    return List.of(d1);
  }

  @Override
  public List<DonacionDTO> obtenerDonacionesEntregadasRecientes() {
    BienDTO fideos = new BienDTO("Fideos Secos", "Paquetes", "Marolio", "2026-10-03", "NUEVO", 100, 12, 13, "paquetes", "https://picsum.photos/200", "fideos", true);
    BienDTO bancos = new BienDTO("Bancos y sillas", "Madera", "Genérica", null, "BUENO", 30, 12, 13, "unidades", "https://picsum.photos/201", "bancos", false);
    BienDTO leche = new BienDTO("Leche en polvo", "Lácteos", "La Serenísima", "2026-10-05", "NUEVO", 50, 12, 13, "kg", null, "leche", true);

    CambioEstadoDTO evtEntrega1 = new CambioEstadoDTO("5", "ENTREGADA", "Entidad confirmó entrega.", "2026-10-20 16:45");
    CambioEstadoDTO evtEntrega2 = new CambioEstadoDTO("5", "ENTREGADA", "Entidad confirmó entrega.", "2026-10-19 11:20");
    CambioEstadoDTO evtEntrega3 = new CambioEstadoDTO("5", "ENTREGADA", "Entidad confirmó entrega.", "2026-10-18 09:05");

    DonacionDTO d1 = new DonacionDTO(
        "501", "dt-501", "Fideos", "Alimentos", List.of(fideos), "ENTREGADA",
        List.of(evtEntrega1), "2026-10-15 10:00", "2026-10-16", "ns-501", "Comedor Escobar Sonrisas"
    );
    DonacionDTO d2 = new DonacionDTO(
        "502", "dt-502", "Mobiliario", "Muebles", List.of(bancos), "ENTREGADA",
        List.of(evtEntrega2), "2026-10-14 09:30", "2026-10-15", "ns-502", "Escuela Rural Nº10"
    );
    DonacionDTO d3 = new DonacionDTO(
        "503", "dt-503", "Leche", "Lácteos", List.of(leche), "ENTREGADA",
        List.of(evtEntrega3), "2026-10-13 08:00", "2026-10-14", "ns-503", "Hospital Gandulfo"
    );

    return List.of(d1, d2, d3);
  }

  @Override
  public void replanificarDonacion(String donacionId) {
    System.out.println("Mock: La donación con ID " + donacionId + " ha sido replanificada exitosamente.");
  }
}