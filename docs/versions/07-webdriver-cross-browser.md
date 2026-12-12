# VersiÃ³n 07 â€” Selenium WebDriver y Cross Browser

**Semana:** 7
**SesiÃ³n:** NÂ° 7
**Rama:** `version/07`
**Nivel:** Intermedio

## Objetivo

Configurar Selenium WebDriver 4 y ejecutar el recorrido funcional en Chrome, Edge y Firefox, con drivers locales y modo headless para CI.

## Contenido del sÃ­labo cubierto

- Arquitectura de Selenium WebDriver.
- Drivers, Selenium Manager y ciclo de vida del navegador.
- Cross browser con Chrome, Edge y Firefox.
- Modo headless y parÃ¡metros de ejecuciÃ³n.

## QuÃ© incluye esta rama

- Todo lo de `version/06`.
- Dependencia `selenium-java` y perfil Maven `e2e`.
- Carpeta `driver/` con ChromeDriver, EdgeDriver y GeckoDriver.
- `DriverFactory`: crea el navegador y resuelve drivers.
- `E2EBase`: puerto aleatorio, esperas y diagnÃ³stico.
- `CrossBrowserE2EIT`: 2 recorridos Ã— 3 navegadores = 6 ejecuciones.

## Comandos

### Suite completa con navegadores visibles

```powershell
.\mvnw.cmd clean verify -Pe2e
```

### Modo headless para CI

```powershell
.\mvnw.cmd clean verify -Pe2e -Dheadless.e2e=true
```

### Forzar un navegador

```powershell
.\mvnw.cmd verify -Pe2e -Dnavegador.e2e=edge
```

## Evidencia para la entrega

- [x] Chrome, Edge y Firefox ejecutan los dos recorridos cross browser.
- [x] La suite suma **63 pruebas** con navegador (57 JUnit + 6 E2E).
- [x] Los drivers locales se usan cuando estÃ¡n disponibles y Selenium Manager como respaldo.

## Siguiente versiÃ³n

`version/08` profundiza en el manejo de elementos y localizadores.
