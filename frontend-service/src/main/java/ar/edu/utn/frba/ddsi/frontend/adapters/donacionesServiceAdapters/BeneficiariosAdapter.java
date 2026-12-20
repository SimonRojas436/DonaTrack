package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioPageDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioProfileDTO;

public interface BeneficiariosAdapter {

  default void verificarDisponibilidad() {}

  BeneficiarioPageDTO obtenerBeneficiarios(int page, int size);

  BeneficiarioDTO obtenerBeneficiarioPorId(String id);

  BeneficiarioProfileDTO obtenerPerfilBeneficiario(String usuarioId);

  BeneficiarioDTO crearBeneficiario(String usuarioId, BeneficiarioCreateDTO beneficiarioDTO);
}
