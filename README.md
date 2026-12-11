# Java Testing · CodeLab

> **Versión 01 — Fundamentos y pruebas unitarias (semanas 1-4).**
> Esta rama conserva la aplicación completa con la interfaz profesional y la suite de pruebas unitarias con JUnit 5 y Mockito. Las pruebas de integración y las E2E se incorporan en `version/02-integracion` y `version/03-selenium`.

CodeLab es una academia web de cursos de programación construida con **Java 21**, **Spring Boot 4.2** y **Thymeleaf**. Sirve como proyecto real para practicar pruebas unitarias, de integración y E2E.

La aplicación incluye catálogo con búsqueda y filtros, detalle de curso con temario desplegable, ruta de aprendizaje, página de contacto con validación y un **gestor de tareas** que funciona como objeto de prueba.

## Niveles de prueba en esta versión

| Nivel | Tecnología | Qué cubre | Comando |
|---|---|---|---|
| Unitarias | JUnit 5 + Mockito | `CursoService`, `TareaService` y `ContactoService` de forma aislada | `.\mvnw.cmd test` |

La suite suma **33 pruebas** entre unitarias y de arranque. Ejecútala con:

```powershell
.\mvnw.cmd test
```

Las pruebas de integración y las E2E se añaden en las versiones posteriores. Consulta `docs/versions/01-fundamentos.md` para ver el alcance y la relación con el sílabo.

## Requisitos

- JDK 21 o superior
- Maven Wrapper incluido (`mvnw` / `mvnw.cmd`)

## Cómo ejecutar la aplicación

```powershell
.\mvnw.cmd spring-boot:run
```

Abre `http://localhost:8080`.

### Endpoints

- `GET /` — inicio con estadísticas, cursos destacados, ruta y gestor de tareas.
- `GET /cursos` — catálogo completo; admite búsqueda `?q=java` y filtro por nivel `?nivel=Principiante`.
- `GET /cursos/{slug}` — detalle del curso con temario, instructor, requisitos, proyecto y cursos relacionados.
- `GET /ruta` — ruta de aprendizaje en tres fases.
- `GET /acerca` — información de la academia, su misión y su stack tecnológico.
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
│   ├── Modulo.java
│   ├── Estadisticas.java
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
└── static
    ├── css/estilos.css
    ├── js/app.js
    └── favicon.svg
src/test/java/com/example/javatesting
├── JavaTestingApplicationTests.java
├── HelloControllerTests.java
├── curso
│   └── CursoServiceTest.java
├── contacto
│   └── ContactoServiceTest.java
└── tarea
    └── TareaServiceTest.java
driver
├── chromedriver.exe
├── msedgedriver.exe
├── geckodriver.exe
└── README.md
```

## Cobertura de pruebas

- **Unitarias:** validación y normalización de títulos, búsqueda combinada de cursos, filtros por nivel, estadísticas del catálogo, validación del formulario de contacto y generación de identificadores.
- **Arranque:** el contexto de Spring Boot carga correctamente y el endpoint de ejemplo responde.

## Documentación

- `docs/silabo/README.md` — relación entre las 18 semanas del sílabo y las ramas.
- `docs/versions/01-fundamentos.md` — alcance, comandos y checklist de esta versión.

## Tecnologías

- Java 21
- Spring Boot 4.2 (Web MVC + Thymeleaf)
- JUnit 5, Mockito y AssertJ
- Maven (wrapper incluido)
