package ar.edu.utn.frba.ddsi.donaciones.services;

import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesTotales.DonacionTotalCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesTotales.DonacionTotalResponse;
import java.util.List;

public interface DonacionesTotalesService {

  DonacionTotalResponse crearDonacion(DonacionTotalCreateRequest req);

  DonacionTotalResponse obtenerDonacionPorId(String id);

  List<DonacionTotalResponse> obtenerDonaciones();
}
