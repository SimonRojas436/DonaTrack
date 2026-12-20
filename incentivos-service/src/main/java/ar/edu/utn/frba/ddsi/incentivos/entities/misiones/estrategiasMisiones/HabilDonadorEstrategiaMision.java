package ar.edu.utn.frba.ddsi.incentivos.entities.misiones.estrategiasMisiones;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.EventoDonacion;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Progreso;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.TipoMision;
import org.springframework.stereotype.Component;

@Component
public class HabilDonadorEstrategiaMision implements EstrategiaMision {

  @Override
  public boolean soporta(TipoMision tipoMision) {
    return TipoMision.HABIL_DONADOR.equals(tipoMision);
  }

  @Override
  public void evaluarProgreso(EventoDonacion eventoDonacion, Progreso progreso) {
    if (eventoDonacion.exitosa()) return;

    int nuevaCantidadActual = progreso.getCantidadActual() + eventoDonacion.cantidadBienes();
    progreso.actualizarCantidadActual(nuevaCantidadActual, eventoDonacion.fechaHoraEventoDonacion());
  }
}
