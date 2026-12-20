package ar.edu.utn.frba.ddsi.donaciones.services;

import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesSegementadas.DonacionSegmentadaResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donantes.DonanteHumanoCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donantes.DonanteJuridicoCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donantes.DonanteProfileResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donantes.DonanteResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DonantesService {

  DonanteResponse crearDonanteHumano(String usuarioId, DonanteHumanoCreateRequest req);

  DonanteResponse crearDonanteJuridico(String usuarioId, DonanteJuridicoCreateRequest req);

  DonanteResponse obtenerDonantePorId(String id);

  DonanteResponse obtenerDonantePorEmail(String email);

  DonanteProfileResponse obtenerDonantePorUsuarioId(String usuarioId);

  List<DonanteResponse> obtenerDonantes();

  Page<DonacionSegmentadaResponse> obtenerDonacionesSegmentadasPorUsuarioId(String usuarioId, EstadoDonacion estadoDonacion, String categoriaId, String subcategoriaId, Pageable pageable);

  void vincularUsuarioDonantePorId(String id, String usuarioId);

  void incentivarDonantesInactivos(int cantidadDiasInactividad);

  void eliminarDonantePorId(String id);
}
