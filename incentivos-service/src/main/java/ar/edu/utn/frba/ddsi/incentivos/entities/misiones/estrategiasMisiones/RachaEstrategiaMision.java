package ar.edu.utn.frba.ddsi.incentivos.entities.misiones.estrategiasMisiones;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.EventoDonacion;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Progreso;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.TipoMision;
import java.time.LocalDateTime;
import java.time.Period;
import org.springframework.stereotype.Component;

@Component
public class RachaEstrategiaMision implements EstrategiaMision {

  @Override
  public boolean soporta(TipoMision tipoMision) {
    return TipoMision.RACHA.equals(tipoMision);
  }

  @Override
  public void evaluarProgreso(EventoDonacion eventoDonacion, Progreso progreso) {
    if (eventoDonacion.exitosa()) return;

    LocalDateTime fechaHoraEventoDonacion = eventoDonacion.fechaHoraEventoDonacion();
    LocalDateTime fechaUltimaModificacionProgreso = progreso.getFechaHoraUltimaModificacion();

    if (fechaUltimaModificacionProgreso == null) {
      progreso.actualizarCantidadActual(1, fechaHoraEventoDonacion);
      return;
    }

    long cantidadMesesDiferencia = Period.between(
        fechaUltimaModificacionProgreso.toLocalDate().withDayOfMonth(1),
        fechaHoraEventoDonacion.toLocalDate().withDayOfMonth(1)
    ).toTotalMonths();

    if (cantidadMesesDiferencia == 1) {
      progreso.actualizarCantidadActual(progreso.getCantidadActual() + 1, fechaHoraEventoDonacion);
    } else if (cantidadMesesDiferencia > 1) {
      progreso.actualizarCantidadActual(1, fechaHoraEventoDonacion);
    }
  }
}
