<div align="center">

# 🚚 DonaTrack

### Sistema de Gestión y Trazabilidad de Donaciones

Plataforma distribuida para organizar, registrar y monitorear donaciones de bienes materiales
desde su recepción en depósito hasta su entrega a entidades beneficiarias.

![Java 21](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.5-6DB33F?logo=springboot&logoColor=white)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2025.1.1-6DB33F?logo=spring&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9+-C71A36?logo=apachemaven&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white)
![MongoDB](https://img.shields.io/badge/MongoDB-7-47A248?logo=mongodb&logoColor=white)
![RabbitMQ](https://img.shields.io/badge/RabbitMQ-3-FF6600?logo=rabbitmq&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?logo=docker&logoColor=white)
![Prometheus](https://img.shields.io/badge/Prometheus-Monitoring-E6522C?logo=prometheus&logoColor=white)
![Grafana](https://img.shields.io/badge/Grafana-Dashboards-F46800?logo=grafana&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-SSR-005F0F?logo=thymeleaf&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-HS256-000000?logo=jsonwebtokens&logoColor=white)
![UTN FRBA](https://img.shields.io/badge/UTN%20FRBA-DDSI%202026-00529B)

**[Sobre el proyecto](#-sobre-donatrack)** ·
**[Funcionalidades](#-funcionalidades-principales)** ·
**[Arquitectura](#-arquitectura-del-sistema)** ·
**[Stack](#-stack-tecnológico)** ·
**[Seguridad y APIs](#-seguridad-apis-y-resiliencia)** ·
**[Observabilidad](#-observabilidad-y-monitoreo)** ·
**[Puesta en marcha](#-puesta-en-marcha-y-pruebas)** ·
**[Documentación](#-documentación-y-archivos-de-referencia)** ·
**[Equipo](#-equipo-y-créditos-académicos)**

</div>

---

## 📋 Tabla de contenidos

- [Sobre DonaTrack](#-sobre-donatrack)
- [Funcionalidades principales](#-funcionalidades-principales)
- [Arquitectura del sistema](#-arquitectura-del-sistema)
- [Stack tecnológico](#-stack-tecnológico)
- [Seguridad, APIs y resiliencia](#-seguridad-apis-y-resiliencia)
- [Observabilidad y monitoreo](#-observabilidad-y-monitoreo)
- [Integraciones externas](#-integraciones-externas)
- [Estructura del repositorio](#-estructura-del-repositorio)
- [Puesta en marcha y pruebas](#-puesta-en-marcha-y-pruebas)
- [Galería de capturas y diagramas](#-galería-de-capturas-y-diagramas)
- [Documentación y archivos de referencia](#-documentación-y-archivos-de-referencia)
- [Equipo y créditos académicos](#-equipo-y-créditos-académicos)

---

## 🎯 Sobre DonaTrack

DonaTrack nace como respuesta a una problemática real del ámbito solidario: una organización
sin fines de lucro que recibe y distribuye donaciones de bienes materiales carecía de un sistema
unificado para gestionarlas, lo que provocaba desorden, duplicación de registros y baja
transparencia sobre el destino de los recursos.

El sistema cubre el ciclo completo de una donación:

1. **Recepción**: el administrador registra donaciones en el depósito y da de alta donantes
   (humanos o jurídicos) e importación masiva de donantes históricos vía CSV.
2. **Asignación**: algoritmos de *matchmaking* proponen entidades beneficiarias según
   necesidades declaradas, ponderando texto, volumen y tipo de bien.
3. **Logística**: planificación de camiones y rutas de entrega integradas con un servicio
   externo de generación de rutas, con seguimiento en tiempo real.
4. **Entrega y trazabilidad**: la entidad beneficiaria confirma la recepción con fotos y el
   sistema audita cada cambio de estado de la donación.
5. **Incentivos**: misiones, insignias, categorías y rankings mensuales para donantes activos.
6. **Notificaciones**: alertas por email (SMTP), SMS y WhatsApp ante eventos del ciclo.

### Roles del sistema

Los roles implementados en `autenticacion-service` (`Rol.java`) son:

| Rol | Descripción |
| :-- | :---------- |
| 👤 **DONANTE** | Persona humana o jurídica que registra donaciones, consulta su historial, accede a incentivos y sigue entregas en mapa. |
| 🏢 **BENEFICIARIO** | Entidad beneficiaria que declara necesidades materiales, recibe asignaciones y confirma entregas con evidencia fotográfica. |
| 🛠️ **ADMINISTRADOR** | Opera el depósito: alta de donantes/beneficiarios, registro de donaciones, asignaciones, camiones, importaciones CSV y rankings. |

---

## ✨ Funcionalidades principales

### 🧑‍💼 Donantes e importación masiva (`donaciones-service`)

- Alta de donantes **humanos** y **jurídicos** (persona física / jurídica).
- Perfil de donante con métricas propias (`/donantes/perfil`).
- **Importación masiva de donantes desde CSV** (`POST /servicio-donaciones/importaciones`),
  con procesamiento asincrónico vía RabbitMQ y soporte para archivos de más de 10.000 filas.
  Archivo de prueba incluido: [`docs/files/donantes_import_20000_UTF8_BOM.csv`](./docs/files/donantes_import_20000_UTF8_BOM.csv)
  (20.000 registros, columnas `TipoPersona,TipoDoc,Documento,Nombre/Razón Social,Email,Teléfono`).
- Activación automática de usuarios donantes: al importarse un donante, `autenticacion-service`
  genera credenciales temporales y las notifica por el evento `autenticacion.usuario.credenciales-generadas`.

### 📦 Donaciones, catálogo y asignación (`donaciones-service`)

- Registro de donaciones con **bienes** (nombre, marca, vencimiento, peso, volumen, perecedera,
  foto) organizados en **categorías → subcategorías**.
- Máquina de estados auditada (`cambiosEstado`) con vencimientos y donaciones fallidas.
- **Algoritmo de asignación** (`propuestas-asignacion`) con ponderación configurable
  (`matchmaking.semantica`: 0.4 texto / 0.4 volumen / 0.2 tipo) y suavizado para subatendidos.
- **API GraphQL** de consulta de donaciones con filtros (`schema.graphqls`).
- Almacenamiento de archivos e imágenes en **Backblaze B2 / S3** con URLs públicas firmadas
  por configuración (`storage.public-url`).

### 🏥 Entidades beneficiarias y necesidades (`donaciones-service`)

- CRUD de entidades beneficiarias con geolocalización.
- Registro de **necesidades materiales** por subcategoría.
- Confirmación de recepción de donaciones con carga de fotos.

### 🚚 Logística y entregas (`logistica-service`)

- Gestión de **camiones** y **planificaciones** de reparto.
- Generación de **rutas** integrando la API de DisiLab Route Generator, con callback webhook
  firmado (`/servicio-logistica/callbacks/rutas`) y túnel **ngrok** para exposición en desarrollo.
- **Entregas** con máquina de estados (`preparada → inicio-traslado → exitosa/fallida`)
  y coordenadas para el mapa de seguimiento.
- Página pública de **seguimiento** por donación (`/seguimiento/{donacionId}`).

### 🏆 Incentivos (`incentivos-service`)

- **Misiones** y **insignias** para donantes.
- **Categorías** de donante con ascensos.
- **Ranking mensual** de donantes más activos con historial.

### 🔔 Notificaciones (`notificaciones-service`)

- Notificaciones multicanal: **email SMTP (Gmail)**, **SMS y WhatsApp (Twilio)**.
- Historial y gestión de **destinatarios** por rol.
- Consumo de eventos de donaciones, incentivos, logística y autenticación.

### 🖥️ Frontend web (`frontend-service`)

- **Server-Side Rendering con Thymeleaf** + Bootstrap 5 + Bootstrap Icons + Leaflet (mapas).
- Landing page pública con donaciones entregadas recientes, mapa interactivo y acceso legal.
- Dashboards por rol: `/home` (donante), `/mis-necesidades` (beneficiario),
  `/dashboard-admin/*` (administración).
- Capa de **adaptadores** (`adapters/*ServiceAdapters`) con implementaciones `rest` y `mock`
  para desacoplar el frontend de los microservicios.

---

## 🏗️ Arquitectura del sistema

### Diagrama de despliegue

<div align="center">
  <img src="./docs/images/Diagramas/Despliegue/despliegue.png" alt="Diagrama de despliegue de DonaTrack" width="900"/>
  <p><em>Diagrama de despliegue del sistema (fuente: <code>docs/images/Diagramas/Despliegue/despliegue.png</code>).</em></p>
</div>

### Microservicios y puertos

| Servicio | Puerto | Persistencia | Responsabilidad |
| :------- | :----: | :----------- | :-------------- |
| `frontend-service` | **8084** | — (Thymeleaf SSR) | UI web, dashboards por rol, adaptadores REST/mock |
| `donaciones-service` | **8080** | MySQL `donaciones_database` | Donantes, donaciones, catálogo, asignación, importaciones CSV, GraphQL, archivos S3 |
| `notificaciones-service` | **8081** | MySQL `notificaciones_database` | Notificaciones email/SMS/WhatsApp, destinatarios |
| `incentivos-service` | **8082** | MySQL `incentivos_db` | Misiones, insignias, categorías, rankings |
| `logistica-service` | **8083** | MongoDB `logistica_database` | Camiones, planificaciones, rutas, entregas, webhooks |
| `autenticacion-service` | **8085** | MySQL `autenticacion_database` | Registro, login JWT, refresh tokens, roles |
| `mysql` | 3306 | — | Motor relacional compartido (4 esquemas) |
| `mongo` | 27017 | — | Documentos de logística |
| `rabbitmq` | 5672 / 15672 | — | Broker AMQP + Management UI |
| `n8n` | 5678 | — | Automatización / consumo de eventos |
| `prometheus` | 9090 | — | Recolección de métricas |
| `grafana` | 3000 | — | Dashboards de observabilidad |
| `zipkin` | 9411 | — | Trazas distribuidas |
| `ngrok` | — | — | Túnel HTTPS hacia `logistica-service:8083` |

### Persistencia políglota

- **MySQL 8** aloja 4 bases independientes (`autenticacion_database`, `donaciones_database`,
  `incentivos_db`, `notificaciones_database`), creadas por `docker/mysql/init.sh`.
  En perfil `dev` cada servicio usa **H2 in-memory** con `ddl-auto: create-drop`.
- **MongoDB 7** persiste el dominio de logística (`logistica_database`), orientado a
  documentos de camiones, planificaciones, rutas y entregas.

### Eventos asincrónicos (RabbitMQ)

Todos los servicios comparten el **topic exchange durable `tpa.exchange`** con mensajes JSON
(`Jackson2JsonMessageConverter` + `DefaultClassMapper` con mapeo routing-key → clase DTO).
Las colas son durables y `default-requeue-rejected: false`.

| Servicio | Consume (routing keys) | Publica (routing keys) |
| :------- | :--------------------- | :--------------------- |
| `donaciones-service` | `logistica.entrega.*`, `autenticacion.usuario.credenciales-generadas` | `donaciones.donante.*`, `donaciones.beneficiario.creado`, `donaciones.donacion.*`, `importaciones.importacion.nueva` |
| `autenticacion-service` | `donaciones.donante.importado` | `autenticacion.usuario.credenciales-generadas` |
| `notificaciones-service` | `donaciones.*`, `incentivos.*`, `logistica.entrega.*`, `autenticacion.usuario.credenciales-generadas` | — |
| `incentivos-service` | `donaciones.donante.creado`, `donaciones.donacion.creada/entregada`, `autenticacion.usuario.credenciales-generadas` | `incentivos.mision.cumplida`, `incentivos.categoria.cambio` |
| `logistica-service` | `donaciones.donacion.asignada` | `logistica.entrega.preparada/inicio-traslado/exitosa/fallida` |

> [!NOTE]
> **Arquitectura extendida (no desplegada):** el monorepo incluye `gateway-service`
> (Spring Cloud Gateway, puerto 8090, rutas `lb://` por path `/servicio-*`) y
> `discovery-service` (Netflix Eureka Server, puerto 8761). Ambos módulos compilan, pero el
> `docker-compose.yml` de producción **los excluye deliberadamente** y deshabilita el cliente
> Eureka (`eureka.client.enabled: false` en perfil `prod`). El frontend se comunica con los
> servicios por URLs directas inyectadas por variables de entorno.

---

## 🧰 Stack tecnológico

| Capa | Tecnologías |
| :--- | :---------- |
| **Lenguaje / Build** | Java 21 (virtual threads), Maven 3.9+, multi-módulo |
| **Framework** | Spring Boot 4.0.5, Spring Cloud 2025.1.1 (Gateway/Eureka en módulos bonus) |
| **Web / SSR** | Spring MVC, Thymeleaf, Bootstrap 5.3, Leaflet 1.9 |
| **APIs** | REST (`/servicio-*`), GraphQL (Spring for GraphQL, solo `donaciones-service`), webhooks |
| **Datos** | Spring Data JPA + Hibernate (`ddl-auto: update` en prod), MySQL 8, MongoDB 7, H2 (dev) |
| **Mensajería** | Spring AMQP + RabbitMQ 3 (topic exchange, JSON) |
| **Seguridad** | Spring Security (stateless), JJWT 0.11.5 (HS256), BCrypt, refresh tokens |
| **Resiliencia** | Bucket4j 8.10.1 (rate limiting), healthchecks de Compose |
| **Observabilidad** | Actuator, Micrometer + Prometheus, Zipkin (tracing 100%), Grafana |
| **Calidad** | JUnit 5, JaCoCo (cobertura ≥ 60% por paquete), Checkstyle (Google), SpotBugs |
| **Infra** | Docker + Docker Compose, multi-stage Dockerfile (Maven → JRE 21) |

---

## 🔐 Seguridad, APIs y resiliencia

### Autenticación y autorización

- **JWT HS256** emitido por `autenticacion-service` con claims de rol
  (`ROLE_ADMINISTRADOR`, `ROLE_DONANTE`, `ROLE_BENEFICIARIO`).
- Access token y **refresh token** persistido (`refresh_tokens`), con endpoints
  `login`, `register`, `refresh-token`, `logout` y `change-password`.
- Contraseñas con **BCrypt**; usuarios donantes importados reciben contraseña temporal
  generada por UUID.
- Cada microservicio valida el JWT con un `JwtAuthenticationFilter` propio y el mismo
  `JWT_SECRET` compartido; autorización por `@PreAuthorize` a nivel de método.
- El frontend usa `formLogin` con `CustomAuthProvider` y revocación de token en logout.

### Rate limiting

Filtro `RateLimitingFilter` basado en **Bucket4j** presente en los 6 servicios Java:

| Servicio | Capacidad | Ventana |
| :------- | :-------- | :------ |
| `donaciones`, `notificaciones`, `incentivos`, `logistica`, `autenticacion` | 60 req | 1 minuto |
| `frontend-service` | 100 req | 1 minuto |

### APIs REST principales

| Servicio | Endpoints representativos |
| :------- | :------------------------ |
| `autenticacion-service` | `POST /servicio-autenticacion/autenticaciones/{register,login,refresh-token,logout,change-password}` |
| `donaciones-service` | `/servicio-donaciones/{donantes,donaciones-totales,donaciones-segmentadas,beneficiarios,necesidades,categorias,subcategorias,propuestas-asignacion,importaciones,archivos,catalogos}` |
| `notificaciones-service` | `/servicio-notificaciones/{notificaciones,destinatarios,catalogos}` |
| `incentivos-service` | `/servicio-incentivos/{donantes,categorias,misiones,insignias,rankings}` |
| `logistica-service` | `/servicio-logistica/{camiones,entregas,planificaciones,rutas,catalogos}` + `POST /servicio-logistica/callbacks/rutas` (webhook DisiLab) |
| `frontend-service` | `/`, `/login`, `/signin`, `/home`, `/mi-cuenta`, `/incentivos`, `/mis-necesidades`, `/registrar-necesidad`, `/entidades-beneficiarias`, `/seguimiento/{id}`, `/dashboard-admin/*`, `/informacion-legal` |

### GraphQL (solo `donaciones-service`)

Schema en `donaciones-service/src/main/resources/graphql/schema.graphqls` con queries
`donaciones(filter, limit)` y `donacion(id)`. GraphiQL habilitado solo en perfil `dev`.

<details>
<summary>Ejemplo de query GraphQL</summary>

```graphql
query {
  donaciones(filter: { estado: "PENDIENTE", categoriaId: "cat-1" }, limit: 10) {
    id
    estado
    categoria
    subcategoria
    entidadBeneficiaria
    bienes { nombre cantidad pesoKg perecedera urlFoto }
    cambiosEstado { estado motivo fecha }
  }
}
```

</details>

### Resiliencia operativa

- `restart: unless-stopped` en todos los contenedores.
- Healthchecks en `mysql`, `mongo` y `rabbitmq`; los servicios Java arrancan con
  `depends_on: condition: service_healthy`.
- Rotación de logs Docker: `json-file` con `max-size: 10m`, `max-file: 3`.
- `JAVA_TOOL_OPTIONS: -Xmx384m -Xms128m` para footprint acotado en la VM.
- Listeners RabbitMQ con `default-requeue-rejected: false` (sin requeue infinito).
- Virtual threads habilitados (`spring.threads.virtual.enabled: true`) en los servicios.

---

## 📊 Observabilidad y monitoreo

| Herramienta | Puerto | URL local | Propósito |
| :---------- | :----: | :-------- | :-------- |
| Prometheus | 9090 | `http://localhost:9090` | Scraping cada 5s de `/actuator/prometheus` de los 6 servicios |
| Grafana | 3000 | `http://localhost:3000` | Dashboards; datasource Prometheus aprovisionado automáticamente |
| Zipkin | 9411 | `http://localhost:9411` | Trazas distribuidas (sampling 100%, `ZIPKIN_URL`) |
| RabbitMQ Mgmt | 15672 | `http://localhost:15672` | Colas, bindings y mensajes del exchange `tpa.exchange` |
| Actuator | por servicio | `http://localhost:<puerto>/actuator/health` | Health, info, metrics, prometheus |

- Cada servicio expone `health,info,prometheus,metrics` y etiqueta métricas con
  `application=<spring.application.name>`; histograma de percentiles para `http.server.requests`.
- `prometheus.yml` (dev, targets `host.docker.internal`) y `prometheus-prod.yml`
  (targets por nombre de servicio Docker) están ambos versionados.
- Logs de infraestructura ruidosa silenciados (`zipkin2.reporter`, Eureka) en `logging.level`.

---

## 🔌 Integraciones externas

| Integración | Servicio | Uso |
| :---------- | :------- | :-- |
| **Backblaze B2 / S3** | `donaciones-service` | Fotos de bienes y archivos de importación (`S3_ENDPOINT`, `S3_BUCKET`, keys por env) |
| **Gmail SMTP** | `notificaciones-service` | Envío de emails con App Password (`MAIL_USERNAME`, `MAIL_PASSWORD`, STARTTLS :587) |
| **Twilio** | `notificaciones-service` | SMS y WhatsApp transaccionales (`TWILIO_ACCOUNT_SID`, `TWILIO_AUTH_TOKEN`, números por env) |
| **DisiLab Route Generator** | `logistica-service` | Cálculo de rutas de reparto; callback webhook validado por firma (`DISILAB_*`) |
| **ngrok** | `logistica-service` | Túnel HTTPS para recibir webhooks de DisiLab en la VM (`NGROK_AUTHTOKEN`) |
| **n8n** | infraestructura | Automatización conectada a RabbitMQ (contenedor `donatrack-n8n`, datos en `./n8n_data`) |

---

## 📁 Estructura del repositorio

<details>
<summary>Árbol completo del proyecto</summary>

```
Trabajo Práctico/
├── pom.xml                          # POM padre multi-módulo (Java 21, Boot 4.0.5)
├── Dockerfile                       # Multi-stage: Maven build → JRE 21 (ARG MODULE)
├── docker-compose.yml               # Despliegue unificado VM (6 servicios + infra)
├── prometheus.yml                   # Scraping dev (host.docker.internal)
├── prometheus-prod.yml              # Scraping prod (red Docker)
├── .env.example                     # Variables de entorno (plantilla)
├── Consigna.md                      # Enunciado del TP en Markdown
├── docs/
│   ├── Cátedra Diseño de Sistemas de Información - TP Anual 2026 (L, M, M) .pdf
│   ├── files/
│   │   └── donantes_import_20000_UTF8_BOM.csv   # CSV de prueba (20.000 donantes)
│   └── images/
│       └── Diagramas/
│           ├── Despliegue/despliegue.png
│           ├── Entidad-Relación/{der_autenticacion,der_donaciones,der_incentivos,der_notificaciones}.png
│           └── Clases/{clases_autenticacion,clases_donaciones,clases_incentivos,clases_logistica,clases_notificaciones}.png
├── docker/
│   ├── mysql/init.sh                # Crea los 4 esquemas MySQL
│   └── grafana/provisioning/datasources/prometheus.yml
├── common-lib/                      # Librería compartida (solo pom.xml)
├── autenticacion-service/           # JWT, roles, refresh tokens, eventos
├── donaciones-service/              # Dominio central + GraphQL + importaciones + S3
├── notificaciones-service/          # Email/Twilio + historial
├── incentivos-service/              # Misiones, insignias, rankings
├── logistica-service/               # MongoDB, rutas DisiLab, webhooks, entregas
├── frontend-service/                # Thymeleaf SSR + adaptadores + Bootstrap/Leaflet
├── gateway-service/                 # Spring Cloud Gateway (bonus, fuera del compose)
├── discovery-service/               # Netflix Eureka Server (bonus, fuera del compose)
└── n8n_data/                        # Persistencia de n8n
```

</details>

---

## 🚀 Puesta en marcha y pruebas

### Requisitos previos

- Docker y Docker Compose v2.
- (Opcional, desarrollo local) JDK 21 y Maven 3.9+.

### 1. Configurar variables de entorno

```bash
cp .env.example .env
```

Completar `.env` con valores reales. Referencia completa (placeholders):

| Variable | Descripción |
| :------- | :---------- |
| `VM_PUBLIC_IP` | IP pública de la VM (sin `http://` ni puerto) |
| `MYSQL_ROOT_PASSWORD` / `MYSQL_USER` / `MYSQL_PASSWORD` | Credenciales MySQL |
| `RABBITMQ_USER` / `RABBITMQ_PASSWORD` | Credenciales RabbitMQ |
| `JWT_SECRET` | Secreto HS256 **idéntico** en todos los servicios |
| `S3_ENDPOINT` / `S3_REGION` / `S3_BUCKET` / `S3_ACCESS_KEY` / `S3_SECRET_KEY` | Backblaze B2 / S3 |
| `MAIL_USERNAME` / `MAIL_PASSWORD` | Gmail + App Password |
| `TWILIO_ACCOUNT_SID` / `TWILIO_AUTH_TOKEN` / `TWILIO_WHATSAPP_NUMBER` / `TWILIO_SMS_NUMBER` | Twilio |
| `DISILAB_BASE_URL` / `DISILAB_CLIENT_SECRET` / `DISILAB_API_KEY` | API DisiLab |
| `NGROK_AUTHTOKEN` | Túnel para webhooks DisiLab |
| `GRAFANA_ADMIN_USER` / `GRAFANA_ADMIN_PASSWORD` | Acceso a Grafana |

### 2. Despliegue con Docker Compose

```bash
docker compose up -d --build
docker compose ps          # verificar healthchecks
docker compose logs -f donaciones-service
```

El build usa el `Dockerfile` multi-stage con `--build-arg MODULE=<modulo>` por servicio.

### 3. Verificación de salud

```bash
curl http://localhost:8080/actuator/health     # donaciones
curl http://localhost:8084/                    # frontend (landing)
curl http://localhost:9090/-/healthy           # prometheus
curl http://localhost:3000/api/health          # grafana
```

### 4. Desarrollo local (perfil `dev`)

```bash
mvn clean install -DskipTests     # compila todos los módulos
mvn spring-boot:run -pl donaciones-service -Dspring-boot.run.profiles=dev
```

En `dev`: H2 in-memory por servicio, GraphiQL habilitado y Eureka client activo si se levanta
`discovery-service` manualmente.

### 5. Pruebas automatizadas y calidad

```bash
mvn test          # tests unitarios (JUnit 5)
mvn clean verify  # tests + Checkstyle (Google) + SpotBugs + JaCoCo (≥60% líneas por paquete)
```

### 6. Probar la importación masiva de donantes

1. Iniciar sesión como **ADMINISTRADOR** en `http://localhost:8084`.
2. Ir a **Dashboard → Importaciones** (`/dashboard-admin/importaciones`).
3. Subir el CSV de ejemplo [`docs/files/donantes_import_20000_UTF8_BOM.csv`](./docs/files/donantes_import_20000_UTF8_BOM.csv)
   (20.000 filas, UTF-8 con BOM).
4. El archivo se almacena en S3, se publica `importaciones.importacion.nueva` y el procesamiento
   asincrónico genera usuarios donantes con credenciales temporales notificadas por email/SMS.

Equivalente por API:

```bash
curl -X POST http://localhost:8080/servicio-donaciones/importaciones \
  -H "Authorization: Bearer <ACCESS_TOKEN>" \
  -F "archivo=@docs/files/donantes_import_20000_UTF8_BOM.csv"
```

---

## 🖼️ Galería de capturas y diagramas

### Diagramas de clases (por servicio)

<div align="center">
  <table>
    <tr>
      <td align="center"><img src="./docs/images/Diagramas/Clases/clases_autenticacion.png" width="420" alt="Clases autenticacion"/><br/><em>autenticacion-service</em></td>
      <td align="center"><img src="./docs/images/Diagramas/Clases/clases_donaciones.png" width="420" alt="Clases donaciones"/><br/><em>donaciones-service</em></td>
    </tr>
    <tr>
      <td align="center"><img src="./docs/images/Diagramas/Clases/clases_incentivos.png" width="420" alt="Clases incentivos"/><br/><em>incentivos-service</em></td>
      <td align="center"><img src="./docs/images/Diagramas/Clases/clases_logistica.png" width="420" alt="Clases logistica"/><br/><em>logistica-service</em></td>
    </tr>
    <tr>
      <td align="center"><img src="./docs/images/Diagramas/Clases/clases_notificaciones.png" width="420" alt="Clases notificaciones"/><br/><em>notificaciones-service</em></td>
      <td></td>
    </tr>
  </table>
</div>

### Diagramas entidad-relación

<div align="center">
  <table>
    <tr>
      <td align="center"><img src="./docs/images/Diagramas/Entidad-Relación/der_autenticacion.png" width="420" alt="DER autenticacion"/><br/><em>autenticacion</em></td>
      <td align="center"><img src="./docs/images/Diagramas/Entidad-Relación/der_donaciones.png" width="420" alt="DER donaciones"/><br/><em>donaciones</em></td>
    </tr>
    <tr>
      <td align="center"><img src="./docs/images/Diagramas/Entidad-Relación/der_incentivos.png" width="420" alt="DER incentivos"/><br/><em>incentivos</em></td>
      <td align="center"><img src="./docs/images/Diagramas/Entidad-Relación/der_notificaciones.png" width="420" alt="DER notificaciones"/><br/><em>notificaciones</em></td>
    </tr>
  </table>
</div>

---

## 📚 Documentación y archivos de referencia

| Archivo | Descripción |
| :------ | :---------- |
| [📄 Enunciado del TP (PDF)](./docs/C%C3%A1tedra%20Dise%C3%B1o%20de%20Sistemas%20de%20Informaci%C3%B3n%20-%20TP%20Anual%202026%20(L%2C%20M%2C%20M)%20.pdf) | Consigna oficial DDSI 2026 (contiene espacios y tilde en el nombre) |
| [📝 Consigna.md](./Consigna.md) | Enunciado en Markdown (versión legible del PDF) |
| [📊 CSV de importación](./docs/files/donantes_import_20000_UTF8_BOM.csv) | 20.000 donantes de prueba para carga masiva (UTF-8 BOM) |
| [⚙️ .env.example](./.env.example) | Plantilla de variables de entorno para Docker Compose |
| [🐳 docker-compose.yml](./docker-compose.yml) | Despliegue unificado de toda la plataforma |
| [📈 prometheus-prod.yml](./prometheus-prod.yml) | Configuración de scraping en producción |

---

## 👥 Equipo y créditos académicos

**DonaTrack** fue desarrollado en equipo como Trabajo Práctico Anual de la materia
**Diseño de Sistemas de Información (DDSI 2026)** en la **Universidad Tecnológica Nacional —
Facultad Regional Buenos Aires (UTN FRBA)**.

| Integrante | GitHub | LinkedIn |
| :--------- | :----: | :------: |
| Agostina Escobar | — | — |
| Lara Puelman | — | — |
| **Simón Rojas** | [@SimonRojas436](https://github.com/SimonRojas436) | [Perfil](https://www.linkedin.com/in/simon-rojas-dev/) |
| Franco Ramos | — | — |
| Lucas Blake | — | — |

---

<div align="center">

*DonaTrack — trazabilidad solidaria, de punta a punta.*

</div>
