# Java Testing · CodeLab

> **Versión 02 — Diseño de pruebas unitarias (semana 2).**
> Convertir el listado simple de la versión 01 en un catálogo funcional y diseñar la suite unitaria del servicio de cursos con particiones de equivalencia, valores límite y cobertura de caminos.

CodeLab es una academia web de cursos de programación construida con **Java 21**, **Spring Boot 4.2** y **Thymeleaf**. Es el proyecto real que evoluciona durante las 16 semanas: empieza como una portada sencilla y termina como una aplicación completa con pruebas unitarias, de integración, E2E y de base de datos.

## Alcance de esta versión

- Todo lo de `version/01`.
- Catálogo con búsqueda por texto y filtros por nivel.
- Detalle de curso con temario, instructor, requisitos y proyecto.
- Estadísticas del catálogo en portada y listado.
- `CursoServiceTest` con 15 pruebas sobre listado, búsqueda, filtros, estadísticas y coherencia del temario.
- Casos válidos, inválidos, límites y combinaciones de búsqueda con nivel.

## Mejora respecto a la versión anterior

La versión 01 mostraba una lista fija y una página de contacto informativa. La versión 02 incorpora el modelo `Curso`, el `CursoService` y las páginas de catálogo y detalle. La búsqueda y los filtros ya funcionan, y el servicio queda protegido por pruebas unitarias.

## Niveles de prueba

| Nivel | Tecnología | Qué cubre | Comando |
|---|---|---|---|
| Arranque | JUnit 5 + Spring Boot Test | Contexto de la aplicación y endpoint de ejemplo | `.\mvnw.cmd test` |
| Unitarias | JUnit 5 | Servicio de cursos: listado, búsqueda, filtros, estadísticas y temario | `.\mvnw.cmd test` |

La suite de esta rama suma **17 pruebas JUnit** en verde. Consulta `docs/versions/02-diseno-unitario.md` para el detalle y la relación con el sílabo.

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

- `GET /` — portada con estadísticas y cursos destacados.
- `GET /cursos` — catálogo completo; admite búsqueda `?q=java` y filtro por nivel `?nivel=Principiante`.
- `GET /cursos/{slug}` — detalle del curso con temario, instructor, requisitos y proyecto.
- `GET /contacto` — información de contacto.
- `GET /api/hello` — endpoint de ejemplo.

## Comandos de esta versión

### Suite unitaria

```powershell
.\mvnw.cmd test
```

### Aplicación en marcha

```powershell
.\mvnw.cmd spring-boot:run
```

## Documentación

- `docs/versions/02-diseno-unitario.md` — alcance, comandos y checklist de esta semana.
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
