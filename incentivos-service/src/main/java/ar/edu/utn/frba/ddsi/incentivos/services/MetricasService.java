package ar.edu.utn.frba.ddsi.incentivos.services;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.EventoDonacion;

public interface MetricasService {

  void registrarEvento(EventoDonacion evento);
}
