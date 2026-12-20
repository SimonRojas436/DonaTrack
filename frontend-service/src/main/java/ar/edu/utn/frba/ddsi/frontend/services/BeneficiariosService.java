package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.BeneficiariosAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioPageDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioProfileDTO;
import org.springframework.stereotype.Service;

@Service
public class BeneficiariosService {
  private final BeneficiariosAdapter beneficiariosAdapter;

  public BeneficiariosService(
      BeneficiariosAdapter beneficiariosAdapter
  ) {
    this.beneficiariosAdapter = beneficiariosAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public BeneficiarioPageDTO obtenerBeneficiarios(int page, int size) {
    return beneficiariosAdapter.obtenerBeneficiarios(page, size);
  }

  public BeneficiarioDTO obtenerBeneficiarioPorId(String id) {
    return beneficiariosAdapter.obtenerBeneficiarioPorId(id);
  }

  public BeneficiarioProfileDTO obtenerPerfilBeneficiario(String usuarioId) {
    return beneficiariosAdapter.obtenerPerfilBeneficiario(usuarioId);
  }
}
