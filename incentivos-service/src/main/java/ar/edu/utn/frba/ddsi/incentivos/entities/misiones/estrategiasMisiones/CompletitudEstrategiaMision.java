package ar.edu.utn.frba.ddsi.incentivos.entities.misiones.estrategiasMisiones;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.EventoDonacion;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Progreso;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.TipoMision;
import ar.edu.utn.frba.ddsi.incentivos.repositories.DonacionesRepository;
import org.springframework.stereotype.Component;

@Component
public class CompletitudEstrategiaMision implements EstrategiaMision {

  @Override
  public boolean soporta(TipoMision tipoMision) {
    return TipoMision.COMPLETITUD.equals(tipoMision);
  }

  @Override
  public void evaluarProgreso(EventoDonacion eventoDonacion, Progreso progreso) {
    System.out.println("🔍 [COMPLETITUD] Evaluando progreso para donación ID: " + eventoDonacion.donacionId());
    System.out.println("🔍 [COMPLETITUD] Categoría de la donación: " + eventoDonacion.categoria());
    System.out.println("🔍 [COMPLETITUD] Exitosa: " + eventoDonacion.exitosa());
    
    if (eventoDonacion.exitosa()) {
      System.out.println("🔍 [COMPLETITUD] RETURN: Donación es exitosa");
      return;
    }

    System.out.println("🔍 [COMPLETITUD] Registrando categoría antes: " + progreso.getCantidadCategoriasUnicas() + " categorías únicas");
    progreso.registrarCategoria(eventoDonacion.categoria());
    System.out.println("🔍 [COMPLETITUD] Registrando categoría después: " + progreso.getCantidadCategoriasUnicas() + " categorías únicas");

    progreso.actualizarCantidadActual(progreso.getCantidadCategoriasUnicas(), eventoDonacion.fechaHoraEventoDonacion());
    System.out.println("🔍 [COMPLETITUD] Cantidad actual actualizada a: " + progreso.getCantidadActual());
  }
}
