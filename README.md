# Java Testing · CodeLab

> **Versión 16 — Proyecto final (semana 16).**
> Cerrar el proyecto con todas las suites integradas, una prueba de aceptación del recorrido completo y la documentación de entrega.

CodeLab es una academia web de cursos de programación construida con **Java 21**, **Spring Boot 4.2** y **Thymeleaf**. Sirve como proyecto real para practicar pruebas unitarias, de integración, E2E y de base de datos a lo largo de 16 semanas.

La aplicación incluye catálogo con búsqueda y filtros, detalle de curso con temario desplegable, ruta de aprendizaje, página de contacto con validación y un **gestor de tareas** que funciona como objeto de prueba.

La interfaz también evoluciona: el diseño HTML/CSS se pule de forma acumulativa en cada versión.

La aplicación está completa desde `version/04`; esta rama conserva esa funcionalidad y cierra el proyecto con la prueba de aceptación del recorrido completo.

## Alcance de esta versión

- Todo lo de `version/15`.
- Pulido visual acumulativo y acabado de producto: portada, catálogo, detalle, formularios y pie renovados, con estilos de impresión.
- `ProyectoFinalE2EIT`: un estudiante busca un curso, abre su temario, envía una solicitud de contacto y usa el gestor de tareas.
- Documentación final con el mapa de las 16 semanas y las 16 ramas.

## Evolución HTML y accesibilidad

El HTML también crece de forma acumulativa sin cambiar IDs, clases, textos ni flujos usados por las pruebas. Las ramas `version/01` a `version/03` incorporan la base semántica, los metadatos sociales, los datos estructurados y los formularios accesibles; a partir de `version/04` cada rama añade una capa:

| Rama | Capa HTML acumulada |
|---|---|
| `version/04` | `aria-current` en migas, foco al contenido, metadatos sociales, JSON-LD de organización y sitio, tarjetas etiquetadas y `aria-live` |
| `version/05` | JSON-LD `CollectionPage` y `Course` |
| `version/06` | `noindex` en la 404, `robots` explícito y `FAQPage` |
| `version/07` | `aria-describedby`, `aria-required`, `inputmode` y `enterkeyhint` en formularios |
| `version/08` | `aria-current` en filtros activos y aviso de catálogo vacío |
| `version/09` | Regiones informativas, 404 y FAQ etiquetadas |
| `version/10` | Separadores decorativos ocultos y regiones complementarias con título |
| `version/11` | JSON-LD `WebPage`, `AboutPage`, `ContactPage` y `BreadcrumbList` |
| `version/12` | `aria-live` en compartir y formularios con nombre accesible |
| `version/13` | Organización enriquecida con GitHub y punto de contacto |
| `version/14` | `ItemList` de fases de la ruta |
| `version/15` | Contador y avisos del gestor de tareas accesibles |
| `version/16` | `WebPage` en la portada y aviso de pestaña nueva en GitHub |

Cada página conserva un único `h1`, el menú móvil mantiene `aria-expanded` y el pie no duplica enlaces. El detalle de cada capa está en `docs/versions/01-fundamentos.md` a `docs/versions/16-proyecto-final.md`.

## Acabado funcional

- Menú móvil con cierre por `Escape`, foco atrapado, bloqueo del scroll de fondo y accesos rápidos a catálogo y contacto.
- Contador en vivo en el formulario de contacto, alertas de error enfocadas y botón de compartir con respaldo de portapapeles y aviso accesible.
- Página 404 con buscador rápido y sugerencias, página 500 amigable y gestor de tareas en cuadrícula en móvil.

## Niveles de prueba

| Nivel | Tecnología | Qué cubre | Comando |
|---|---|---|---|
| Arranque | JUnit 5 + Spring Boot Test | Contexto de la aplicación y endpoint de ejemplo | `.\mvnw.cmd test` |
| Unitarias | JUnit 5 + Mockito | Servicios de cursos, tareas y contacto | `.\mvnw.cmd test` |
| Integración | Spring Boot Test + HttpClient | Catálogo, contacto y tareas | `.\mvnw.cmd test` |
| Newman | Postman + Newman | 8 peticiones y 22 aserciones | `.\postman\run-newman.ps1` |
| Selenium IDE | Selenium IDE | Recorrido funcional grabado | `Abrir `selenium-ide/codelab.side`` |
| E2E | Selenium 4 | Chrome, Edge y Firefox | `.\mvnw.cmd clean verify -Pe2e` |
| E2E con POM | Selenium 4 + Page Objects | Suite mantenible por página | `.\mvnw.cmd clean verify -Pe2e` |
| TestNG | TestNG + DataProvider | 13 ejecuciones parametrizadas | `.\mvnw.cmd test -Ptestng` |
| Base de datos | H2 + JdbcTemplate | CRUD, restricciones y consultas | `.\mvnw.cmd test` |

La suite de esta rama suma **82 pruebas con navegador** (JUnit + E2E) en verde. Consulta `docs/versions/16-proyecto-final.md` para el detalle y la relación con el sílabo.

## Requisitos

- JDK 21 o superior
- Maven Wrapper incluido (`mvnw` / `mvnw.cmd`)
- Postman y Newman para las semanas 4 y 5
- Chrome, Edge y Firefox para las pruebas E2E
- Selenium IDE para la semana 6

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

## Comandos de esta versión

### JUnit + integración + base de datos

```powershell
.\mvnw.cmd test
```

### TestNG + DataProvider

```powershell
.\mvnw.cmd test -Ptestng
```

### Suite completa con navegadores visibles

```powershell
.\mvnw.cmd clean verify -Pe2e
```

### Modo headless para CI

```powershell
.\mvnw.cmd clean verify -Pe2e -Dheadless.e2e=true
```

## Documentación

- `docs/versions/16-proyecto-final.md` — alcance, comandos y checklist de esta semana.
- `docs/silabo/README.md` — mapa completo de las 16 semanas y las ramas.

## Mapa de las 16 semanas

| Semana | Tema | Rama |
|---|---|---|
| 1 | Fundamentos y diseño de pruebas | `version/01` |
| 2 | Diseño de pruebas unitarias | `version/02` |
| 3 | JUnit 5 y Mockito | `version/03` |
| 4 | Pruebas de integración y Postman | `version/04` |
| 5 | Automatización con Newman | `version/05` |
| 6 | Pruebas funcionales con Selenium IDE | `version/06` |
| 7 | Selenium WebDriver y Cross Browser | `version/07` |
| 8 | Elementos y localizadores | `version/08` |
| 9 | Interacciones con elementos web | `version/09` |
| 10 | Localizadores avanzados | `version/10` |
| 11 | Sincronización y esperas | `version/11` |
| 12 | Manejo de excepciones y diagnóstico | `version/12` |
| 13 | Page Object Model | `version/13` |
| 14 | TestNG y DataProvider | `version/14` |
| 15 | Pruebas con base de datos | `version/15` |
| 16 | Proyecto final | `version/16` |

Cada rama es acumulativa y conserva las pruebas y la documentación de las semanas anteriores. La rama `main` integra la entrega final.

## Tecnologías

- Java 21
- Spring Boot 4.2 (Web MVC + Thymeleaf)
- JUnit 5, Mockito y AssertJ
- Selenium 4, TestNG y H2 en las versiones que los incorporan
- Maven Wrapper incluido
- Postman y Newman para la integración
