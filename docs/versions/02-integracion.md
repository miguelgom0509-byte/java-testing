# Versión 02 — Integración y automatización con Newman

**Semanas:** 4 y 5
**Sesiones:** N° 4 y N° 5
**Rama:** `version/02-integracion`

## Objetivo

Diseñar y automatizar pruebas de integración sobre la API y las vistas de la aplicación, usando pruebas HTTP con Spring Boot, Postman y Newman.

## Contenido del sílabo cubierto

- Introducción a las pruebas de integración.
- Pruebas de API y tipos de peticiones (GET y POST).
- Diseño de pruebas sobre una API pública.
- Scripts y colecciones en Postman.
- Automatización de un flujo API con Newman.

## Qué incluye esta rama

- Todo lo de `version/01-fundamentos`.
- Pruebas de integración con `HttpClient`:
  - `CatalogoIntegracionTest`
  - `ContactoIntegracionTest`
  - `TareaIntegracionTest`
- Colección Postman: `postman/CodeLab.postman_collection.json`.
- Script de automatización: `postman/run-newman.ps1`.
- Reporte JSON generado en `target/newman-report.json`.

## Comandos

Pruebas JUnit de unidad e integración:

```powershell
.\mvnw.cmd test
```

Colección de Postman con la aplicación en marcha:

```powershell
.\mvnw.cmd spring-boot:run
.\postman\run-newman.ps1
```

## Evidencia para la entrega

- [x] `.\mvnw.cmd test` termina con `BUILD SUCCESS` y **57 pruebas** en verde.
- [ ] La colección de Postman se importa y ejecuta sin errores.
- [ ] Newman genera `target/newman-report.json` con todas las aserciones en verde.
- [x] Las pruebas cubren respuestas válidas, búsqueda, filtros y validaciones de error.

## Siguiente versión

`version/03-selenium` añade las pruebas funcionales E2E con Selenium WebDriver, localizadores, interacciones y esperas.
