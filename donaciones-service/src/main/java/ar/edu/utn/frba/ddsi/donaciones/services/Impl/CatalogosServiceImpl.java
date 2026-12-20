package ar.edu.utn.frba.ddsi.donaciones.services.Impl;

import ar.edu.utn.frba.ddsi.donaciones.dtos.catalogos.CatalogoResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.bienes.EstadoBien;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.UnidadMedida;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.Genero;
import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.TipoDocumento;
import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.TipoJuridico;
import ar.edu.utn.frba.ddsi.donaciones.services.CatalogosService;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CatalogosServiceImpl implements CatalogosService {

  @Override
  public List<CatalogoResponse> obtenerEstadosDonacion() {
    return Arrays.stream(EstadoDonacion.values())
        .map(e -> new CatalogoResponse(e.getCodigo(), e.getDescripcion()))
        .toList();
  }

  @Override
  public List<CatalogoResponse> obtenerEstadosBien() {
    return Arrays.stream(EstadoBien.values())
        .map(e -> new CatalogoResponse(e.getCodigo(), e.getDescripcion()))
        .toList();
  }

  @Override
  public List<CatalogoResponse> obtenerUnidadesMedida() {
    return Arrays.stream(UnidadMedida.values())
        .map(u -> new CatalogoResponse(u.getCodigo(), u.getDescripcion()))
        .toList();
  }

  @Override
  public List<CatalogoResponse> obtenerTiposDocumento() {
    return Arrays.stream(TipoDocumento.values())
        .map(t -> new CatalogoResponse(t.getCodigo(), t.getDescripcion()))
        .toList();
  }

  @Override
  public List<CatalogoResponse> obtenerGeneros() {
    return Arrays.stream(Genero.values())
        .map(g -> new CatalogoResponse(g.getCodigo(), g.getDescripcion()))
        .toList();
  }

  @Override
  public List<CatalogoResponse> obtenerTiposJuridicos() {
    return Arrays.stream(TipoJuridico.values())
        .map(t -> new CatalogoResponse(t.getCodigo(), t.getDescripcion()))
        .toList();
  }
}
