package ar.edu.utn.frba.ddsi.incentivos.services.impl;

import ar.edu.utn.frba.ddsi.incentivos.dtos.categorias.CategoriaCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.dtos.categorias.CategoriaResponse;
import ar.edu.utn.frba.ddsi.incentivos.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.incentivos.mappers.CategoriaMapper;
import ar.edu.utn.frba.ddsi.incentivos.entities.categorias.CategoriaDonante;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Mision;
import ar.edu.utn.frba.ddsi.incentivos.repositories.CategoriasRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.MisionesRepository;
import ar.edu.utn.frba.ddsi.incentivos.services.CategoriasService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CategoriasServiceImpl implements CategoriasService {
  private final CategoriasRepository categoriasRepository;
  private final MisionesRepository misionesRepository;
  private final CategoriaMapper categoriaMapper;

  public CategoriasServiceImpl(
      CategoriasRepository categoriasRepository,
      MisionesRepository misionesRepository,
      CategoriaMapper categoriaMapper
  ) {
    this.categoriasRepository = categoriasRepository;
    this.misionesRepository = misionesRepository;
    this.categoriaMapper = categoriaMapper;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public CategoriaResponse crearCategoria(CategoriaCreateRequest req) {
    List<Mision> misiones = misionesRepository.findAllById(req.misionesIds());
    if (misiones.isEmpty()) {
      throw new ResourceNotFoundException("No se encontraron misiones válidas con los IDs proporcionados");
    }

    CategoriaDonante siguienteCategoria = null;
    if (req.siguienteCategoriaId() != null) {
      siguienteCategoria = categoriasRepository.findById(req.siguienteCategoriaId())
          .orElseThrow(() -> new ResourceNotFoundException("No se encontró la categoría siguiente con ID: " + req.siguienteCategoriaId()));
    }

    CategoriaDonante categoria = categoriaMapper.toEntity(req, misiones, siguienteCategoria);
    CategoriaDonante categoriaGuardada = categoriasRepository.save(categoria);

    return categoriaMapper.toResponse(categoriaGuardada);
  }

  @Override
  public CategoriaResponse obtenerCategoriaPorId(String id) {
    return categoriasRepository.findById(id)
        .map(categoriaMapper::toResponse)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró categoría con ID: " + id));
  }

  @Override
  public List<CategoriaResponse> obtenerCategorias() {
    return categoriasRepository.findAll().stream()
        .map(categoriaMapper::toResponse)
        .toList();
  }
}
