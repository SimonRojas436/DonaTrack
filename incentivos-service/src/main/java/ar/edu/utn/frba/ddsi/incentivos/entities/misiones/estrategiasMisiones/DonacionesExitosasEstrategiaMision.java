package ar.edu.utn.frba.ddsi.incentivos.entities.misiones.estrategiasMisiones;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.EventoDonacion;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Progreso;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.TipoMision;
import org.springframework.stereotype.Component;

@Component
public class DonacionesExitosasEstrategiaMision implements EstrategiaMision {

  @Override
  public boolean soporta(TipoMision tipoMision) {
    return TipoMision.DONACIONES_EXITOSAS.equals(tipoMision);
  }

  @Override
  public void evaluarProgreso(EventoDonacion eventoDonacion, Progreso progreso) {
    if (!eventoDonacion.exitosa()) return;

    int nuevaCantidadActual = progreso.getCantidadActual() + 1;
    progreso.actualizarCantidadActual(nuevaCantidadActual, eventoDonacion.fechaHoraEventoDonacion());
  }
}