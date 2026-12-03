# Java Testing

Academia web de cursos de programación con **Java 21**, **Spring Boot 4.2** y **Thymeleaf**, pensada para practicar los tres niveles de prueba con **JUnit 5** y **Selenium 4**.

La página principal muestra un catálogo de cursos de programación y un **gestor de tareas** real que sirve como proyecto práctico y objeto de prueba: crear tareas, completarlas y eliminarlas.

## Niveles de prueba

| Nivel | Tecnología | Qué cubre | Comando |
|---|---|---|---|
| Unitarias | JUnit 5 + Mockito | `TareaService` de forma aislada, sin Spring | `.\mvnw.cmd test -Dtest=TareaServiceTest` |
| Integración | Spring Boot + `HttpClient` | Controlador, servicio, repositorio y vistas por HTTP real | `.\mvnw.cmd test -Dtest=TareaIntegracionTest` |
| E2E | Selenium + Chrome | Flujo completo de usuario en el navegador | `.\mvnw.cmd verify -Pe2e` |

Todas las pruebas sin navegador:

```powershell
.\mvnw.cmd test
```

Todas, incluida la E2E (Chrome en modo headless, driver descargado automáticamente por Selenium Manager):

```powershell
.\mvnw.cmd verify -Pe2e
```

## Requisitos

- JDK 21 o superior
- Google Chrome (solo para las pruebas E2E)
- Maven Wrapper incluido (`mvnw` / `mvnw.cmd`)

## Cómo ejecutar la aplicación

```powershell
.\mvnw.cmd spring-boot:run
```

Abre `http://localhost:8080`.

### Endpoints

- `GET /` — página de la academia con cursos y gestor de tareas.
- `POST /tareas` — crea una tarea (formulario `titulo`).
- `POST /tareas/{id}/completar` — alterna el estado de una tarea.
- `POST /tareas/{id}/eliminar` — elimina una tarea.
- `GET /api/hello` — endpoint de ejemplo.

## Estructura

```
src/main/java/com/example/javatesting
├── JavaTestingApplication.java
├── HelloController.java
└── tarea
    ├── Tarea.java
    ├── TareaRepository.java
    ├── TareaService.java
    ├── TareaController.java
    └── TareaNoEncontradaException.java
src/main/resources
├── templates/index.html
└── static/css/estilos.css
src/test/java/com/example/javatesting
├── JavaTestingApplicationTests.java
├── tarea
│   ├── TareaServiceTest.java          # unitarias
│   └── TareaIntegracionTest.java      # integración
└── e2e
    └── TareasE2EIT.java               # E2E (perfil e2e)
```

## Tecnologías

- Java 21
- Spring Boot 4.2 (Web MVC + Thymeleaf)
- JUnit 5, Mockito, AssertJ
- Selenium 4.54 con Chrome headless
- Maven (wrapper incluido)
