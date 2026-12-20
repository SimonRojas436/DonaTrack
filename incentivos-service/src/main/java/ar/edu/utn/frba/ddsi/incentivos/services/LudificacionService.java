package ar.edu.utn.frba.ddsi.incentivos.services;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.EventoDonacion;

public interface LudificacionService {

  void procesarEventoDonacion(EventoDonacion evento);
}
