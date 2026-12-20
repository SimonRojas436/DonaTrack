package ar.edu.utn.frba.ddsi.donaciones.entities.asignadores;

import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.Necesidad;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;

public interface AlgoritmoAsignacion {

  TipoAlgoritmoAsignacion getTipo();

  double calcularScore(DonacionSegmentada donacion, Necesidad necesidad);
}
