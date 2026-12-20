package ar.edu.utn.frba.ddsi.incentivos.entities.misiones;

import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.estrategiasMisiones.EstrategiaMision;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class TipoMisionFactory {
  private final Map<String, EstrategiaMision> tiposMision;

  public TipoMisionFactory(
      Map<String, EstrategiaMision> tipoMisiones
  ) {
    this.tiposMision = tipoMisiones;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public EstrategiaMision obtenerTipoMision(String tipoMision) {
    if (tipoMision == null) throw new IllegalArgumentException("El tipo no puede ser nulo");

    EstrategiaMision tipo = tiposMision.get(tipoMision.toUpperCase());
    if (tipo == null) throw new IllegalArgumentException("Tipo no soportado: " + tipoMision);

    return tipo;
  }
}
