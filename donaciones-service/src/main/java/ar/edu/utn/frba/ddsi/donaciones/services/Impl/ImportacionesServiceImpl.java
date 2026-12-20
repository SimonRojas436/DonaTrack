package ar.edu.utn.frba.ddsi.donaciones.services.Impl;

import ar.edu.utn.frba.ddsi.donaciones.adapters.FileStorageAdapter;
import ar.edu.utn.frba.ddsi.donaciones.dtos.importaciones.DonanteImportCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.importaciones.ImportacionResponse;
import ar.edu.utn.frba.ddsi.donaciones.events.publishers.DonanteEventPublisher;
import ar.edu.utn.frba.ddsi.donaciones.events.publishers.ImportacionEventPublisher;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.AlreadyProcessedException;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.IntegrationException;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.donaciones.mappers.ImportacionMapper;
import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.Donante;
import ar.edu.utn.frba.ddsi.donaciones.entities.importaciones.Importacion;
import ar.edu.utn.frba.ddsi.donaciones.entities.importaciones.lectores.LectorArchivo;
import ar.edu.utn.frba.ddsi.donaciones.repositories.DonantesRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.ImportacionesRepository;
import ar.edu.utn.frba.ddsi.donaciones.services.ImportacionesService;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ImportacionesServiceImpl implements ImportacionesService {
  private final ImportacionesRepository importacionesRepository;
  private final DonantesRepository donantesRepository;
  private final FileStorageAdapter fileStorageAdapter;
  private final ImportacionMapper importacionMapper;
  private final LectorArchivo lectorArchivo;
  private final ImportacionEventPublisher importacionEventPublisher;
  private final DonanteEventPublisher donanteEventPublisher;

  public ImportacionesServiceImpl(
      ImportacionesRepository importacionesRepository,
      DonantesRepository donantesRepository,
      FileStorageAdapter fileStorageAdapter,
      ImportacionMapper importacionMapper, 
      LectorArchivo lectorArchivo,
      ImportacionEventPublisher importacionEventPublisher,
      DonanteEventPublisher donanteEventPublisher
  ) {
    this.importacionesRepository = importacionesRepository;
    this.donantesRepository = donantesRepository;
    this.fileStorageAdapter = fileStorageAdapter;
    this.importacionMapper = importacionMapper;
    this.lectorArchivo = lectorArchivo;
    this.importacionEventPublisher = importacionEventPublisher;
    this.donanteEventPublisher = donanteEventPublisher;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional
  public ImportacionResponse subirArchivo(MultipartFile archivo) {
    System.out.println("📥 [BACKEND] Archivo recibido: " + archivo.getOriginalFilename()
        + " | Tamaño: " + archivo.getSize() + " bytes");
    String path = "importaciones/" + UUID.randomUUID() + "-" + archivo.getOriginalFilename();
    String contentType = archivo.getContentType() != null ? archivo.getContentType() : "text/csv";
    try {
      fileStorageAdapter.subirArchivo(path, archivo.getInputStream(), archivo.getSize(), contentType);
      Importacion importacion = new Importacion(archivo.getOriginalFilename(), path);
      Importacion importacionGuardada = importacionesRepository.save(importacion);
      importacionEventPublisher.publicarNuevaImportacion(importacionGuardada);
      return importacionMapper.toResponse(importacionGuardada);
    } catch (Exception e) {
      throw new IntegrationException("Error al leer el flujo del archivo para la subida");
    }
  }

  @Override
  public void procesarArchivo(String id) {
    Importacion importacion = importacionesRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró importacion con ID: " + id));

    if (importacion.isProcesada()) {
      throw new AlreadyProcessedException("La importación con ID " + id + " ya fue procesada y no puede modificarse.");
    }

    try (InputStream inputStream = fileStorageAdapter.descargarArchivo(importacion.getRutaArchivo())) {
      List<DonanteImportCreateRequest> donantesImport = lectorArchivo.importarUsando(importacion.getRutaArchivo(), inputStream);

      for (DonanteImportCreateRequest donante : donantesImport) {
        try {
          procesarRegistroDonante(donante);
        } catch (Exception e) {
          System.err.println("⚠️ Error en fila con email [" + donante.email() + "]: " + e.getMessage());
        }
      }

      importacion.marcarComoProcesada();
      importacionesRepository.save(importacion);
    } catch (IOException e) {
      throw new IntegrationException("Error crítico de infraestructura al procesar la importación " + id);
    }
  }

  @Override
  public List<ImportacionResponse> obtenerImportacionesRecientes() {
    return importacionesRepository.findTop3ByOrderByFechaCreacionDesc()
        .stream()
        .map(importacionMapper::toResponse)
        .toList();
  }

  @Transactional
  public void procesarRegistroDonante(DonanteImportCreateRequest req) {
    String email = req.email() != null
        ? req.email().replace("\uFEFF", "").replace("\"", "").trim().toLowerCase()
        : "";
    donantesRepository.findByEmail(email).ifPresentOrElse(
        d -> {
          d.setNombre(req.nombre());
          d.setTipoDocumento(req.tipoDocumento());
          d.setDocumento(req.documento());
          donantesRepository.save(d);
        },
        () -> {
          Donante donante = new Donante(
              null,
              req.nombre(), null, null, null,
              req.tipoDocumento(), req.documento(), req.tipoPersona(),
              null, null, email
          );
          Donante donanteGuardado = donantesRepository.save(donante);
          donanteEventPublisher.publicarDonanteImportado(donanteGuardado, req.telefono());
        }
    );
  }
}
