# Java Testing

Academia web de cursos de programación con **Java 21**, **Spring Boot 4.2** y **Thymeleaf**, pensada para practicar los tres niveles de prueba con **JUnit 5** y **Selenium 4**.

La aplicación incluye un catálogo de cursos con filtros, páginas de detalle, una ruta de aprendizaje, una página de contacto con validación y un **gestor de tareas** real que sirve como proyecto práctico y objeto de prueba.

## Niveles de prueba

| Nivel | Tecnología | Qué cubre | Comando |
|---|---|---|---|
| Unitarias | JUnit 5 + Mockito | `TareaService`, `CursoService` y `ContactoService` de forma aislada | `.\mvnw.cmd test -Dtest='*ServiceTest'` |
| Integración | Spring Boot + `HttpClient` | Controladores, servicios, repositorio y vistas por HTTP real | `.\mvnw.cmd test -Dtest='*IntegracionTest'` |
| E2E | Selenium + Chrome / Edge / Firefox | Recorridos completos de usuario en el navegador | `.\mvnw.cmd verify -Pe2e` |

Todas las pruebas sin navegador (57 pruebas):

```powershell
.\mvnw.cmd test
```

Todas, incluidas las 18 E2E de Selenium (75 en total). Las E2E abren Chrome, Edge y Firefox de forma visible para que puedas ver el recorrido:

```powershell
.\mvnw.cmd clean verify -Pe2e
```

Para ejecutarlas sin ventanas (por ejemplo, en integración continua):

```powershell
.\mvnw.cmd clean verify -Pe2e -Dheadless.e2e=true
```

Las pruebas E2E usan los drivers incluidos en la carpeta `driver/`. Para forzar un navegador concreto en las suites de navegación:

```powershell
.\mvnw.cmd verify -Pe2e -Dnavegador.e2e=edge
```

## Requisitos

- JDK 21 o superior
- Google Chrome, Microsoft Edge o Mozilla Firefox (las E2E se omiten si el navegador no está disponible)
- Maven Wrapper incluido (`mvnw` / `mvnw.cmd`)

## Drivers

La carpeta `driver/` contiene los WebDriver locales:

| Navegador | Archivo |
|---|---|
| Chrome | `driver/chromedriver.exe` |
| Edge | `driver/msedgedriver.exe` |
| Firefox | `driver/geckodriver.exe` |

`DriverFactory` configura automáticamente las propiedades de Selenium para usarlos. Si falta un driver, Selenium Manager lo descarga. Más detalles en `driver/README.md`.

## Cómo ejecutar la aplicación

```powershell
.\mvnw.cmd spring-boot:run
```

Abre `http://localhost:8080`.

### Endpoints

- `GET /` — página de inicio con estadísticas, cursos destacados, ruta y gestor de tareas.
- `GET /cursos` — catálogo completo; admite búsqueda `?q=java` y filtro por nivel `?nivel=Principiante`.
- `GET /cursos/{slug}` — detalle de un curso con temario desplegable, instructor, requisitos, proyecto y cursos relacionados.
- `GET /ruta` — ruta de aprendizaje en tres fases.
- `GET /acerca` — información de la academia, su misión y su stack tecnológico.
- `GET /contacto` — formulario de contacto con validación en servidor.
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
│   ├── Modulo.java
│   ├── Estadisticas.java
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
└── e2e
    ├── DriverFactory.java              # crea Chrome, Edge y Firefox
    ├── E2EBase.java                    # setup y diagnóstico común
    ├── TareasE2EIT.java                # flujo del gestor de tareas
    ├── CatalogoE2EIT.java              # catálogo, ruta, acerca y contacto
    ├── NavegacionE2EIT.java            # 404, pie de página y navegación activa
    └── CrossBrowserE2EIT.java          # mismas pruebas en Chrome, Edge y Firefox
driver
├── chromedriver.exe
├── msedgedriver.exe
├── geckodriver.exe
└── README.md
```

## Cobertura de pruebas

- **Unitarias:** validación y normalización de títulos, búsqueda y filtrado de cursos, validación del formulario de contacto y generación de identificadores.
- **Integración:** navegación y contenido de todas las páginas, búsqueda combinada con filtros, detalle de curso, 404 personalizado, envío de contacto con errores y persistencia de tareas.
- **E2E:** recorrido del catálogo con búsqueda y filtro, temario desplegable, navegación por ruta y acerca, envío del formulario de contacto, validación de errores, página 404, enlaces del pie, menú móvil, sección activa y flujo completo de crear, completar y eliminar tareas.
- **Multiplataforma:** el recorrido del catálogo y el formulario de contacto se repiten con Chrome, Edge y Firefox usando sus drivers locales.
- **Interfaz:** diseño responsive, menú móvil accesible, búsqueda global, filtros combinados, estadísticas, tarjetas de curso, temario desplegable y botón para compartir.

## Tecnologías

- Java 21
- Spring Boot 4.2 (Web MVC + Thymeleaf)
- JUnit 5, Mockito, AssertJ
- Selenium 4.54 con Chrome, Edge y Firefox (visibles por defecto, headless opcional)
- Maven (wrapper incluido)
