package ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.InsigniasAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.insignias.InsigniaDTO;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mock")
public class MockInsignias implements InsigniasAdapter {
  private final List<InsigniaDTO> todasLasInsignias = List.of(
      new InsigniaDTO("i1", "Primera Donación", "Realizaste tu primera donación en la plataforma"),
      new InsigniaDTO("i2", "Donante Regular", "Completaste 5 donaciones exitosas"),
      new InsigniaDTO("i3", "Top 10 Mensual", "Ingresaste al ranking de mejores donantes del mes"),
      new InsigniaDTO("i4", "Donante Elite", "Alcanzaste las 20 donaciones realizadas")
  );

  @Override
  public List<InsigniaDTO> obtenerInsignias() {
    return todasLasInsignias;
  }

  @Override
  public List<InsigniaDTO> obtenerInsigniasPorDonante() {
    return todasLasInsignias.subList(0, 3);
  }
}
