package ar.edu.utn.frba.ddsi.donaciones.services.Impl;

import ar.edu.utn.frba.ddsi.donaciones.dtos.categorias.CategoriaCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.categorias.CategoriaResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.categorias.CategoriaUpdateRequest;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.donaciones.mappers.CategoriaMapper;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Categoria;
import ar.edu.utn.frba.ddsi.donaciones.repositories.CategoriasRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.SubcategoriasRepository;
import ar.edu.utn.frba.ddsi.donaciones.services.CategoriasService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CategoriasServiceImpl implements CategoriasService {
  private final CategoriasRepository categoriasRepository;
  private final SubcategoriasRepository suscategoriasRepository;
  private final CategoriaMapper categoriaMapper;

  public CategoriasServiceImpl(
      CategoriasRepository categoriasRepository,
      SubcategoriasRepository suscategoriasRepository,
      CategoriaMapper categoriaMapper
  ) {
    this.categoriasRepository = categoriasRepository;
    this.suscategoriasRepository = suscategoriasRepository;
    this.categoriaMapper = categoriaMapper;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional
  public CategoriaResponse crearCategoria(CategoriaCreateRequest req) {
    Categoria categoria = categoriaMapper.toEntity(req);
    Categoria categoriaGuardada = categoriasRepository.save(categoria);
    return categoriaMapper.toResponse(categoriaGuardada);
  }

  @Override
  @Transactional
  public CategoriaResponse actualizarCategoria(String id, CategoriaUpdateRequest req) {
    Categoria categoria = categoriasRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró categoría con ID: " + id));
    categoria.setNombre(req.nombre());
    Categoria categoriaActualizada = categoriasRepository.save(categoria);
    return categoriaMapper.toResponse(categoriaActualizada);
  }

  @Override
  @Transactional(readOnly = true)
  public CategoriaResponse obtenerCategoriaPorId(String id) {
    return categoriasRepository.findById(id)
        .map(categoriaMapper::toResponse)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró categoría con ID: " + id));
  }

  @Override
  @Transactional(readOnly = true)
  public List<CategoriaResponse> obtenerCategorias() {
    return categoriasRepository.findAll().stream()
        .map(categoriaMapper::toResponse)
        .collect(Collectors.toList());
  }

  @Override
  @Transactional
  public void eliminarCategoriaPorId(String id) {
    Categoria categoria = categoriasRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró categoría con ID: " + id));
    categoria.eliminar();
    categoriasRepository.save(categoria);
    suscategoriasRepository.softDeleteByCategoriaId(id);
  }
}
