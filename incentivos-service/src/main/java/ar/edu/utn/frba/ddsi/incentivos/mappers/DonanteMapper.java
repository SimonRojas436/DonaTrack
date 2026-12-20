package ar.edu.utn.frba.ddsi.incentivos.mappers;

import ar.edu.utn.frba.ddsi.incentivos.dtos.donantes.CategoriaDonanteResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.donantes.DonanteCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.dtos.donantes.DonanteResponse;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import ar.edu.utn.frba.ddsi.incentivos.entities.categorias.CategoriaDonante;
import ar.edu.utn.frba.ddsi.incentivos.events.dtos.entrantes.CredencialesGeneradasEvent;
import ar.edu.utn.frba.ddsi.incentivos.events.dtos.entrantes.DonanteCreadoEvent;
import ar.edu.utn.frba.ddsi.incentivos.entities.metricas.Metricas;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {MisionMapper.class})
public interface DonanteMapper {

  @Mapping(target = "id", source = "request.id")
  @Mapping(target = "usuarioId", source = "request.usuarioId")
  @Mapping(target = "nombre", source = "request.nombre")
  @Mapping(target = "categoriaDonante", source = "categoria")
  @Mapping(target = "progresoActual", ignore = true)
  @Mapping(target = "eliminado", ignore = true)
  Donante toEntity(DonanteCreateRequest request, CategoriaDonante categoria);

  @Mapping(target = "id", source = "event.donanteId")
  @Mapping(target = "usuarioId", source = "event.usuarioId")
  @Mapping(target = "nombre", source = "event.nombre")
  @Mapping(target = "categoriaDonante", source = "categoria")
  @Mapping(target = "progresoActual", ignore = true)
  @Mapping(target = "eliminado", ignore = true)
  Donante toEntity(DonanteCreadoEvent event, CategoriaDonante categoria);

  @Mapping(target = "id", source = "event.donanteId")
  @Mapping(target = "usuarioId", source = "event.usuarioId")
  @Mapping(target = "nombre", source = "event.nombre")
  @Mapping(target = "categoriaDonante", source = "categoria")
  @Mapping(target = "progresoActual", ignore = true)
  @Mapping(target = "eliminado", ignore = true)
  Donante toEntity(CredencialesGeneradasEvent event, CategoriaDonante categoria);

  @Mapping(target = "id", source = "donante.id")
  @Mapping(target = "nombre", source = "donante.nombre")
  @Mapping(target = "nombreCategoria", source = "donante.categoriaDonante.descripcion")
  DonanteResponse toResponse(Donante donante);

  @Mapping(target = "id", source = "donante.categoriaDonante.id")
  @Mapping(target = "descripcion", source = "donante.categoriaDonante.descripcion")
  @Mapping(target = "misiones", source = "donante.categoriaDonante.misiones")
  @Mapping(target = "siguienteCategoriaId", source = "donante.categoriaDonante.siguienteCategoria.id")
  @Mapping(target = "siguienteCategoriaDescripcion", source = "donante.categoriaDonante.siguienteCategoria.descripcion")
  @Mapping(target = "donacionesRealizadas", ignore = true)
  @Mapping(target = "donacionesParaSiguienteNivel", ignore = true)
  CategoriaDonanteResponse toCategoriaDonanteResponse(Donante donante);

  default CategoriaDonanteResponse toCategoriaDonanteResponse(Donante donante, List<Metricas> metricasAcumuladas) {
    CategoriaDonanteResponse response = toCategoriaDonanteResponse(donante);
    
    int donacionesRealizadas = metricasAcumuladas.stream().mapToInt(Metricas::getCantidadDonaciones).sum();
    int donacionesParaSiguienteNivel = 0;
    
    if (donante.getProgresoActual() != null && !donante.getProgresoActual().isCompletado()) {
      donacionesParaSiguienteNivel = donante.getProgresoActual().distanciaAObjetivo();
    }
    
    return new CategoriaDonanteResponse(
        response.id(),
        response.descripcion(),
        response.misiones(),
        response.siguienteCategoriaId(),
        response.siguienteCategoriaDescripcion(),
        donacionesRealizadas,
        donacionesParaSiguienteNivel
    );
  }
}