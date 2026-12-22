# Java Testing · CodeLab

> **Versión 16 — Proyecto final (semana 16).**
> Cerrar el proyecto con todas las suites integradas, una prueba de aceptación del recorrido completo y la documentación de entrega.

CodeLab es una academia web de cursos de programación construida con **Java 21**, **Spring Boot 4.2** y **Thymeleaf**. Sirve como proyecto real para practicar pruebas unitarias, de integración, E2E y de base de datos a lo largo de 16 semanas.

La aplicación incluye catálogo con búsqueda y filtros, detalle de curso con temario desplegable, ruta de aprendizaje, página de contacto con validación y un **gestor de tareas** que funciona como objeto de prueba.

La aplicación evoluciona con las ramas: `version/01` es la versión más básica (portada, listado simple y contacto), `version/02` añade el catálogo con búsqueda y filtros, `version/03` incorpora el gestor de tareas y el formulario de contacto, y `version/04` completa la interfaz. A partir de `version/05` la funcionalidad se mantiene y cada versión mejora la automatización, la refactorización, la calidad de las pruebas y el acabado visual.

## Alcance de esta versión

- Todo lo de `version/15`.
- Pulido visual acumulativo y acabado de producto: portada, catálogo, detalle, formularios y pie renovados, con estilos de impresión.
- `ProyectoFinalE2EIT`: un estudiante busca un curso, abre su temario, envía una solicitud de contacto y usa el gestor de tareas.
- Documentación final con el mapa de las 16 semanas y las 16 ramas.

## Evolución visual

El HTML y el CSS también son acumulativos. Las versiones 01 a 04 ya tienen una interfaz propia y progresiva (básica, catálogo, interactiva y completa). A partir de `version/05`, cada rama parte del diseño anterior y añade una capa de acabado visible sin cambiar los selectores, los textos ni los flujos que usan las pruebas E2E. La portada incorpora una tira de calidad que crece con cada semana y el pie identifica la versión de diseño.

| Rama | Acabado visual |
|---|---|
| `version/05` | Capas de calidad, superficies suaves y foco en el proyecto |
| `version/06` | Botones y campos de formulario más consistentes |
| `version/07` | Tarjetas de curso con elevación y acento de color |
| `version/08` | Tipografía, ritmo y jerarquía más cuidados |
| `version/09` | Gestor de tareas con estados y bordes de acento |
| `version/10` | Cabecera, navegación y pie de página refinados |
| `version/11` | Transiciones suaves en tarjetas y enlaces |
| `version/12` | Alertas, estados vacíos y página 404 |
| `version/13` | Sistema de diseño y radios consistentes |
| `version/14` | Insignias y chips de calidad |
| `version/15` | Fondos, profundidad y contraste |
| `version/16` | Acabado de producto: portada, catálogo, detalle, formularios y pie |

El diseño final se aplica en `main` y en `version/16`; las ramas anteriores conservan su propio nivel de acabado.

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

### Acabado funcional

- Menú móvil con cierre por `Escape`, clic fuera, bloqueo del scroll de fondo y foco atrapado mientras está abierto.
- Formulario de contacto con contador de caracteres en vivo que avisa cuando faltan los 10 mínimos y alertas de error enfocadas automáticamente.
- Página 404 con buscador rápido y sugerencias, además de una página 500 amigable.
- Botón de compartir con respaldo de portapapeles y aviso accesible del resultado.
- Gestor de tareas adaptado a móvil en cuadrícula y áreas táctiles de al menos 44 px en filtros y menú.

### Tema Marvel Catalog (nuevo en main)

A partir de esta versión, la rama `main` incluye un tema visual completo inspirado en catálogos de personajes de cómic (estilo Marvel):

- **Paleta heroica**: rojo Marvel (`#e62429`), azul oscuro (`#1e3a5f`), dorado (`#ffd700`) y neutros profundos.
- **Tipografía de cómic**: fuentes `Bangers`, `Bebas Neue`, `Oswald` para encabezados; `Roboto` para cuerpo; `JetBrains Mono` para código.
- **Tarjetas estilo ficha de personaje**: miniatura con icono animado, badges de nivel e insignia, rating con estrellas, chips de temáticas y pie con instructor.
- **Efectos dinámicos**: animaciones de entrada escalonadas, *hover* con elevación y brillo, *badges* flotantes, iconos que "respiran".
- **Paneles de temario** tipo `<details>` con numeración circular, meta y lista de lecciones animada.
- **Inscripción lateral** con precio destacado ("Gratis"), métricas y lista de incluidos.
- **Responsive mobile-first**: grid de una columna en móvil, dos en tablet, varias en desktop; áreas táctiles ≥ 44 px.
- **Accesibilidad**: foco visible (`outline` dorado), `prefers-reduced-motion` desactiva animaciones, `prefers-contrast: high` refuerza bordes, *skip link*, regiones `aria-live`.
- **Impresión**: oculta decoraciones, fuerza colores sólidos.
- **Caché control**: CSS versionado (`?v=17`) + `Cache-Control: no-cache` para evitar plantillas antiguas en caché.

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

La entrega final suma **95 ejecuciones en verde**: 63 pruebas JUnit (unitarias, integración y base de datos), 19 pruebas E2E con Selenium y 13 pruebas TestNG con DataProvider. Consulta `docs/versions/16-proyecto-final.md` para el detalle y la relación con el sílabo.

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
- `docs/informe-completo-codelab.pdf` — informe completo del proyecto y de todas las ramas.
- `docs/informe-mejoras-codelab.pdf` — informe de mejoras de la interfaz y accesibilidad.

## Estado de las ramas

| Rama | Estado y contenido |
|---|---|
| `version/01` … `version/16` | Las 16 ramas semanales publicadas; cada una es acumulativa y conserva las pruebas y la documentación anteriores. |
| `main` | Entrega final integrada, documentación y corrección de caché de la cabecera. |
| `desarrollo` | Guía de integración en `docs/ramas/desarrollo.md`, rebasada sobre `main`. |
| `entrega` | Guía de presentación en `docs/ramas/entrega.md`, rebasada sobre `main`. |
| `interface` | Línea de diseño previa, conservada sin modificaciones. |

### Corrección de la cabecera

Se eliminaron los enlaces duplicados del menú de navegación, se añadió una regla CSS defensiva para restos de plantillas antiguas en caché, se versionó el CSS como `estilos.css?v=16` y se configuró `Cache-Control: no-cache` para recursos estáticos. Si la aplicación sigue abierta en `localhost:8080` desde antes de la corrección, recarga con `Ctrl+F5` o reinicia la ejecución.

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

Cada rama es acumulativa y conserva las pruebas y la documentación de las semanas anteriores. La aplicación pasa de la versión más básica en `version/01` a la interfaz completa en `version/04`; desde `version/05` se mantiene y cada rama refuerza la automatización y la calidad. La rama `main` integra la entrega final.

## Tecnologías

- Java 21
- Spring Boot 4.2 (Web MVC + Thymeleaf)
- JUnit 5, Mockito y AssertJ
- Selenium 4, TestNG y H2 en las versiones que los incorporan
- Maven Wrapper incluido
- Postman y Newman para la integración
