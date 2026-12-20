package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.CatalogosDonacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.catalogos.CatalogoDTO;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
@Component
@Profile("mock")
public class MockCatalogosDonaciones implements CatalogosDonacionesAdapter {

  @Override
  public List<CatalogoDTO> obtenerEstadosDonacion() {
    return List.of(
        new CatalogoDTO("EN_DEPOSITO", "En depósito"),
        new CatalogoDTO("ASIGNACION_REALIZADA", "Asignación realizada"),
        new CatalogoDTO("LISTA_PARA_ENTREGAR", "Lista para entregar"),
        new CatalogoDTO("EN_TRASLADO", "En traslado"),
        new CatalogoDTO("ENTREGADA", "Entregada"),
        new CatalogoDTO("ENTREGA_FALLIDA", "Entrega fallida"),
        new CatalogoDTO("VENCIDA", "Vencida")
    );
  }

  @Override
  public List<CatalogoDTO> obtenerEstadosBien() {
    return List.of(
        new CatalogoDTO("NUEVO", "Nuevo"),
        new CatalogoDTO("USADO", "Usado")
    );
  }

  @Override
  public List<CatalogoDTO> obtenerUnidadesMedida() {
    return List.of(
        new CatalogoDTO("KILOGRAMOS", "Kilogramos"),
        new CatalogoDTO("UNIDADES", "Unidades"),
        new CatalogoDTO("LITROS", "Litros")
    );
  }

  @Override
  public List<CatalogoDTO> obtenerTiposDocumento() {
    return List.of(
        new CatalogoDTO("DNI", "DNI"),
        new CatalogoDTO("CUIT", "CUIT")
    );
  }

  @Override
  public List<CatalogoDTO> obtenerGeneros() {
    return List.of(
        new CatalogoDTO("F", "Femenino"),
        new CatalogoDTO("M", "Masculino"),
        new CatalogoDTO("X", "Prefiero no especificar")
    );
  }

  @Override
  public List<CatalogoDTO> obtenerTiposJuridicos() {
    return List.of(
        new CatalogoDTO("GUBERNAMENTAL", "Gubernamental")
    );
  }
}
