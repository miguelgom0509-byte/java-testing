# Java Testing · CodeLab

> **Versión 04 — Pruebas de integración y Postman (semana 4).**
> Completar la aplicación con ruta de aprendizaje, acerca, 404 y navegación responsive, y validar la integración entre controladores, servicios y vistas con pruebas HTTP y una colección de Postman ejecutable.

CodeLab es una academia web de cursos de programación construida con **Java 21**, **Spring Boot 4.2** y **Thymeleaf**. Es el proyecto real que evoluciona durante las 16 semanas: empieza como una portada sencilla y termina como una aplicación completa con pruebas unitarias, de integración, E2E y de base de datos.

## Alcance de esta versión

- Todo lo de `version/03`.
- Ruta de aprendizaje en tres fases, página "Acerca de" y página 404 amigable.
- Navegación responsive con menú móvil, pie de página completo y metadatos compartidos.
- `CatalogoIntegracionTest` con 13 pruebas de páginas, filtros, búsqueda y detalle.
- `ContactoIntegracionTest` con 6 pruebas de formulario, validación y normalización.
- `TareaIntegracionTest` con 5 pruebas de creación, estado y borrado.
- Colección `postman/CodeLab.postman_collection.json` con 8 peticiones.

## Mejora respecto a la versión anterior

La versión 03 ya permitía crear tareas y enviar mensajes, pero todavía faltaban la ruta, la página "Acerca de", el 404 y la navegación responsive. La versión 04 completa la aplicación: a partir de aquí la funcionalidad está terminada y las semanas siguientes se centran en automatizar y elevar la calidad de las pruebas.

## Niveles de prueba

| Nivel | Tecnología | Qué cubre | Comando |
|---|---|---|---|
| Arranque | JUnit 5 + Spring Boot Test | Contexto de la aplicación y endpoint de ejemplo | `.\mvnw.cmd test` |
| Unitarias | JUnit 5 + Mockito | Servicios de cursos, tareas y contacto | `.\mvnw.cmd test` |
| Integración | Spring Boot Test + HttpClient | Catálogo, contacto y tareas | `.\mvnw.cmd test` |

La suite de esta rama suma **57 pruebas JUnit** en verde. Consulta `docs/versions/04-integracion-postman.md` para el detalle y la relación con el sílabo.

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

### Endpoints de esta versión

- `GET /` — inicio con estadísticas, cursos destacados y gestor de tareas.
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

### Suite JUnit de unidad e integración

```powershell
.\mvnw.cmd test
```

### Aplicación para ejecutar Postman

```powershell
.\mvnw.cmd spring-boot:run
```

## Documentación

- `docs/versions/04-integracion-postman.md` — alcance, comandos y checklist de esta semana.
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

Cada rama es acumulativa: la aplicación y la suite crecen semana a semana. La rama `main` integra la entrega final.

## Tecnologías

- Java 21
- Spring Boot 4.2 (Web MVC + Thymeleaf)
- JUnit 5, Mockito y AssertJ
- Selenium 4, TestNG y H2 en las versiones que los incorporan
- Maven Wrapper incluido
- Postman y Newman para la integración
