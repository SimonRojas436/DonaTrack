package ar.edu.utn.frba.ddsi.frontend.adapters.logisticaServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.logisticaServiceAdapters.CamionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.CamionCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.CamionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.CamionPageDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.EstadoFlotaDTO;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mock")
public class MockCamiones implements CamionesAdapter {
  private final List<CamionDTO> camionesMock = new ArrayList<>(List.of(
      new CamionDTO(
          "c1", "AA123BC", 5000.0, 30.0, 2.8, true,
          -34.6037, -58.3816, "2026-10-03"
      ),
      new CamionDTO(
          "c2", "AB456CD", 8000.0, 45.0, 3.2, true,
          -34.6157, -58.4333, "2026-10-03"
      ),
      new CamionDTO(
          "c3", "AC789EF", 3500.0, 20.0, 2.4, false,
          -34.5889, -58.4101, "2026-10-03"
      )
  ));

  @Override
  public CamionDTO crearCamion(CamionCreateDTO dto) {
    CamionDTO nuevo = new CamionDTO(
        UUID.randomUUID().toString(),
        dto.patente(),
        dto.capacidadCargaKg(),
        dto.capacidadVolumenM3(),
        dto.alturaM(),
        true,
        -34.6037,
        -58.3816,
        "2026-10-04"
    );
    camionesMock.add(nuevo);
    return nuevo;
  }

  @Override
  public CamionPageDTO obtenerCamiones(int page, int size) {
    long total = camionesMock.size();
    int totalPages = (int) Math.ceil((double) total / (size > 0 ? size : 1));
    boolean isFirst = page == 0;
    boolean isLast = page >= totalPages - 1;

    return new CamionPageDTO(
        camionesMock,
        page,
        size,
        total,
        totalPages,
        isFirst,
        isLast
    );
  }

  @Override
  public EstadoFlotaDTO obtenerEstadoFlota() {
    long disponibles = camionesMock.stream().filter(CamionDTO::disponible).count();
    long ocupados = camionesMock.size() - disponibles;

    return new EstadoFlotaDTO(
        camionesMock.size(),
        (int) disponibles,
        (int) ocupados
    );
  }

  @Override
  public void eliminarCamionPorId(String id) {
    camionesMock.removeIf(camion -> camion.id().equals(id));
  }
}
