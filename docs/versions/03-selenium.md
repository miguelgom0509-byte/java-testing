# Versión 03 — Pruebas funcionales con Selenium WebDriver

**Semanas:** 6 a 12
**Sesiones:** N° 6 a N° 12
**Rama:** `version/03-selenium`

## Objetivo

Automatizar recorridos funcionales de la aplicación con Selenium WebDriver, aplicando localizadores, interacciones, esperas y manejo de excepciones en Chrome, Edge y Firefox.

## Contenido del sílabo cubierto

- Introducción a las pruebas funcionales y a Selenium IDE.
- Instalación y configuración de Selenium WebDriver.
- Cross Browser con Chrome, Edge y Firefox.
- Localizadores tradicionales, CSS y XPath.
- Interacciones: clic, escritura y navegación.
- Localizadores avanzados y elementos dinámicos.
- Esperas implícitas y explícitas con `WebDriverWait`.
- Manejo de excepciones y diagnóstico de fallos.

## Qué incluye esta rama

- Todo lo de `version/02-integracion`.
- Proyecto de Selenium IDE: `selenium-ide/codelab.side`.
- Suite E2E con Selenium 4:
  - `CatalogoE2EIT`
  - `NavegacionE2EIT`
  - `TareasE2EIT`
  - `CrossBrowserE2EIT`
- `DriverFactory` con drivers locales y Selenium Manager como respaldo.
- `E2EBase` con esperas explícitas y captura de pantalla/HTML cuando falla una prueba.

## Comandos

Suite completa con navegadores visibles:

```powershell
.\mvnw.cmd clean verify -Pe2e
```

Modo headless para integración continua:

```powershell
.\mvnw.cmd clean verify -Pe2e -Dheadless.e2e=true
```

Forzar un navegador:

```powershell
.\mvnw.cmd verify -Pe2e -Dnavegador.e2e=edge
```

## Evidencia para la entrega

- [x] `.\mvnw.cmd clean verify -Pe2e` termina con `BUILD SUCCESS` y **75 pruebas** en verde.
- [x] Chrome, Edge y Firefox ejecutan las pruebas de cross browser.
- [x] Los fallos generan captura y HTML en `target/e2e-debug/`.
- [ ] El proyecto `.side` se abre y ejecuta en Selenium IDE.

## Siguiente versión

`version/04-pom` reorganiza la suite E2E con el patrón Page Object Model.
