# Java Testing · CodeLab

> **Versión 01 — Fundamentos y diseño de pruebas (semana 1).**
> Construir la versión más básica de CodeLab y establecer el lenguaje común de calidad: tipos de prueba, criterios de aceptación, diseño de casos y primeras pruebas de arranque.

CodeLab es una academia web de cursos de programación construida con **Java 21**, **Spring Boot 4.2** y **Thymeleaf**. Es el proyecto real que evoluciona durante las 16 semanas: empieza como una portada sencilla y termina como una aplicación completa con pruebas unitarias, de integración, E2E y de base de datos.

## Alcance de esta versión

Esta es la versión más básica del proyecto. Todavía no hay servicios, filtros, detalle de curso, ruta de aprendizaje ni gestor de tareas.

- Portada con presentación, tres cursos destacados y llamada a la acción.
- Listado simple de los seis cursos, sin búsqueda ni filtros.
- Página de contacto informativa con correo y horario.
- `JavaTestingApplicationTests`: verifica que el contexto de Spring Boot carga.
- `HelloControllerTests`: verifica el endpoint `/api/hello`.
- Guía de diseño de casos de prueba y criterios de aceptación.

## Niveles de prueba

| Nivel | Tecnología | Qué cubre | Comando |
|---|---|---|---|
| Arranque | JUnit 5 + Spring Boot Test | Contexto de la aplicación y endpoint de ejemplo | `.\mvnw.cmd test` |

La suite de esta rama suma **2 pruebas JUnit** en verde. Consulta `docs/versions/01-fundamentos.md` para el detalle y la relación con el sílabo.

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

- `GET /` — portada con tres cursos destacados.
- `GET /cursos` — listado simple de los seis cursos.
- `GET /contacto` — información de contacto.
- `GET /api/hello` — endpoint de ejemplo.

## Comandos de esta versión

### Pruebas de arranque

```powershell
.\mvnw.cmd test
```

### Aplicación en marcha

```powershell
.\mvnw.cmd spring-boot:run
```

## Documentación

- `docs/versions/01-fundamentos.md` — alcance, comandos y checklist de esta semana.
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
