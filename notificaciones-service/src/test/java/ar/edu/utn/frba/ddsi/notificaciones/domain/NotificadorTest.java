package ar.edu.utn.frba.ddsi.notificaciones.domain;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class NotificadorTest {

  /*@Test
  void deberiaEnviarNotificacionYMarcarlaComoCompletada() {
    EstrategiaEnvio estrategiaEnvioMock = mock(EstrategiaEnvio.class);
    EstrategiaFactory estrategiaFactoryMock = mock(EstrategiaFactory.class);
    when(estrategiaFactoryMock.obtenerEstrategia(any())).thenReturn(estrategiaEnvioMock);

    Notificador notificador = new Notificador(estrategiaFactoryMock);

    Destinatario destinatario = new Destinatario("Sofia", new SMS("+54 11 5555-5555"));
    Notificacion notificacion = new Notificacion(destinatario, "Donación asignada");

    notificador.notificar(notificacion);


    verify(estrategiaFactoryMock, times(1)).obtenerEstrategia(destinatario.getMedioDeContacto());
    verify(estrategiaEnvioMock, times(1)).enviar(notificacion);
    Assertions.assertTrue(notificacion.getCompletada());
  }*/
}
