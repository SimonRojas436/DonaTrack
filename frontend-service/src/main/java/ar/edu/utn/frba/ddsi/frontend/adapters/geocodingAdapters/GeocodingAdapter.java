package ar.edu.utn.frba.ddsi.frontend.adapters.geocodingAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.geocoding.UbicacionSugeridaDTO;
import java.util.List;

public interface GeocodingAdapter {

  List<UbicacionSugeridaDTO> buscarPorDireccion(String direccion);
}
