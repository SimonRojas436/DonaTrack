package ar.edu.utn.frba.ddsi.incentivos.entities.misiones.estrategiasMisiones;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.EventoDonacion;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Progreso;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.TipoMision;

public interface EstrategiaMision {

  boolean soporta(TipoMision tipoMision);

  void evaluarProgreso(EventoDonacion eventoDonacion, Progreso progreso);
}
