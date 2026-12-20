package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.PropuestasAsignacionAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.propuestasAsignacion.PropuestaAsignacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.propuestasAsignacion.PropuestaAsignacionPageDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.propuestasAsignacion.necesidadesSugeridas.NecesidadSugeridaDTO;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mock")
public class MockPropuestasAsignacion implements PropuestasAsignacionAdapter {
  @Override
  public PropuestaAsignacionPageDTO obtenerPropuestas(String estado, int page, int size) {
    NecesidadSugeridaDTO nec1 = new NecesidadSugeridaDTO(
        "ns-1", "nec-101", "Comedor Escobar Sonrisas", "Fideos Secos (100 paq)", 95.5, "INTERSECCION", true
    );
    NecesidadSugeridaDTO nec2 = new NecesidadSugeridaDTO(
        "ns-2", "nec-102", "Escuela Rural Nº10", "Mobiliario Escolar", 91.0, "RANKING_DIRECTO", false
    );

    PropuestaAsignacionDTO p1 = new PropuestaAsignacionDTO(
        "prop-301", "dt-201", "PENDIENTE", List.of(nec1, nec2)
    );

    PropuestaAsignacionDTO p2 = new PropuestaAsignacionDTO(
        "prop-302", "dt-202", "PENDIENTE", List.of(
        new NecesidadSugeridaDTO("ns-3", "nec-103", "Hospital Gandulfo", "Insumos Médicos", 88.5, "INTERSECCION", true)
    )
    );

    List<PropuestaAsignacionDTO> content = List.of(p1, p2);
    return new PropuestaAsignacionPageDTO(content, page, size, content.size(), 1, true, true);
  }

  @Override
  public void aceptarPropuestaAsignacionPorId(String propuestaId, String necesidadSugeridaId) {
    System.out.println("Mock: Propuesta " + propuestaId + " aceptada con la necesidad sugerida ID: " + necesidadSugeridaId);
  }
}
