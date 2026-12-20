package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.NecesidadesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.necesidades.NecesidadCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.necesidades.NecesidadDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.necesidades.NecesidadPageDTO;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mock")
public class MockNecesidades implements NecesidadesAdapter {
  private final List<NecesidadDTO> mockList = new ArrayList<>(List.of(
      new NecesidadDTO(
          "98e73c74-75e8-435a-a7a3-dc6a0ae34df0",
          "Comedor Infantil San Cayetano",
          "30 Sillas por contingencia de inundación",
          "Sillas",
          "UNIDADES",
          30,
          6,
          20.0,
          false,
          "2026-10-18",
          0,
          "EXTRAORDINARIA"
      ),
      new NecesidadDTO(
          "8b43a51e-4353-4643-b4f4-e71d05288bc0",
          "Comedor Infantil San Cayetano",
          "100 Paquetes de fideos secos con demanda semanal",
          "Fideos",
          "KILOGRAMOS",
          100,
          100,
          100.0,
          true,
          "2026-10-18",
          7,
          "RECURRENTE"
      ),
      new NecesidadDTO(
          UUID.randomUUID().toString(),
          "Comedor Infantil San Cayetano",
          "Arroz y legumbres variadas para almuerzos comunitarios",
          "Alimentos",
          "KILOGRAMOS",
          50,
          0,
          0.0,
          false,
          "2026-10-19",
          15,
          "RECURRENTE"
      )
  ));

  @Override
  public NecesidadDTO crearNecesidad(NecesidadCreateDTO dto) {
    NecesidadDTO necesidadDTO = new NecesidadDTO(
        UUID.randomUUID().toString(),
        "Comedor Infantil San Cayetano",
        dto.descripcion(),
        dto.subcategoriaId(),
        "UNIDADES",                         // unidadMedida mock
        dto.cantidadRequerida() != null ? dto.cantidadRequerida() : 0,
        0,                                   // cantidadAsignada inicial
        0.0,                                 // porcentajeCobertura inicial
        false,                               // satisfecha inicial
        LocalDate.now().toString(),          // fechaCreacion generada dinámicamente
        dto.periodo() != null ? dto.periodo() : 0,
        dto.tipo() != null ? dto.tipo() : "EXTRAORDINARIA"
    );
    mockList.add(necesidadDTO);
    return necesidadDTO;
  }

  @Override
  public NecesidadPageDTO obtenerNecesidadesPorBeneficiario(int page, int size) {
    return new NecesidadPageDTO(
        mockList,                          // content
        page,                              // number
        size,                              // size
        mockList.size(),                   // totalElements
        1,                                 // totalPages
        true,                              // first
        true                               // last
    );
  }
}
