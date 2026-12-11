# Java Testing · CodeLab

> **Versión 06 — Pruebas con base de datos (semanas 1-16).**
> Esta rama conserva la interfaz profesional, la suite JUnit/TestNG y las E2E con Page Objects, y añade pruebas automatizadas contra una base de datos H2. El proyecto final se cierra en `version/07-proyecto-final`.

CodeLab es una academia web de cursos de programación construida con **Java 21**, **Spring Boot 4.2** y **Thymeleaf**. Sirve como proyecto real para practicar pruebas unitarias, de integración, de base de datos y E2E.

La aplicación incluye catálogo con búsqueda y filtros, detalle de curso con temario desplegable, ruta de aprendizaje, página de contacto con validación y un **gestor de tareas** que funciona como objeto de prueba.

## Niveles de prueba en esta versión

| Nivel | Tecnología | Qué cubre | Comando |
|---|---|---|---|
| Unitarias | JUnit 5 + Mockito | `CursoService`, `TareaService` y `ContactoService` de forma aislada | `.\mvnw.cmd test` |
| Integración | Spring Boot + `HttpClient` | Controladores, servicios, repositorio y vistas por HTTP real | `.\mvnw.cmd test` |
| API | Postman + Newman | Búsqueda, filtros, detalle y formulario por HTTP | `.\postman\run-newman.ps1` |
| Base de datos | H2 + `JdbcTemplate` | Esquema, CRUD, restricciones y consultas SQL | `.\mvnw.cmd test` |
| E2E | Selenium + Chrome / Edge / Firefox | Recorridos completos de usuario en el navegador | `.\mvnw.cmd clean verify -Pe2e` |
| Datos | TestNG 7 + `DataProvider` | Catálogo y búsquedas parametrizadas por filas de datos | `.\mvnw.cmd test -Ptestng` |

La suite JUnit suma **63 pruebas** (incluye 6 de base de datos); con las **18 E2E** el total es de **81 pruebas**. El perfil TestNG añade **13 ejecuciones** parametrizadas. Ejecuta todo con navegadores visibles:

```powershell
.\mvnw.cmd clean verify -Pe2e
```

Las pruebas de TestNG se ejecutan aparte, sin repetir la suite JUnit:

```powershell
.\mvnw.cmd test -Ptestng
```

Para ejecutar las E2E sin ventanas (integración continua):

```powershell
.\mvnw.cmd clean verify -Pe2e -Dheadless.e2e=true
```

Para forzar un navegador en las suites de navegación:

```powershell
.\mvnw.cmd verify -Pe2e -Dnavegador.e2e=edge
```

Consulta `docs/versions/06-bd.md` para ver el alcance y la relación con el sílabo.

## Requisitos

- JDK 21 o superior
- Google Chrome, Microsoft Edge y Mozilla Firefox para la suite cross browser
- Maven Wrapper incluido (`mvnw` / `mvnw.cmd`)
- Node.js y Newman para automatizar la colección de Postman

## Drivers

La carpeta `driver/` contiene los WebDriver locales:

| Navegador | Archivo |
|---|---|
| Chrome | `driver/chromedriver.exe` |
| Edge | `driver/msedgedriver.exe` |
| Firefox | `driver/geckodriver.exe` |

`DriverFactory` usa primero el driver local y, si falta, recurre a Selenium Manager. Más detalles en `driver/README.md`.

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
│   ├── CursoServiceTest.java           # unitarias
│   └── CatalogoIntegracionTest.java    # integración
├── contacto
│   ├── ContactoServiceTest.java        # unitarias
│   └── ContactoIntegracionTest.java    # integración
├── tarea
│   ├── TareaServiceTest.java           # unitarias
│   └── TareaIntegracionTest.java       # integración
├── bd
│   └── BaseDatosTest.java              # H2 + JdbcTemplate
└── e2e
    ├── DriverFactory.java              # crea Chrome, Edge y Firefox
    ├── E2EBase.java                    # setup, clics JS y diagnóstico
    ├── CatalogoE2EIT.java              # catálogo, búsqueda, detalle, ruta, acerca y contacto
    ├── NavegacionE2EIT.java            # 404, pie, menú móvil y navegación activa
    ├── TareasE2EIT.java                # flujo del gestor de tareas
    ├── CrossBrowserE2EIT.java          # mismas pruebas en Chrome, Edge y Firefox
    └── pages                           # Page Object Model
        ├── PaginaBase.java
        ├── InicioPage.java
        ├── CatalogoPage.java
        ├── CursoDetallePage.java
        ├── ContactoPage.java
        ├── RutaPage.java
        ├── AcercaPage.java
        ├── Pagina404Page.java
        └── TareasPage.java
src/test/testng/java/com/example/javatesting
└── testng
    └── CatalogoDataProviderTest.java   # TestNG + DataProvider
postman
├── CodeLab.postman_collection.json
├── run-newman.ps1
└── README.md
selenium-ide
├── codelab.side
└── README.md
driver
├── chromedriver.exe
├── msedgedriver.exe
├── geckodriver.exe
└── README.md
```

## Cobertura de pruebas

- **Unitarias:** validación y normalización de títulos, búsqueda combinada de cursos, filtros por nivel, estadísticas del catálogo, validación del formulario de contacto y generación de identificadores.
- **Integración:** navegación y contenido de todas las páginas, búsqueda y filtros combinados, detalle de curso con temario, 404 personalizado, envío de contacto con errores y persistencia de tareas.
- **API con Postman:** inicio, catálogo, filtro por nivel, búsqueda, búsqueda combinada, detalle y contacto válido/inválido.
- **E2E:** catálogo con búsqueda y filtro, temario desplegable, compartir, ruta, acerca, contacto válido y con errores, 404, pie de página, menú móvil, sección activa, tareas y cross browser.
- **TestNG:** recuperación de los seis cursos y búsquedas combinadas mediante `DataProvider`.
- **Base de datos:** creación del esquema, inserción, actualización, borrado, restricción de título nulo, conteo y consultas ordenadas sobre H2.
- **Diagnóstico:** los fallos E2E generan captura y HTML en `target/e2e-debug/`.

## Documentación

- `docs/silabo/README.md` — relación entre las 18 semanas del sílabo y las ramas.
- `docs/versions/06-bd.md` — alcance, comandos y checklist de esta versión.
- `postman/README.md` — cómo importar y ejecutar la colección.
- `selenium-ide/README.md` — cómo abrir el proyecto `.side`.

## Tecnologías

- Java 21
- Spring Boot 4.2 (Web MVC + Thymeleaf)
- JUnit 5, Mockito y AssertJ
- TestNG 7 con DataProvider
- H2 + Spring JDBC (`JdbcTemplate`)
- Selenium 4.54 con Chrome, Edge y Firefox (visibles por defecto, headless opcional)
- Postman + Newman
- Maven (wrapper incluido)
