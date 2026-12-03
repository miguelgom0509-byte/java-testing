# Java Testing

Academia web de cursos de programación con **Java 21**, **Spring Boot 4.2** y **Thymeleaf**, pensada para practicar los tres niveles de prueba con **JUnit 5** y **Selenium 4**.

La aplicación incluye un catálogo de cursos con filtros, páginas de detalle, una ruta de aprendizaje, una página de contacto con validación y un **gestor de tareas** real que sirve como proyecto práctico y objeto de prueba.

## Niveles de prueba

| Nivel | Tecnología | Qué cubre | Comando |
|---|---|---|---|
| Unitarias | JUnit 5 + Mockito | `TareaService`, `CursoService` y `ContactoService` de forma aislada | `.\mvnw.cmd test -Dtest='*ServiceTest'` |
| Integración | Spring Boot + `HttpClient` | Controladores, servicios, repositorio y vistas por HTTP real | `.\mvnw.cmd test -Dtest='*IntegracionTest'` |
| E2E | Selenium + Chrome | Recorridos completos de usuario en el navegador | `.\mvnw.cmd verify -Pe2e` |

Todas las pruebas sin navegador (48 pruebas):

```powershell
.\mvnw.cmd test
```

Todas, incluidas las E2E de Selenium (Chrome en modo headless, driver descargado automáticamente por Selenium Manager):

```powershell
.\mvnw.cmd clean verify -Pe2e
```

## Requisitos

- JDK 21 o superior
- Google Chrome (solo para las pruebas E2E)
- Maven Wrapper incluido (`mvnw` / `mvnw.cmd`)

## Cómo ejecutar la aplicación

```powershell
.\mvnw.cmd spring-boot:run
```

Abre `http://localhost:8080`.

### Endpoints

- `GET /` — página de inicio con cursos destacados y gestor de tareas.
- `GET /cursos` — catálogo completo; admite el filtro `?nivel=Principiante`.
- `GET /cursos/{slug}` — detalle de un curso, temario, instructor y cursos relacionados.
- `GET /ruta` — ruta de aprendizaje en tres fases.
- `GET /acerca` — información de la academia y su stack tecnológico.
- `GET /contacto` — formulario de contacto.
- `POST /contacto` — valida y registra un mensaje (`nombre`, `email`, `mensaje`).
- `POST /tareas` — crea una tarea (formulario `titulo`).
- `POST /tareas/{id}/completar` — alterna el estado de una tarea.
- `POST /tareas/{id}/eliminar` — elimina una tarea.
- `GET /api/hello` — endpoint de ejemplo.

## Estructura

```
src/main/java/com/example/javatesting
├── JavaTestingApplication.java
├── HelloController.java
├── PaginaController.java               # inicio, ruta y acerca
├── curso
│   ├── Curso.java
│   ├── CursoService.java
│   ├── CursoController.java
│   └── CursoNoEncontradoException.java
├── contacto
│   ├── MensajeContacto.java
│   ├── ContactoService.java
│   └── ContactoController.java
└── tarea
    ├── Tarea.java
    ├── TareaRepository.java
    ├── TareaService.java
    ├── TareaController.java
    └── TareaNoEncontradaException.java
src/main/resources
├── templates
│   ├── index.html
│   ├── cursos.html
│   ├── curso-detalle.html
│   ├── ruta.html
│   ├── acerca.html
│   ├── contacto.html
│   ├── fragmentos
│   │   ├── layout.html
│   │   └── curso-card.html
│   └── error
│       └── 404.html
└── static/css/estilos.css
src/test/java/com/example/javatesting
├── JavaTestingApplicationTests.java
├── HelloControllerTests.java
├── curso
│   ├── CursoServiceTest.java           # unitarias
│   └── CatalogoIntegracionTest.java    # integración
├── contacto
│   ├── ContactoServiceTest.java        # unitarias
│   └── ContactoIntegracionTest.java    # integración
├── tarea
│   ├── TareaServiceTest.java           # unitarias
│   └── TareaIntegracionTest.java       # integración
└── e2e
    ├── TareasE2EIT.java                # E2E (perfil e2e)
    └── CatalogoE2EIT.java              # E2E (perfil e2e)
```

## Cobertura de pruebas

- **Unitarias:** validación y normalización de títulos, búsqueda y filtrado de cursos, validación del formulario de contacto y generación de identificadores.
- **Integración:** navegación y contenido de todas las páginas, filtros del catálogo, detalle de curso, 404 personalizado, envío de contacto con errores y persistencia de tareas.
- **E2E:** recorrido del catálogo con filtro y detalle, navegación por ruta y acerca, envío del formulario de contacto y flujo completo de crear, completar y eliminar tareas.

## Tecnologías

- Java 21
- Spring Boot 4.2 (Web MVC + Thymeleaf)
- JUnit 5, Mockito, AssertJ
- Selenium 4.54 con Chrome headless
- Maven (wrapper incluido)
