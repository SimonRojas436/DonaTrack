package ar.edu.utn.frba.ddsi.donaciones.services;

import ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios.BeneficiarioCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios.BeneficiarioProfileResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios.BeneficiarioResponse;

import ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios.BeneficiarioUpdateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesSegementadas.DonacionSegmentadaResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.necesidades.NecesidadResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BeneficiariosService {

  BeneficiarioResponse crearBeneficiario(String usuarioId, BeneficiarioCreateRequest req);

  BeneficiarioResponse obtenerBeneficiarioPorId(String id);

  BeneficiarioProfileResponse obtenerBeneficiarioPorUsuarioId(String usuarioId);

  Page<BeneficiarioResponse> obtenerBeneficiarios(Pageable pageable);

  Page<DonacionSegmentadaResponse> obtenerDonacionesAsignadasPorUsuarioId(String usuarioId, EstadoDonacion estado, String categoriaId, String subcategoriaId, Pageable pageable);

  Page<NecesidadResponse> obtenerNecesidadesPorUsuarioId(String usuarioId, Pageable pageable);

  BeneficiarioResponse actualizarBeneficiarioPorId(String id, BeneficiarioUpdateRequest req);

  void eliminarBeneficiarioPorId(String id);
}
