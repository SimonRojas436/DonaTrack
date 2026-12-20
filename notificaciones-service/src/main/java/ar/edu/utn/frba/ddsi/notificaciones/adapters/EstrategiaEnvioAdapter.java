package ar.edu.utn.frba.ddsi.notificaciones.adapters;

import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.mediosContacto.TipoContacto;

public interface EstrategiaEnvioAdapter {

  boolean soporta(TipoContacto tipo);

  void enviar(String destino, String asunto, String cuerpo);
}