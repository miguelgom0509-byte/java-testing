# Versión 01 — Fundamentos y pruebas unitarias

**Semanas:** 1 a 4
**Sesiones:** Socialización, N° 1, N° 2 y N° 3
**Rama:** `version/01-fundamentos`

## Objetivo

Construir la base de la aplicación y demostrar el diseño de pruebas unitarias con JUnit 5, aplicando Arrange-Act-Assert, aserciones y aislamiento de dependencias con Mockito.

## Contenido del sílabo cubierto

- Introducción a QA, QC y testing.
- Tipos de pruebas y automatización.
- Diseño de casos de prueba a partir de requisitos y criterios de aceptación.
- Método del camino básico y cobertura de código.
- Pruebas unitarias con JUnit 5: anotaciones, aserciones y ciclo de vida.
- Uso de Mockito para aislar servicios.

## Qué incluye esta rama

- Aplicación Spring Boot con las páginas de inicio, catálogo, detalle, ruta, acerca, contacto y 404.
- Gestor de tareas como objeto de prueba.
- Pruebas unitarias:
  - `CursoServiceTest`
  - `TareaServiceTest`
  - `ContactoServiceTest`
- Pruebas de arranque del contexto y del endpoint de ejemplo.

Las pruebas de integración y las E2E **no** forman parte de esta versión; se incorporan en las ramas `version/02-integracion` y `version/03-selenium`.

## Comandos

```powershell
.\mvnw.cmd test
```

Para ver el reporte:

```powershell
Get-ChildItem target\surefire-reports
```

## Evidencia para la entrega

- [x] `.\mvnw.cmd test` termina con `BUILD SUCCESS` y **33 pruebas** en verde.
- [x] Las pruebas unitarias cubren los servicios de cursos, tareas y contacto.
- [x] Los casos de prueba incluyen entradas válidas, inválidas y límites.
- [ ] El repositorio conserva la rama `version/01-fundamentos` con este documento.

## Siguiente versión

`version/02-integracion` añade las pruebas de integración HTTP y la colección de Postman/Newman.
