# Java Testing · CodeLab

> **Versión 03 — JUnit 5 y Mockito (semana 3).**
> Completar la aplicación con el gestor de tareas y el formulario de contacto, y ampliar la suite unitaria con JUnit 5 y Mockito para aislar dependencias y cubrir validaciones, estados y excepciones.

CodeLab es una academia web de cursos de programación construida con **Java 21**, **Spring Boot 4.2** y **Thymeleaf**. Es el proyecto real que evoluciona durante las 16 semanas: empieza como una portada sencilla y termina como una aplicación completa con pruebas unitarias, de integración, E2E y de base de datos.

## Alcance de esta versión

- Todo lo de `version/02`.
- Gestor de tareas en la portada: crear, completar, reabrir y eliminar.
- Formulario de contacto con validación, mensajes de error y confirmación.
- `TareaServiceTest` con 6 pruebas de creación, validación, cambio de estado y borrado.
- `ContactoServiceTest` con 10 pruebas de validación, normalización e identificadores.

## Mejora respecto a la versión anterior

La versión 02 tenía catálogo y detalle, pero el contacto era solo informativo y no existía el gestor de tareas. La versión 03 añade las dos funcionalidades interactivas del proyecto y las prueba en aislamiento con Mockito. La aplicación ya permite crear tareas y enviar mensajes reales.

## Niveles de prueba

| Nivel | Tecnología | Qué cubre | Comando |
|---|---|---|---|
| Arranque | JUnit 5 + Spring Boot Test | Contexto de la aplicación y endpoint de ejemplo | `.\mvnw.cmd test` |
| Unitarias | JUnit 5 + Mockito | Servicios de cursos, tareas y contacto | `.\mvnw.cmd test` |

La suite de esta rama suma **33 pruebas JUnit** en verde. Consulta `docs/versions/03-junit-mockito.md` para el detalle y la relación con el sílabo.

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

- `GET /` — portada con estadísticas, cursos destacados y gestor de tareas.
- `GET /cursos` — catálogo con búsqueda `?q=java` y filtro por nivel `?nivel=Principiante`.
- `GET /cursos/{slug}` — detalle del curso con temario, instructor, requisitos y proyecto.
- `GET /contacto` — formulario de contacto.
- `POST /contacto` — valida y registra un mensaje (`nombre`, `email`, `mensaje`).
- `POST /tareas` — crea una tarea (formulario `titulo`).
- `POST /tareas/{id}/completar` — alterna el estado de una tarea.
- `POST /tareas/{id}/eliminar` — elimina una tarea.
- `GET /api/hello` — endpoint de ejemplo.

## Comandos de esta versión

### Suite unitaria completa

```powershell
.\mvnw.cmd test
```

### Aplicación en marcha

```powershell
.\mvnw.cmd spring-boot:run
```

## Documentación

- `docs/versions/03-junit-mockito.md` — alcance, comandos y checklist de esta semana.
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
