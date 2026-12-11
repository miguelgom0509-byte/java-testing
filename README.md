# Java Testing · CodeLab

> **Versión 07 — Proyecto final (semanas 1-16).**
> Entrega integrada con interfaz profesional, catálogo de cursos, pruebas unitarias, de integración, de base de datos, E2E cross browser, Page Object Model, TestNG y documentación del sílabo.

CodeLab es una academia web de cursos de programación construida con **Java 21**, **Spring Boot 4.2** y **Thymeleaf**. La aplicación es el objeto de prueba del curso: cada funcionalidad real se cubre con pruebas automatizadas en distintos niveles.

## Funcionalidades de la aplicación

- Inicio con estadísticas del catálogo, cursos destacados, ruta sugerida y gestor de tareas.
- Catálogo con **búsqueda por texto** y **filtros combinados por nivel**.
- Detalle de curso con temario desplegable por módulos, instructor, requisitos, audiencia, proyecto y cursos relacionados.
- Ruta de aprendizaje en tres fases.
- Página institucional con misión y stack tecnológico.
- Formulario de contacto con validación en servidor.
- Gestor de tareas con creación, finalización y eliminación.
- Diseño responsive, menú móvil accesible y acción para compartir un curso.

## Ramas por versión

| Rama | Semanas | Nivel | Contenido |
|---|---|---|---|
| `version/01-fundamentos` | 1-3 | Básico | Aplicación base y pruebas unitarias |
| `version/02-integracion` | 4-5 | Básico | Integración HTTP, Postman y Newman |
| `version/03-selenium` | 6-12 | Intermedio | Selenium IDE, WebDriver, esperas y cross browser |
| `version/04-pom` | 13 | Intermedio | Page Object Model |
| `version/05-testng` | 14 | Avanzado | TestNG y DataProvider |
| `version/06-bd` | 15 | Avanzado | Pruebas con base de datos H2 |
| `version/07-proyecto-final` | 16 | Avanzado | Proyecto final y prueba de aceptación |
| `main` | 16 | Final | Entrega integrada |
| `interface` | — | — | Trabajo de rediseño profesional de la interfaz |

Cada rama es acumulativa y conserva su propio `README.md` y `docs/versions/XX-*.md`. La columna **Semanas** indica el bloque que incorpora cada versión; los bloques suman las 16 semanas del sílabo. El mapa completo está en `docs/silabo/README.md`.

## Niveles de prueba

| Nivel | Tecnología | Qué cubre | Comando |
|---|---|---|---|
| Unitarias | JUnit 5 + Mockito | `CursoService`, `TareaService` y `ContactoService` aislados | `.\mvnw.cmd test` |
| Integración | Spring Boot + `HttpClient` | Controladores, servicios, repositorio y vistas por HTTP real | `.\mvnw.cmd test` |
| Base de datos | H2 + `JdbcTemplate` | Esquema, CRUD, restricciones y consultas SQL | `.\mvnw.cmd test` |
| Datos | TestNG 7 + `DataProvider` | Catálogo y búsquedas parametrizadas | `.\mvnw.cmd test -Ptestng` |
| API | Postman + Newman | Búsqueda, filtros, detalle y contacto por HTTP | `.\postman\run-newman.ps1` |
| E2E | Selenium + Chrome / Edge / Firefox | Recorridos completos con Page Object Model | `.\mvnw.cmd clean verify -Pe2e` |

### Conteos verificados

- **63 pruebas JUnit** (unitarias, integración y base de datos).
- **19 pruebas E2E** con Selenium.
- **82 pruebas** con navegador (63 + 19).
- **13 ejecuciones TestNG** con `DataProvider`.
- **95 pruebas** en total sumando TestNG.

## Comandos

Suite JUnit, integración y base de datos:

```powershell
.\mvnw.cmd test
```

Suite TestNG:

```powershell
.\mvnw.cmd test -Ptestng
```

Suite completa con navegadores visibles. Las E2E abren Chrome, Edge y Firefox para que puedas ver el recorrido:

```powershell
.\mvnw.cmd clean verify -Pe2e
```

Modo headless para integración continua:

```powershell
.\mvnw.cmd clean verify -Pe2e -Dheadless.e2e=true
```

Forzar un navegador en las suites de navegación:

```powershell
.\mvnw.cmd verify -Pe2e -Dnavegador.e2e=edge
```

## Postman y Newman

Con la aplicación en marcha:

```powershell
.\mvnw.cmd spring-boot:run
.\postman\run-newman.ps1
```

Si Newman no está instalado:

```powershell
npm install -g newman
```

La colección cubre inicio, catálogo, filtro por nivel, búsqueda, búsqueda combinada, detalle, contacto válido y contacto inválido.

## Requisitos

- JDK 21 o superior.
- Google Chrome, Microsoft Edge y Mozilla Firefox para la suite cross browser.
- Maven Wrapper incluido (`mvnw` / `mvnw.cmd`).
- Node.js y Newman para la colección de Postman.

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
- `GET /cursos/{slug}` — detalle del curso con temario, instructor, requisitos, proyecto y relacionados.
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
    ├── DriverFactory.java              # Chrome, Edge y Firefox
    ├── E2EBase.java                    # setup, clics JS y diagnóstico
    ├── CatalogoE2EIT.java              # catálogo, búsqueda, detalle, ruta, acerca y contacto
    ├── NavegacionE2EIT.java            # 404, pie, menú móvil y navegación activa
    ├── TareasE2EIT.java                # flujo del gestor de tareas
    ├── CrossBrowserE2EIT.java          # mismas pruebas en tres navegadores
    ├── ProyectoFinalE2EIT.java         # aceptación del recorrido completo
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
docs
├── silabo/README.md
└── versions
    ├── 01-fundamentos.md
    ├── 02-integracion.md
    ├── 03-selenium.md
    ├── 04-pom.md
    ├── 05-testng.md
    ├── 06-bd.md
    └── 07-proyecto-final.md
driver
├── chromedriver.exe
├── msedgedriver.exe
├── geckodriver.exe
└── README.md
```

## Cobertura de pruebas

- **Unitarias:** validación y normalización de títulos, búsqueda combinada de cursos, filtros por nivel, estadísticas del catálogo, validación del formulario de contacto y generación de identificadores.
- **Integración:** navegación y contenido de todas las páginas, búsqueda y filtros combinados, detalle de curso con temario, 404 personalizado, envío de contacto con errores y persistencia de tareas.
- **Base de datos:** esquema, inserción, actualización, borrado, restricciones `NOT NULL`, conteos y consultas ordenadas sobre H2.
- **TestNG:** recuperación de los seis cursos y búsquedas combinadas mediante `DataProvider`.
- **E2E:** catálogo con búsqueda y filtro, temario desplegable, compartir, ruta, acerca, contacto válido y con errores, 404, pie de página, menú móvil, sección activa, tareas, cross browser y aceptación final.
- **Diagnóstico:** los fallos E2E generan captura y HTML en `target/e2e-debug/`.

## Documentación

- `docs/silabo/README.md` — relación entre las 16 semanas del sílabo y las ramas.
- `docs/versions/01-fundamentos.md` a `docs/versions/07-proyecto-final.md` — alcance, comandos y checklist de cada versión.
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

## Estado de verificación

Verificado el 11 de diciembre de 2026:

- `.\mvnw.cmd test` → **63 pruebas OK**.
- `.\mvnw.cmd test -Ptestng` → **13 pruebas OK**.
- `.\mvnw.cmd clean verify -Pe2e` → **82 pruebas OK** (`BUILD SUCCESS`).
- `.\postman\run-newman.ps1` → **8 peticiones y 22 aserciones OK** (reporte en `target/newman-report.json`).
