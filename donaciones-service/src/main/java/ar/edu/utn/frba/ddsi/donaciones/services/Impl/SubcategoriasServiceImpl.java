package ar.edu.utn.frba.ddsi.donaciones.services.Impl;

import ar.edu.utn.frba.ddsi.donaciones.dtos.subcategorias.SubcategoriaCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.subcategorias.SubcategoriaResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.subcategorias.SubcategoriaUpdateRequest;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.donaciones.mappers.SubcategoriaMapper;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Categoria;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Subcategoria;
import ar.edu.utn.frba.ddsi.donaciones.repositories.CategoriasRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.SubcategoriasRepository;
import ar.edu.utn.frba.ddsi.donaciones.services.SubcategoriasService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SubcategoriasServiceImpl implements SubcategoriasService {
  private final SubcategoriasRepository subcategoriasRepository;
  private final CategoriasRepository categoriasRepository;
  private final SubcategoriaMapper subcategoriaMapper;

  public SubcategoriasServiceImpl(
      SubcategoriasRepository subcategoriasRepository,
      CategoriasRepository categoriasRepository,
      SubcategoriaMapper subcategoriaMapper
  ) {
    this.subcategoriasRepository = subcategoriasRepository;
    this.categoriasRepository = categoriasRepository;
    this.subcategoriaMapper = subcategoriaMapper;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional
  public SubcategoriaResponse crearSubcategoria(SubcategoriaCreateRequest req) {
    Categoria categoria = categoriasRepository.findById(req.categoriaId())
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró categoría con ID: " + req.categoriaId()));
    Subcategoria subcategoria = subcategoriaMapper.toEntity(req, categoria);
    Subcategoria subcategoriaGuardada = subcategoriasRepository.save(subcategoria);
    return subcategoriaMapper.toResponse(subcategoriaGuardada);
  }

  @Override
  @Transactional
  public SubcategoriaResponse actualizarSubcategoria(String id, SubcategoriaUpdateRequest req) {
    Subcategoria subcategoria = subcategoriasRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró subcategoría con ID: " + id));
    Categoria categoria = categoriasRepository.findById(req.categoriaId())
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró categoría con ID: " + req.categoriaId()));
    subcategoria.setNombre(req.nombre());
    subcategoria.setCategoria(categoria);
    subcategoria.setUnidadMedida(req.unidadMedida());
    subcategoria.setPerecedera(req.perecedera());
    Subcategoria subcategoriaActualizada = subcategoriasRepository.save(subcategoria);
    return subcategoriaMapper.toResponse(subcategoriaActualizada);
  }

  @Override
  @Transactional(readOnly = true)
  public SubcategoriaResponse obtenerSubcategoriaPorId(String id) {
    return subcategoriasRepository.findById(id)
        .map(subcategoriaMapper::toResponse)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró subcategoría con ID: " + id));
  }

  @Override
  @Transactional(readOnly = true)
  public List<SubcategoriaResponse> obtenerSubcategorias() {
    return subcategoriasRepository.findAll().stream()
        .map(subcategoriaMapper::toResponse)
        .collect(Collectors.toList());
  }

  @Override
  public void eliminarSubcategoriaPorId(String id) {
    Subcategoria subcategoria = subcategoriasRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró subcategoría con ID: " + id));
    subcategoria.eliminar();
    subcategoriasRepository.save(subcategoria);
  }
}
