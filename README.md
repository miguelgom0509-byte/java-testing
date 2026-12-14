# Java Testing · CodeLab

> **Versión 15 — Pruebas con base de datos (semana 15).**
> Automatizar pruebas contra una base de datos relacional con H2 en memoria, `JdbcTemplate` y SQL real: esquema, CRUD, restricciones y consultas.

CodeLab es una academia web de cursos de programación construida con **Java 21**, **Spring Boot 4.2** y **Thymeleaf**. Sirve como proyecto real para practicar pruebas unitarias, de integración, E2E y de base de datos a lo largo de 16 semanas.

La aplicación incluye catálogo con búsqueda y filtros, detalle de curso con temario desplegable, ruta de aprendizaje, página de contacto con validación y un **gestor de tareas** que funciona como objeto de prueba.

La interfaz también evoluciona: el diseño HTML/CSS se pule de forma acumulativa en cada versión.

La aplicación está completa desde `version/04`; esta rama conserva esa funcionalidad y añade las pruebas con base de datos.

## Alcance de esta versión

- Todo lo de `version/14`.
- Pulido visual acumulativo: fondos, profundidad y contraste.
- Dependencias de prueba `spring-jdbc` y `h2`.
- `BaseDatosTest` con 6 pruebas: CRUD, restricción `NOT NULL`, conteo y consulta filtrada.
- Base H2 en memoria `jdbc:h2:mem:codelab_bd`, recreada antes de cada prueba.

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

La suite de esta rama suma **81 pruebas con navegador** (JUnit + E2E) en verde. Consulta `docs/versions/15-base-de-datos.md` para el detalle y la relación con el sílabo.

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

### Suite JUnit + integración + BD

```powershell
.\mvnw.cmd test
```

### Suite TestNG

```powershell
.\mvnw.cmd test -Ptestng
```

### Suite completa con navegador

```powershell
.\mvnw.cmd clean verify -Pe2e
```

## Documentación

- `docs/versions/15-base-de-datos.md` — alcance, comandos y checklist de esta semana.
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
