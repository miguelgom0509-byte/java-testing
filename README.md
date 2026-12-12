# Java Testing Â· CodeLab

> **VersiÃ³n 14 â€” TestNG y DataProvider (semana 14).**
> Incorporar TestNG y `DataProvider` para ejecutar el mismo caso con varios conjuntos de datos, manteniendo separadas las suites de JUnit y TestNG.

CodeLab es una academia web de cursos de programaciÃ³n construida con **Java 21**, **Spring Boot 4.2** y **Thymeleaf**. Sirve como proyecto real para practicar pruebas unitarias, de integraciÃ³n, E2E y de base de datos a lo largo de 16 semanas.

La aplicaciÃ³n incluye catÃ¡logo con bÃºsqueda y filtros, detalle de curso con temario desplegable, ruta de aprendizaje, pÃ¡gina de contacto con validaciÃ³n y un **gestor de tareas** que funciona como objeto de prueba.

## Alcance de esta versiÃ³n

- Todo lo de `version/13`.
- Dependencia TestNG y perfil Maven `testng`.
- Fuente `src/test/testng/java` aÃ±adida solo con el perfil.
- `CatalogoDataProviderTest` con 13 ejecuciones: 6 slugs, 6 bÃºsquedas y 1 prueba de estadÃ­sticas.

## Niveles de prueba

| Nivel | TecnologÃ­a | QuÃ© cubre | Comando |
|---|---|---|---|
| Arranque | JUnit 5 + Spring Boot Test | Contexto de la aplicaciÃ³n y endpoint de ejemplo | `.\mvnw.cmd test` |
| Unitarias | JUnit 5 + Mockito | Servicios de cursos, tareas y contacto | `.\mvnw.cmd test` |
| IntegraciÃ³n | Spring Boot Test + HttpClient | CatÃ¡logo, contacto y tareas | `.\mvnw.cmd test` |
| Newman | Postman + Newman | 8 peticiones y 22 aserciones | `.\postman\run-newman.ps1` |
| Selenium IDE | Selenium IDE | Recorrido funcional grabado | `Abrir `selenium-ide/codelab.side`` |
| E2E | Selenium 4 | Chrome, Edge y Firefox | `.\mvnw.cmd clean verify -Pe2e` |
| E2E con POM | Selenium 4 + Page Objects | Suite mantenible por pÃ¡gina | `.\mvnw.cmd clean verify -Pe2e` |
| TestNG | TestNG + DataProvider | 13 ejecuciones parametrizadas | `.\mvnw.cmd test -Ptestng` |

La suite de esta rama suma **75 pruebas con navegador** (JUnit + E2E) en verde. Consulta `docs/versions/14-testng.md` para el detalle y la relaciÃ³n con el sÃ­labo.

## Requisitos

- JDK 21 o superior
- Maven Wrapper incluido (`mvnw` / `mvnw.cmd`)
- Postman y Newman para las semanas 4 y 5
- Chrome, Edge y Firefox para las pruebas E2E
- Selenium IDE para la semana 6

## CÃ³mo ejecutar la aplicaciÃ³n

```powershell
.\mvnw.cmd spring-boot:run
```

Abre `http://localhost:8080`.

### Endpoints

- `GET /` â€” inicio con estadÃ­sticas, cursos destacados, ruta y gestor de tareas.
- `GET /cursos` â€” catÃ¡logo completo; admite bÃºsqueda `?q=java` y filtro por nivel `?nivel=Principiante`.
- `GET /cursos/{slug}` â€” detalle del curso con temario, instructor, requisitos, proyecto y cursos relacionados.
- `GET /ruta` â€” ruta de aprendizaje en tres fases.
- `GET /acerca` â€” informaciÃ³n de la academia, su misiÃ³n y su stack tecnolÃ³gico.
- `GET /contacto` â€” formulario de contacto.
- `POST /contacto` â€” valida y registra un mensaje (`nombre`, `email`, `mensaje`).
- `POST /tareas` â€” crea una tarea (formulario `titulo`).
- `POST /tareas/{id}/completar` â€” alterna el estado de una tarea.
- `POST /tareas/{id}/eliminar` â€” elimina una tarea.
- `GET /api/hello` â€” endpoint de ejemplo.

## Comandos de esta versiÃ³n

### Suite JUnit + E2E

```powershell
.\mvnw.cmd clean verify -Pe2e
```

### Suite TestNG

```powershell
.\mvnw.cmd test -Ptestng
```

## DocumentaciÃ³n

- `docs/versions/14-testng.md` â€” alcance, comandos y checklist de esta semana.
- `docs/silabo/README.md` â€” mapa completo de las 16 semanas y las ramas.

## Mapa de las 16 semanas

| Semana | Tema | Rama |
|---|---|---|
| 1 | Fundamentos y diseÃ±o de pruebas | `version/01` |
| 2 | DiseÃ±o de pruebas unitarias | `version/02` |
| 3 | JUnit 5 y Mockito | `version/03` |
| 4 | Pruebas de integraciÃ³n y Postman | `version/04` |
| 5 | AutomatizaciÃ³n con Newman | `version/05` |
| 6 | Pruebas funcionales con Selenium IDE | `version/06` |
| 7 | Selenium WebDriver y Cross Browser | `version/07` |
| 8 | Elementos y localizadores | `version/08` |
| 9 | Interacciones con elementos web | `version/09` |
| 10 | Localizadores avanzados | `version/10` |
| 11 | SincronizaciÃ³n y esperas | `version/11` |
| 12 | Manejo de excepciones y diagnÃ³stico | `version/12` |
| 13 | Page Object Model | `version/13` |
| 14 | TestNG y DataProvider | `version/14` |
| 15 | Pruebas con base de datos | `version/15` |
| 16 | Proyecto final | `version/16` |

Cada rama es acumulativa y conserva las pruebas y la documentaciÃ³n de las semanas anteriores. La rama `main` integra la entrega final.

## TecnologÃ­as

- Java 21
- Spring Boot 4.2 (Web MVC + Thymeleaf)
- JUnit 5, Mockito y AssertJ
- Selenium 4, TestNG y H2 en las versiones que los incorporan
- Maven Wrapper incluido
- Postman y Newman para la integraciÃ³n
