package ar.edu.utn.frba.ddsi.incentivos.entities.categorias;

import ar.edu.utn.frba.ddsi.incentivos.adapters.PublicadorHitosAdapter;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.EventoDonacion;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Progreso;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Mision;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.TipoMision;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.estrategiasMisiones.EstrategiaMision;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EvaluadorLudificacion {
  private final List<EstrategiaMision> estrategiaMisiones;
  private final PublicadorHitosAdapter publicadorHitosAdapter;

  public EvaluadorLudificacion(
      List<EstrategiaMision> estrategiaMisiones,
      PublicadorHitosAdapter publicadorHitosAdapter
  ) {
    this.estrategiaMisiones = estrategiaMisiones;
    this.publicadorHitosAdapter = publicadorHitosAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public List<Progreso> procesarImpacto(Donante donante, EventoDonacion eventoDonacion) {
    if (donante == null || donante.isEliminado() || donante.getProgresoActual() == null) {
      log.warn("⚠️ Donante nulo, eliminado o sin progreso asignado.");
      return List.of();
    }

    Progreso progresoPrevio = donante.getProgresoActual();
    System.out.println("🔍 [EVALUADOR] Misión actual: " + progresoPrevio.getMision().getNombre());
    System.out.println("🔍 [EVALUADOR] Tipo de misión: " + progresoPrevio.getMision().getTipoMision());
    
    EstrategiaMision estrategiaMisionActual = obtenerEstrategiaMision(progresoPrevio.getMision().getTipoMision());
    System.out.println("🔍 [EVALUADOR] Estrategia seleccionada: " + estrategiaMisionActual.getClass().getSimpleName());
    
    List<Progreso> progresosAfectados = donante.procesarImpactoDonacion(estrategiaMisionActual, eventoDonacion);

    if (progresoPrevio.isCompletado()) {
      notificarN8n(donante.getNombre(), progresoPrevio.getMision());
    }

    return progresosAfectados;
  }

  private EstrategiaMision obtenerEstrategiaMision(TipoMision tipoMision) {
    return estrategiaMisiones.stream()
        .filter(e -> e.soporta(tipoMision))
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException("No existe estrategia para el tipo: " + tipoMision));
  }

  private void notificarN8n(String usuario, Mision mision) {
    try {
      publicadorHitosAdapter.publicarHito(usuario, mision.getInsignia().getNombre(), mision.getInsignia().getDescripcion());
      log.info("📡 [N8N] Hito publicado con éxito.");
    } catch (Exception e) {
      log.error("⚠️ [N8N] Error de integración (continúa flujo normal): {}", e.getMessage());
    }
  }
}