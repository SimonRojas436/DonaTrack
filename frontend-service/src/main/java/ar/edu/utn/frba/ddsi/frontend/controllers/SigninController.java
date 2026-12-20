package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.adapters.autenticacionServiceAdapters.AutenticacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.BeneficiariosAdapter;
import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.DonantesAdapter;
import ar.edu.utn.frba.ddsi.frontend.adapters.geocodingAdapters.GeocodingAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.archivos.ArchivoSubidoDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.AutenticacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.RefreshTokenDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.RegisterDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.catalogos.CatalogoDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteHumanoCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteJuridicoCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.geocoding.UbicacionSugeridaDTO;
import ar.edu.utn.frba.ddsi.frontend.entities.Rol;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.services.ArchivosService;
import ar.edu.utn.frba.ddsi.frontend.services.CatalogosService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/signin")
public class SigninController {
  private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

  private final CatalogosService catalogosService;
  private final AutenticacionesAdapter autenticacionesAdapter;
  private final DonantesAdapter donantesAdapter;
  private final BeneficiariosAdapter beneficiariosAdapter;
  private final GeocodingAdapter geocodingAdapter;
  private final ArchivosService archivosService;
  private final Key jwtKey;

  public SigninController(
      CatalogosService catalogosService,
      AutenticacionesAdapter autenticacionesAdapter,
      DonantesAdapter donantesAdapter,
      BeneficiariosAdapter beneficiariosAdapter,
      GeocodingAdapter geocodingAdapter,
      ArchivosService archivosService,
      @Value("${jwt.secret}") String jwtSecret
  ) {
    this.catalogosService = catalogosService;
    this.autenticacionesAdapter = autenticacionesAdapter;
    this.donantesAdapter = donantesAdapter;
    this.beneficiariosAdapter = beneficiariosAdapter;
    this.geocodingAdapter = geocodingAdapter;
    this.archivosService = archivosService;
    this.jwtKey = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping
  public String mostrarSignin(Model model) {
    List<CatalogoDTO> tiposDocumento = catalogosService.obtenerTiposDocumento();
    List<CatalogoDTO> generos = catalogosService.obtenerGeneros();
    List<CatalogoDTO> tiposJuridicos = catalogosService.obtenerTiposJuridicos();
    List<CatalogoDTO> mediosContacto = catalogosService.obtenerMediosContacto();

    model.addAttribute("tiposDocumento", tiposDocumento);
    model.addAttribute("generos", generos);
    model.addAttribute("tiposJuridicos", tiposJuridicos);
    model.addAttribute("mediosContacto", mediosContacto);

    return "views/signin/signin";
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping("/geocoding")
  public ResponseEntity<List<UbicacionSugeridaDTO>> geocoding(
      @RequestParam(required = false) String direccion
  ) {
    if (direccion == null || direccion.trim().length() < 4) {
      return ResponseEntity.ok(List.of());
    }
    return ResponseEntity.ok(geocodingAdapter.buscarPorDireccion(direccion.trim()));
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  private String extractUserIdFromToken(String token) {
    Claims claims = Jwts.parserBuilder()
        .setSigningKey(jwtKey)
        .build()
        .parseClaimsJws(token)
        .getBody();
    return claims.getSubject();
  }

  private void limpiarSesionFallida(HttpServletRequest request, AutenticacionDTO autenticacion) {
    request.getSession().removeAttribute("accessToken");
    request.getSession().removeAttribute("refreshToken");
    if (autenticacion != null && autenticacion.refreshToken() != null) {
      autenticacionesAdapter.logout(new RefreshTokenDTO(autenticacion.refreshToken()));
    }
  }

  private String extraerMensajeError(Exception e) {
    Throwable causa = e;
    while (causa != null) {
      if (causa instanceof WebClientResponseException webEx) {
        String mensajeJson = extraerMensajeDeJson(webEx.getResponseBodyAsString());
        if (mensajeJson != null) return mensajeJson;

        if (webEx.getStatusCode().value() == 409) {
          return "El correo electrónico ya se encuentra registrado.";
        }
        if (webEx.getStatusCode().value() == 400) {
          return "Los datos ingresados no son válidos (verificá el correo y que la contraseña cumpla los requisitos).";
        }
      }
      String mensajeJson = extraerMensajeDeJson(causa.getMessage());
      if (mensajeJson != null) return mensajeJson;
      causa = causa.getCause();
    }
    if (e instanceof IllegalArgumentException && e.getMessage() != null && !e.getMessage().contains("{")) {
      return e.getMessage();
    }
    return "No se pudo completar el registro. Verificá los datos e intentá nuevamente.";
  }

  private String extraerMensajeDeJson(String texto) {
    if (texto == null) return null;
    int inicio = texto.indexOf('{');
    int fin = texto.lastIndexOf('}');
    if (inicio < 0 || fin <= inicio) return null;
    try {
      JsonNode json = OBJECT_MAPPER.readTree(texto.substring(inicio, fin + 1));
      if (json.hasNonNull("message")) return json.get("message").asText();
      if (json.hasNonNull("detail")) return json.get("detail").asText();
    } catch (Exception ignored) {
    }
    return null;
  }

  @PostMapping("/humano")
  public String registrarDonanteHumano(
      @Valid DonanteHumanoCreateDTO donanteDTO,
      BindingResult bindingResult,
      String password,
      HttpServletRequest request,
      RedirectAttributes redirectAttributes
  ) {
    if (bindingResult.hasErrors()) {
      String detalle = bindingResult.getAllErrors().get(0).getDefaultMessage();
      redirectAttributes.addFlashAttribute("mensaje", "Formulario inválido: " + detalle);
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
      return "redirect:/signin";
    }

    AutenticacionDTO autenticacion = null;
    try {
      donantesAdapter.verificarDisponibilidad();

      RegisterDTO registerDTO = new RegisterDTO(donanteDTO.email(), password, Rol.DONANTE);
      autenticacion = autenticacionesAdapter.register(registerDTO);

      request.getSession().setAttribute("accessToken", autenticacion.accessToken());
      request.getSession().setAttribute("refreshToken", autenticacion.refreshToken());

      String usuarioId = extractUserIdFromToken(autenticacion.accessToken());
      donantesAdapter.crearDonanteHumano(usuarioId, donanteDTO);

      redirectAttributes.addFlashAttribute("mensaje", "¡Registro exitoso! Bienvenido a DonaTrack.");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
      return "redirect:/home";

    } catch (ServiceNotAvailableException e) {
      limpiarSesionFallida(request, autenticacion);
      redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
      return "redirect:/signin";
    } catch (Exception e) {
      limpiarSesionFallida(request, autenticacion);
      e.printStackTrace();
      redirectAttributes.addFlashAttribute("mensaje", extraerMensajeError(e));
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
      return "redirect:/signin";
    }
  }

  @PostMapping("/juridico")
  public String registrarDonanteJuridico(
      String razonSocial,
      String tipoDocumento,
      String documento,
      String tipoJuridico,
      String rubro,
      String direccion,
      String email,
      String telefono,
      String medioContactoPredeterminado,
      String correosRepresentantes,
      String password,
      HttpServletRequest request,
      RedirectAttributes redirectAttributes
  ) {
    AutenticacionDTO autenticacion = null;
    try {
      if (correosRepresentantes == null || correosRepresentantes.isBlank()) {
        throw new IllegalArgumentException("Debe registrar al menos un correo electrónico de representante.");
      }
      List<String> correosList = List.of(correosRepresentantes.split(","))
          .stream()
          .map(String::trim)
          .filter(emailt -> !emailt.isBlank())
          .toList();

      if (correosList.isEmpty()) {
        throw new IllegalArgumentException("Debe registrar al menos un correo electrónico de representante válido.");
      }

      donantesAdapter.verificarDisponibilidad();

      RegisterDTO registerDTO = new RegisterDTO(email, password, Rol.DONANTE);
      autenticacion = autenticacionesAdapter.register(registerDTO);

      request.getSession().setAttribute("accessToken", autenticacion.accessToken());
      request.getSession().setAttribute("refreshToken", autenticacion.refreshToken());

      String usuarioId = extractUserIdFromToken(autenticacion.accessToken());

      DonanteJuridicoCreateDTO donanteDTO = new DonanteJuridicoCreateDTO(
          razonSocial,
          tipoDocumento,
          documento,
          tipoJuridico,
          rubro,
          direccion,
          email,
          telefono,
          medioContactoPredeterminado,
          correosList
      );

      donantesAdapter.crearDonanteJuridico(usuarioId, donanteDTO);

      redirectAttributes.addFlashAttribute("mensaje", "¡Registro exitoso! Bienvenido a DonaTrack.");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
      return "redirect:/home";

    } catch (ServiceNotAvailableException e) {
      limpiarSesionFallida(request, autenticacion);
      redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
      return "redirect:/signin";
    } catch (Exception e) {
      limpiarSesionFallida(request, autenticacion);
      e.printStackTrace();
      redirectAttributes.addFlashAttribute("mensaje", extraerMensajeError(e));
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
      return "redirect:/signin";
    }
  }

  @PostMapping("/beneficiario")
  public String registrarBeneficiario(
      String razonSocial,
      String direccion,
      String descripcion,
      @RequestParam("foto") MultipartFile foto,
      Double latitud,
      Double longitud,
      String email,
      String telefono,
      String correosRepresentantes,
      String password,
      HttpServletRequest request,
      RedirectAttributes redirectAttributes
  ) {
    AutenticacionDTO autenticacion = null;
    try {
      if (foto == null || foto.isEmpty()) {
        throw new IllegalArgumentException("La foto de la entidad beneficiaria es obligatoria.");
      }

      if (correosRepresentantes == null || correosRepresentantes.isBlank()) {
        throw new IllegalArgumentException("Debe registrar al menos un correo electrónico de representante.");
      }
      List<String> correosList = List.of(correosRepresentantes.split(","))
          .stream()
          .map(String::trim)
          .filter(emailt -> !emailt.isBlank())
          .toList();

      if (correosList.isEmpty()) {
        throw new IllegalArgumentException("Debe registrar al menos un correo electrónico de representante válido.");
      }

      beneficiariosAdapter.verificarDisponibilidad();

      RegisterDTO registerDTO = new RegisterDTO(email, password, Rol.BENEFICIARIO);
      autenticacion = autenticacionesAdapter.register(registerDTO);

      request.getSession().setAttribute("accessToken", autenticacion.accessToken());
      request.getSession().setAttribute("refreshToken", autenticacion.refreshToken());

      String usuarioId = extractUserIdFromToken(autenticacion.accessToken());

      ArchivoSubidoDTO archivoSubido = archivosService.subirFoto(foto, "comprobantes");

      BeneficiarioCreateDTO beneficiarioDTO = new BeneficiarioCreateDTO(
          razonSocial,
          telefono,
          email,
          descripcion,
          archivoSubido.url(),
          direccion,
          latitud,
          longitud,
          correosList
      );
      beneficiariosAdapter.crearBeneficiario(usuarioId, beneficiarioDTO);

      redirectAttributes.addFlashAttribute("mensaje", "¡Registro exitoso! Bienvenido a DonaTrack.");
      redirectAttributes.addFlashAttribute("tipoMensaje", "success");
      return "redirect:/home";

    } catch (ServiceNotAvailableException e) {
      limpiarSesionFallida(request, autenticacion);
      redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
      return "redirect:/signin";
    } catch (Exception e) {
      limpiarSesionFallida(request, autenticacion);
      e.printStackTrace();
      redirectAttributes.addFlashAttribute("mensaje", extraerMensajeError(e));
      redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
      return "redirect:/signin";
    }
  }
}