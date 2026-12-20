package ar.edu.utn.frba.ddsi.frontend.adapters.logisticaServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.logisticaServiceAdapters.EntregasAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.CamionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.EntregaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.EntregaEntregadaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.EntregasBeneficiarioDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.destinos.DestinoDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.destinos.UbicacionDTO;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mock")
public class MockEntregas implements EntregasAdapter {
  private final List<EntregaDTO> dbFalsa = List.of(
      new EntregaDTO(
          "ENT-001", "DON-100", "d1",
          new DestinoDTO("Comedor Sonrisas", new UbicacionDTO(-34.5985, -58.4201, "Calle Falsa 123")),
          "ENTREGADA", 15.0, 0.5,
          new CamionDTO("CAM-1", "AA123BB", 5000.0, 20.0, 2.5, false, -34.5900, -58.4100, "2026-10-03T22:07:04"),
          List.of("http://localhost:8080/servicio-donaciones/archivos/ver/comprobantes/foto1.jpg")
      ),
      new EntregaDTO(
          "ENT-002", "DON-101", "d1",
          new DestinoDTO("Escuela Rural", new UbicacionDTO(-34.5421, -58.7123, "Ruta 4")),
          "EN_TRASLADO", 30.0, 1.2,
          new CamionDTO("CAM-2", "CC456DD", 6000.0, 25.0, 3.0, false, -34.5350, -58.7000, "2026-10-03T22:07:04"),
          null
      ),
      new EntregaDTO(
          "ENT-003", "DON-102", "d2",
          new DestinoDTO("b1", new UbicacionDTO(-34.5985, -58.4201, "Av. Mitre")),
          "EN_TRASLADO", 10.0, 0.2,
          new CamionDTO("CAM-3", "EE789FF", 4000.0, 15.0, 2.0, false, -34.6800, -58.4000, "2026-10-03T22:07:04"),
          null
      ),
      new EntregaDTO(
          "ENT-008", "DON-109", "d2",
          new DestinoDTO("b1", new UbicacionDTO(-34.5421, -58.7123, "Av. Mitre")),
          "ENTREGADA", 10.0, 0.2,
          new CamionDTO("CAM-6", "EE789FF", 4000.0, 15.0, 2.0, false, -34.6100, -58.3900, "2026-10-03T22:07:04"),
          List.of("http://localhost:8080/servicio-donaciones/archivos/ver/comprobantes/foto2.jpg")
      )
  );

  @Override
  public List<EntregaDTO> obtenerEntregasEnTrasladoPorDonante(String donanteId) {
    return dbFalsa.stream()
        .filter(e -> e.donanteId().equals(donanteId) && "EN_TRASLADO".equals(e.estadoEntrega()))
        .collect(Collectors.toList());
  }

  @Override
  public List<EntregaDTO> obtenerEntregasEnTrasladoPorBeneficiario(String beneficiarioId) {
    return dbFalsa.stream()
        .filter(e -> e.destino().beneficiarioId().equals(beneficiarioId) && "EN_TRASLADO".equals(e.estadoEntrega()))
        .collect(Collectors.toList());
  }

  @Override
  public List<EntregasBeneficiarioDTO> obtenerEntregasEntregadasPorBeneficiario(int limit) {
    return dbFalsa.stream()
        .filter(e -> "ENTREGADA".equals(e.estadoEntrega()))
        .collect(Collectors.groupingBy(e -> e.destino().beneficiarioId()))
        .entrySet().stream()
        .limit(limit)
        .map(entry -> new EntregasBeneficiarioDTO(entry.getKey(), entry.getValue()))
        .collect(Collectors.toList());
  }

  @Override
  public void registrarExitoEntregaPorId(String entregaId, EntregaEntregadaDTO dto) {
    System.out.println(" (MOCK) Recepción confirmada para la entrega ID: "
        + entregaId + " con fotos: " + dto.urlFotos());
  }

  @Override
  public void registrarExitoEntregaPorDonacionId(String donacionId, EntregaEntregadaDTO dto) {
    System.out.println(" (MOCK) Recepción confirmada para la donación ID: "
        + donacionId + " con fotos: " + dto.urlFotos());
  }

  @Override
  public EntregaDTO obtenerEntregaPorDonacionId(String donacionId) {
    return dbFalsa.stream()
        .filter(e -> e.donacionId().equals(donacionId))
        .findFirst()
        .orElse(null);
  }
}