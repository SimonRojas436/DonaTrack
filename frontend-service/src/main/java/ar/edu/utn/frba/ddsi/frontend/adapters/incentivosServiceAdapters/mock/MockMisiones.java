package ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.MisionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.insignias.InsigniaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.misiones.MisionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.misiones.MisionProgresoDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.misiones.SecuenciaMisionesDTO;
import java.time.LocalDate;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mock")
public class MockMisiones implements MisionesAdapter {

  private final MisionDTO mision1 = new MisionDTO(
      "m1", "Primera Donación", "Realizá tu primera donación de alimentos", 1,
      new InsigniaDTO("i1", "Primera Donación", "Realizaste tu primera donación")
  );

  private final MisionDTO mision2 = new MisionDTO(
      "m2", "Donar Alimentos Frecuente", "Realizá 3 donaciones de alimentos no perecederos", 3,
      new InsigniaDTO("i2", "Donante Regular", "Completaste 5 donaciones exitosas")
  );

  private final MisionDTO mision3 = new MisionDTO(
      "m3", "Impacto Local", "Dona a 3 entidades distintas de tu zona", 3,
      new InsigniaDTO("i3", "Top 10 Mensual", "Ingresaste al ranking de mejores donantes del mes")
  );

  @Override
  public SecuenciaMisionesDTO obtenerSecuenciaMisionesPorDonante() {
    MisionProgresoDTO misionActualProgreso = new MisionProgresoDTO(
        "p2",
        "mock-donante-id",
        mision2,
        2,  // 2 realizadas
        3,  // objetivo 3
        false,
        LocalDate.now().minusDays(1),
        null
    );

    return new SecuenciaMisionesDTO(
        mision1,              // Anterior (completada)
        misionActualProgreso, // Actual (en progreso)
        mision3               // Siguiente (bloqueada)
    );
  }
}
