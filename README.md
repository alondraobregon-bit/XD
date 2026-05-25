# Yuju! — Plataforma Inteligente de Hábitos de Estudio

**Curso:** CS 2031 Desarrollo Basado en Plataforma

**Integrantes:**
- Abigail Jaslin Cabanillas Ventocilla — 202510438
- Alondra Solange Obregon Carhuavilca — 202510394
- Axel Roberth Portal Ruiz — 202510503
- Dayron Saiyuk Cueva Loayza — 202510443
- Mariel Azucena Reyes Neyra — 202510486

---

## Índice

1. [Introducción](#introducción)
2. [Identificación del Problema o Necesidad](#identificación-del-problema-o-necesidad)
3. [Descripción de la Solución](#descripción-de-la-solución)
4. [Instalación y Ejecución Local](#instalación-y-ejecución-local)
5. [Variables de Entorno](#variables-de-entorno)
6. [Decisiones de Diseño](#decisiones-de-diseño)
7. [Endpoints Documentados](#endpoints-documentados)
8. [Modelo de Entidades](#modelo-de-entidades)
9. [Testing y Manejo de Errores](#testing-y-manejo-de-errores)
10. [Medidas de Seguridad Implementadas](#medidas-de-seguridad-implementadas)
11. [Eventos y Asincronía](#eventos-y-asincronía)
12. [GitHub & Management](#github--management)
13. [Conclusión](#conclusión)
14. [Apéndices](#apéndices)

---

## Introducción

### Contexto

La vida universitaria exige una buena gestión del tiempo y un acceso rápido a recursos académicos de calidad.
Esto se vuelve aún más importante durante las semanas de parciales, cuando muchos estudiantes necesitan estudiar
en poco tiempo y buscan información confiable que realmente les ayude a aprobar.
Sin embargo, la mayoría no cuenta con herramientas integradas que combinen una planificación personalizada, el
seguimiento de su progreso y el acceso a materiales creados por la propia comunidad estudiantil. Además, aplicaciones
genéricas como calendarios o recordatorios suelen limitarse a la organización básica, dejando de lado aspectos
importantes como la motivación y la colaboración entre estudiantes.

### Objetivos del Proyecto

- Proveer una API REST robusta que soporte un marketplace educativo con compra e intercambio de materiales.
- Implementar un planificador de estudio personalizable con seguimiento de metas semanales.
- Integrar un sistema de motivación basado en rachas (*streaks*) y logros.
- Conectar con la API de Gemini (Google AI Studio) para generar recomendaciones de hábitos de estudio personalizadas.
- Garantizar transacciones seguras y consistentes mediante principios ACID y manejo optimista de stock.

---

## Identificación del Problema o Necesidad

### Descripción del Problema

Los estudiantes universitarios enfrentan tres dificultades recurrentes: (1) dificultad para organizar su tiempo de estudio de forma sostenida; (2) falta de acceso a materiales académicos relevantes producidos por otros estudiantes (son más eficientes/etendible); y (3) ausencia de mecanismos de motivación que mantengan hábitos de estudio positivos.

### Justificación

Resolver este problema impacta directamente en el rendimiento académico y el bienestar del estudiante. Un sistema que combine planificación, comunidad y motivación crea un ciclo virtuoso: mejores hábitos generan mejor rendimiento, lo que refuerza la constancia. Además, el marketplace educativo democratiza el acceso a recursos de calidad y permite a los creadores de contenido académico obtener reconocimiento o ingresos.

---

## Descripción de la Solución

### Funcionalidades Implementadas

**Marketplace Educativo** — Permite publicar, comprar e intercambiar materiales académicos (PDFs, vídeos, apuntes). El sistema controla el stock de cada publicación y ejecuta las transacciones bajo principios ACID, usando bloqueo optimista para evitar inconsistencias en compras concurrentes.

**Planificador de Estudio** — Los usuarios crean planes con meta semanal de horas, fechas de inicio/fin y prioridad. El planificador alimenta al motor de recomendaciones de la IA para ofrecer sugerencias contextuales.

**Sistema de Motivación** — Registra la racha activa del usuario (*streak*), metas cumplidas y nivel de motivación dentro de la entidad `Progress`. Estos datos se exponen en el dashboard y se usan para calcular la relevancia de las recomendaciones de IA.

**IA Mentora (Gemini)** — El servicio `RecommendationService` construye un prompt con el perfil, progreso y planificador del usuario y llama a la Gemini API de forma asíncrona. El resultado se persiste como `AiRecommendation` y se sirve vía REST.

**Autenticación y Gestión de Usuarios** — Registro/login con JWT, roles (`STUDENT`, `EXTERNAL`, `ADMIN`) y control de acceso por endpoint.

### Tecnologías Utilizadas

| Capa | Tecnología |
|---|---|
| Lenguaje / Framework | Java 21 + Spring Boot 3 |
| Seguridad | Spring Security + JWT (jjwt) |
| Persistencia | Spring Data JPA + PostgreSQL |
| IA externa | Google Gemini API (AI Studio) |
| Almacenamiento archivos | Cloudinary |
| Pagos | Stripe |
| Correo | Spring Mail (SMTP) |
| Contenerización | Docker + Docker Compose |
| Testing | JUnit 5 + Mockito + Testcontainers |

---


## Instalación y Ejecución Local

### Requisitos Previos

- Java 21.
- Maven Wrapper incluido en el repositorio (`mvnw` / `mvnw.cmd`).
- Docker y Docker Compose para levantar PostgreSQL y MailHog.
- Postman, Insomnia o cualquier cliente HTTP para probar la API.

### Pasos de Instalación

1. Clonar el repositorio y entrar a la carpeta del proyecto.

```bash
git clone <url-del-repositorio>
cd proyecto-1-yuju_proy5
```

2. Levantar los servicios locales de infraestructura.

```bash
docker compose up -d
```

Esto inicia:

- PostgreSQL en `localhost:5432`, con base de datos `studyhub`.
- MailHog SMTP en `localhost:1025`.
- Interfaz web de MailHog en `http://localhost:8025`.

3. Ejecutar la aplicación.

```bash
./mvnw spring-boot:run
```

En Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

4. Verificar que la API esté disponible en:

```text
http://localhost:8080
```

### Ejecución de Pruebas

```bash
./mvnw test
```

En Windows:

```powershell
.\mvnw.cmd test
```

La suite de pruebas usa Testcontainers para algunos tests de repositorio, por lo que Docker debe estar activo.

---

## Variables de Entorno

La aplicación importa automáticamente un archivo `.env` ubicado en la raíz del proyecto mediante `spring.config.import=optional:file:.env[.properties]`. Si una variable no existe, Spring usa el valor por defecto definido en `application.properties`.

| Variable | Valor local sugerido | Descripción |
|---|---|---|
| `SERVER_PORT` | `8080` | Puerto HTTP de la API. |
| `DATABASE_URL` | `jdbc:postgresql://localhost:5432/studyhub` | URL JDBC de PostgreSQL. |
| `DATABASE_USERNAME` | `postgres` | Usuario de base de datos. |
| `DATABASE_PASSWORD` | `postgres` | Contraseña de base de datos. |
| `JPA_DDL_AUTO` | `update` | Estrategia de Hibernate para crear/actualizar tablas localmente. |
| `JWT_SECRET` | cadena de 64+ caracteres | Clave usada para firmar JWT. En producción debe ser secreta y robusta. |
| `JWT_ACCESS_TOKEN_MINUTES` | `60` | Duración del access token en minutos. |
| `JWT_REFRESH_TOKEN_DAYS` | `7` | Duración del refresh token en días. |
| `MAIL_HOST` | `localhost` | Host SMTP. |
| `MAIL_PORT` | `1025` | Puerto SMTP local de MailHog. |
| `MAIL_USERNAME` | vacío | Usuario SMTP, si el proveedor lo requiere. |
| `MAIL_PASSWORD` | vacío | Contraseña SMTP, si el proveedor lo requiere. |
| `MAIL_SMTP_AUTH` | `false` | Activa autenticación SMTP cuando el proveedor lo requiere. |
| `MAIL_SMTP_STARTTLS` | `false` | Activa STARTTLS para proveedores SMTP externos. |
| `MAIL_FROM` | `noreply@studyhub.local` | Remitente por defecto de correos. |
| `GEMINI_API_KEY` | vacío | API key de Google AI Studio para Gemini. |
| `GEMINI_MODEL` | `gemini-2.5-flash` | Modelo usado para generar recomendaciones. |
| `STRIPE_SECRET_KEY` | vacío | Clave secreta de Stripe para pagos. |
| `CLOUDINARY_CLOUD_NAME` | vacío | Nombre del cloud de Cloudinary. |
| `CLOUDINARY_API_KEY` | vacío | API key de Cloudinary. |
| `CLOUDINARY_API_SECRET` | vacío | API secret de Cloudinary. |

Para ejecutar la aplicación localmente sin integraciones externas reales, pueden dejar vacías las variables de Gemini, Stripe y Cloudinary. Los flujos que dependan de esos servicios pueden fallar si se invocan sin credenciales válidas.

---

## Decisiones de Diseño

- **API REST versionada:** todos los endpoints principales usan el prefijo `/api/v1`, permitiendo evolucionar contratos sin romper clientes existentes.
- **Autenticación stateless con JWT:** la API no mantiene sesión en servidor. Cada request autenticado envía `Authorization: Bearer <token>`.
- **Control de acceso por roles:** se usan roles `STUDENT`, `EXTERNAL` y `ADMIN`, junto con reglas de Spring Security y `@PreAuthorize` para proteger recursos propios o administrativos.
- **DTOs separados de entidades JPA:** los controladores reciben y devuelven DTOs, evitando exponer directamente el modelo persistente y campos sensibles como `password`.
- **Persistencia con JPA y PostgreSQL:** el modelo usa entidades relacionales y restricciones como `unique`, `nullable = false` y relaciones `@ManyToOne`, `@OneToOne` y `@OneToMany`.
- **Bloqueo optimista en publicaciones:** `MarketplaceListing` incluye `@Version` para evitar inconsistencias de stock en compras concurrentes.
- **Eventos de dominio y asincronía:** registro, compras completadas y actualizaciones de progreso emiten eventos; los listeners procesan efectos secundarios como correos o recomendaciones sin bloquear el request principal.
- **Manejo centralizado de errores:** `GlobalExceptionHandler` traduce excepciones de dominio a respuestas HTTP consistentes.
- **Configuración por entorno:** las credenciales y valores variables se leen desde `.env`, manteniendo fuera del código datos sensibles o dependientes del ambiente.

---

## Endpoints Documentados

Base URL local:

```text
http://localhost:8080
```

Los endpoints privados requieren el header:

```http
Authorization: Bearer <accessToken>
```

El repositorio también incluye `postman_collection.json` con una colección lista para importar y probar los flujos principales.

### Autenticación

| Método | Endpoint | Acceso | Descripción |
|---|---|---|---|
| `POST` | `/api/v1/auth/register` | Público | Registra un usuario y devuelve tokens JWT. |
| `POST` | `/api/v1/auth/login` | Público | Autentica credenciales y devuelve tokens JWT. |
| `POST` | `/api/v1/auth/refresh` | Público | Renueva tokens usando un refresh token válido. |

### Usuarios

| Método | Endpoint | Acceso | Descripción |
|---|---|---|---|
| `GET` | `/api/v1/users` | `ADMIN` | Lista todos los usuarios. |
| `GET` | `/api/v1/users/{id}` | `ADMIN` o usuario dueño del recurso | Obtiene un usuario por id. |

### Materiales Académicos

| Método | Endpoint | Acceso | Descripción |
|---|---|---|---|
| `GET` | `/api/v1/materials` | Público | Lista materiales. Acepta filtro opcional `?category=...`. |
| `GET` | `/api/v1/materials/{id}` | Público | Obtiene el detalle de un material. |
| `POST` | `/api/v1/materials` | Autenticado | Crea un material académico. |
| `PUT` | `/api/v1/materials/{id}` | Autenticado, dueño | Actualiza un material propio. |
| `DELETE` | `/api/v1/materials/{id}` | Autenticado, dueño | Elimina un material propio. |

### Marketplace

| Método | Endpoint | Acceso | Descripción |
|---|---|---|---|
| `GET` | `/api/v1/marketplace` | Público | Lista publicaciones activas. |
| `POST` | `/api/v1/marketplace/listings` | Autenticado | Crea una publicación para un material. |
| `PATCH` | `/api/v1/marketplace/listings/{id}` | Autenticado, vendedor | Actualiza stock o estado de una publicación. |
| `POST` | `/api/v1/marketplace/listings/{id}/purchase` | Autenticado | Compra una publicación disponible. |
| `GET` | `/api/v1/marketplace/transactions/me` | Autenticado | Lista transacciones del usuario comprador autenticado. |

### Planificador de Estudio

| Método | Endpoint | Acceso | Descripción |
|---|---|---|---|
| `PUT` | `/api/v1/planners/me` | Autenticado | Crea o actualiza el planificador del usuario actual. |
| `GET` | `/api/v1/planners/me` | Autenticado | Obtiene el planificador del usuario actual. |
| `GET` | `/api/v1/planners/users/{userId}` | `ADMIN` o usuario dueño del recurso | Obtiene el planificador de un usuario específico. |

### Progreso

| Método | Endpoint | Acceso | Descripción |
|---|---|---|---|
| `PUT` | `/api/v1/progress/me` | Autenticado | Actualiza el progreso del usuario actual y dispara generación de recomendación. |
| `GET` | `/api/v1/progress/me` | Autenticado | Obtiene el progreso del usuario actual. |
| `GET` | `/api/v1/progress/users/{userId}` | `ADMIN` o usuario dueño del recurso | Obtiene el progreso de un usuario específico. |

### Recomendaciones de IA

| Método | Endpoint | Acceso | Descripción |
|---|---|---|---|
| `GET` | `/api/v1/recommendations/me` | Autenticado | Lista recomendaciones del usuario actual. |
| `POST` | `/api/v1/recommendations/me` | Autenticado | Crea una recomendación manual. |
| `POST` | `/api/v1/recommendations/me/generate` | Autenticado | Genera inmediatamente una recomendación con Gemini. |
| `POST` | `/api/v1/recommendations/me/ask` | Autenticado | Envía un prompt personalizado a Gemini. |
| `GET` | `/api/v1/recommendations/users/{userId}` | `ADMIN` o usuario dueño del recurso | Lista recomendaciones de un usuario específico. |

---

## Modelo de Entidades

```
┌─────────────────────────────────┐                    ┌─────────────────────────────────┐
│               User              │                    │        AcademicMaterial         │
│─────────────────────────────────│    1          N    │─────────────────────────────────│
│ id : Long (PK)                  │───────────────────>│ id : Long (PK)                  │
│ firstName : String              │                    │ title : String                  │
│ lastName : String               │                    │ description : String            │
│ email : String                  │                    │ materialType : MaterialType     │
│ password : String               │                    │ category : String               │
│ username : String               │                    │ price : BigDecimal              │
│ age : Integer                   │                    │ fileUrl : String                │
│ role : UserRole                 │                    │ available : Boolean             │
│ accountStatus : AccountStatus   │                    │ publishedAt : Instant           │
│ registeredAt : Instant          │                    │ owner : User (FK)               │
└────────────┬────────────────────┘                    └────────────────┬────────────────┘
             │                                                          │
        1:1  │                                                     1:N  │
             ▼                                                          ▼
┌─────────────────────────────────┐                    ┌─────────────────────────────────┐
│             Progress            │                    │       MarketplaceListing        │
│─────────────────────────────────│                    │─────────────────────────────────│
│ id : Long (PK)                  │                    │ id : Long (PK)                  │
│ user : User (FK)                │                    │ material : AcademicMaterial (FK)│
│ studyHours : Integer            │                    │ seller : User (FK)              │
│ completedGoals : Integer        │                    │ transactionType : TransactionType│
│ currentStreak : Integer         │                    │ publicationStatus :             │
│ motivationLevel : Integer       │                    │   PublicationStatus             │
│ lastUpdatedAt : Instant         │                    │ stock : Integer                 │
└────────────┬────────────────────┘                    │ publishedAt : Instant           │
             │                                         │ version : Long                  │
        1:1  │                                         └────────────────┬────────────────┘
             ▼                                                     1:N  │
┌─────────────────────────────────┐                                     ▼
│          StudyPlanner           │                    ┌─────────────────────────────────┐
│─────────────────────────────────│                    │     MarketplaceTransaction      │
│ id : Long (PK)                  │                    │─────────────────────────────────│
│ user : User (FK)                │                    │ id : Long (PK)                  │
│ weeklyGoal : String             │                    │ buyer : User (FK)               │
│ targetHours : Integer           │                    │ seller : User (FK)              │
│ startDate : LocalDate           │                    │ material : AcademicMaterial (FK)│
│ endDate : LocalDate             │                    │ amount : BigDecimal             │
│ priority : Priority             │                    │ paymentMethod : PaymentMethod   │
│ planStatus : PlanStatus         │                    │ status : TransactionStatus      │
└────────────┬────────────────────┘                    │ transactionDate : Instant       │
             │                                         └─────────────────────────────────┘
        1:N  │
             ▼
┌─────────────────────────────────┐
│        AiRecommendation         │
│─────────────────────────────────│
│ id : Long (PK)                  │
│ user : User (FK)                │
│ content : String                │
│ recommendationType :            │
│   RecommendationType            │
│ relevance : Integer             │
│ generatedAt : Instant           │
└─────────────────────────────────┘
```
## Testing y Manejo de Errores

### Niveles de Testing Realizados

Se implementaron tres niveles de prueba:

**Pruebas unitarias de servicio** (`AuthServiceTest`, `MarketplaceServiceTest`) — Usan Mockito para aislar dependencias y verificar la lógica de negocio: validaciones de credenciales, generación de JWT y control de stock.

**Pruebas de repositorio con Testcontainers** (`UserRepositoryTest`, `MarketplaceListingRepositoryTest`) — Levantan un contenedor PostgreSQL real para validar consultas JPA, restricciones de unicidad y comportamiento ante concurrencia.

**Pruebas de integración de controladores** (`AuthControllerTest`, `MaterialControllerTest`) — Usan `MockMvc` con `spring-security-test` para verificar los flujos HTTP completos, incluyendo autenticación y autorización por rol.

**Prueba de filtro JWT** (`JwtAuthenticationFilterTest`) — Valida que tokens inválidos o ausentes retornen `401` correctamente.

### Resultados

Los test se ejecutaron y pasaron todas las pruebas planteadas. Los principales casos corregidos durante el desarrollo fueron: doble decremento de stock en transacciones concurrentes (resuelto con `@Version` en `MarketplaceListing`) y propagación incorrecta del contexto de seguridad en hilos asíncronos (resuelto con `DelegatingSecurityContextExecutor`).

### Manejo de Errores

El `GlobalExceptionHandler` (anotado con `@ControllerAdvice`) centraliza el manejo de todas las excepciones de dominio:

- `ResourceNotFoundException` → `404 Not Found` cuando un recurso solicitado no existe.
- `DuplicateResourceException` / `StockUnavailableException` → `409 Conflict` para conflictos de negocio.
- `UnauthorizedException` / `TokenValidationException` / `BadCredentialsException` → `401 Unauthorized`.
- `ForbiddenOperationException` / `AccessDeniedException` → `403 Forbidden`.
- `PaymentProcessingException` → `500 Internal Server Error` cuando falla la integración con Stripe.
- `AiGenerationException` → `503 Service Unavailable` cuando Gemini no responde o retorna contenido inválido.
- `MethodArgumentNotValidException` → `400 Bad Request` con el detalle de cada campo fallido.

De esta forma evitamos errores que interrumpan la ejecucion del programa, ademas, enviamos un mensaje al cliente explicando el error para mayor comprension.

---

## Medidas de Seguridad Implementadas

### Seguridad de Datos

**Contraseñas** — Se almacenan con hash `BCrypt` mediante `BCryptPasswordEncoder`, nunca se persiste la contraseña en texto plano.

**Autenticación sin estado** — Cada petición incluye un JWT firmado con clave secreta. `JwtAuthenticationFilter` valida la firma y la expiración antes de poblar el `SecurityContext`. La sesión es `STATELESS`, eliminando el riesgo de session fixation.

**Control de acceso por rol** — `@EnableMethodSecurity` permite anotar métodos con `@PreAuthorize`. Los endpoints `/api/v1/admin/**` son exclusivos del rol `ADMIN`, el resto requiere autenticación, excepto los de registro/login y los GET públicos del marketplace.

### Prevención de Vulnerabilidades

**Inyección SQL** — Se usa Spring Data JPA con parámetros nombrados, no se construyen consultas mediante concatenación de strings.

**CSRF** — Deshabilitado intencionalmente dado que la API es stateless y usa JWT en cabecera `Authorization`, no cookies de sesión.

**CORS** — Configurado explícitamente vía `CorsConfigurationSource`, permitiendo customizar orígenes aceptados en producción.

**Exposición de datos sensibles** — Los DTOs de respuesta excluyen campos como la contraseña; el mapeo entre entidad y DTO es explícito (`ApiMapper`).

---

## Eventos y Asincronía

### Eventos Implementados

El sistema publica tres eventos de dominio usando el `ApplicationEventPublisher` de Spring:

- **`UserRegisteredEvent`** — Emitido al completar el registro de un nuevo usuario.
- **`TransactionCompletedEvent`** — Emitido cuando una transacción pasa a estado `COMPLETADA`. Lleva el email del comprador, el título del material y el monto.
- **`ProgressUpdatedEvent`** — Emitido al actualizarse la racha o las metas del usuario.

El `NotificationEventListener` escucha estos eventos con `@TransactionalEventListener`, garantizando que la notificación solo se envíe si la transacción de base de datos se confirmó exitosamente.

Todos los listeners están anotados con `@Async("applicationTaskExecutor")`, ya que, enviar un email o llamar a la API de Gemini puede tardar cientos de milisegundos o más. Si estas operaciones bloqueasen el hilo principal del request, la espera para el usuario aumentaría causando incomodidad e insatisfaccion con nuestro servicio. El `ThreadPoolTaskExecutor` configurado en `AsyncConfig` mantiene un pool de 4 a 8 hilos con cola de 50 tareas, desacoplando las notificaciones del flujo de negocio principal y mejorando la resiliencia ante fallos transitorios de servicios externos que se integran en nuestra plataforma.

---

## GitHub & Management

### Gestión de Tareas

Se empleo **GitHub Projects** en modo Kanban con columnas *Backlog*, *In Progress*, *In Review* y *Done*. Cada funcionalidad se descompuso en issues etiquetados por modulo (`auth`, `marketplace`, `planner`, `ai`, `testing`). Los issues se asignaron individualmente permitiendo visibilidad del avance en tiempo real y evitando generar conflictos que retrasen el avance del proyecto.

### Control de Calidad

El proyecto no contiene una configuracion de **GitHub Actions**.

La plataforma se prueba ejecutando los tests del proyecto con Maven:

```bash
./mvnw test
```

Estos tests incluyen pruebas unitarias, pruebas de repositorio con Testcontainers y pruebas de integracion con `MockMvc`. Como los Testcontainers levantan PostgreSQL en Docker, es necesario tener Docker disponible al ejecutar la suite completa.

---

## Conclusión

### Logros del Proyecto

Se construyo una API REST funcional que integra marketplace educativo, planificador de estudio, seguimiento de progreso y recomendaciones generadas por IA. Las transacciones del marketplace respetan principios ACID, el sistema de autenticacion es stateless y seguro, y la calidad del codigo se valida mediante una suite de pruebas ejecutable localmente con Maven.

### Aprendizajes Clave

El proyecto consolido la comprension del proceso de desarrollo de una API en produccion: diseno de entidades, seguridad con JWT, integracion con servicios externos, manejo de errores centralizado y testing con contenedores reales. La asincronia con Spring Events fue fundamental para desacoplar efectos secundarios del flujo principal y garantizar una mejor experiencia al usuario.

### Trabajo Futuro

- Implementar WebSockets para notificaciones en tiempo real dentro de la app.
- Añadir un sistema de reseñas y valoraciones de materiales.
- Incorporar analíticas de comportamiento con Google Analytics para mejorar las recomendaciones.
- Desarrollar una interfaz atractiva y comprensible para el usuario.
- Escalar nuestra plataforma, para lo cual podriamos implementar un login pesimista para el manejo del material educativo.

---
### Deployment

<img width="1600" height="968" alt="DEPLOYMENT" src="https://github.com/user-attachments/assets/ec7efb57-1d29-41a3-9389-9234fe9bba7b" />

http://75.101.228.49:8080/ 

El enlace al deployment tiene una vigencia de 4 horas, luego de este tiempo queda inhabilitado.

## Apéndices

### Licencia

Este proyecto se distribuye bajo la licencia **MIT**.

### Referencias

- Spring Boot Documentation: https://docs.spring.io/spring-boot/docs/current/reference/html/
- Google Gemini API: https://ai.google.dev/docs
- Stripe API Reference: https://stripe.com/docs/api
- Cloudinary Documentation: https://cloudinary.com/documentation
- Testcontainers for Java: https://java.testcontainers.org/
- JWT (jjwt): https://github.com/jwtk/jjwt

