# Java Testing

Proyecto de ejemplo con **Java 21** y **Spring Boot 4.2** para practicar pruebas automatizadas y desarrollo de APIs REST.

## Requisitos

- JDK 21 o superior
- Maven Wrapper incluido (`mvnw` / `mvnw.cmd`)

## Cómo ejecutar

```bash
./mvnw spring-boot:run
```

En Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

La aplicación arranca en `http://localhost:8080`.

## Endpoint de ejemplo

```bash
curl http://localhost:8080/api/hello
```

Respuesta:

```json
{"message":"Hello, Spring Boot!"}
```

## Pruebas

```bash
./mvnw test
```

## Estructura

```
src/main/java/com/example/javatesting
├── JavaTestingApplication.java
└── HelloController.java
src/test/java/com/example/javatesting
├── JavaTestingApplicationTests.java
└── HelloControllerTests.java
```

## Tecnologías

- Java 21
- Spring Boot 4.2
- Spring Web (MVC)
- JUnit 5
