package ar.edu.utn.frba.ddsi.notificaciones.services.impl;

import ar.edu.utn.frba.ddsi.notificaciones.dtos.catalogos.CatalogoResponse;
import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.mediosContacto.TipoContacto;
import ar.edu.utn.frba.ddsi.notificaciones.services.CatalogosService;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CatalogosServiceImpl implements CatalogosService {

  @Override
  public List<CatalogoResponse> obtenerTiposContacto() {
    return Arrays.stream(TipoContacto.values())
        .map(e -> new CatalogoResponse(e.getCodigo(), e.getDescripcion()))
        .toList();
  }
}
