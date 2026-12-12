# VersiÃ³n 05 â€” AutomatizaciÃ³n con Newman

**Semana:** 5
**SesiÃ³n:** NÂ° 5
**Rama:** `version/05`
**Nivel:** Intermedio

## Objetivo

Automatizar la colecciÃ³n de integraciÃ³n con Newman y publicar un reporte reproducible para la entrega y la integraciÃ³n continua.

## Contenido del sÃ­labo cubierto

- EjecuciÃ³n de colecciones desde la lÃ­nea de comandos.
- Reportes `cli` y `json`.
- CÃ³digos de salida y automatizaciÃ³n en CI.
- Variables de entorno y URL base.

## QuÃ© incluye esta rama

- Todo lo de `version/04`.
- Script `postman/run-newman.ps1` con reporte en `target/newman-report.json`.
- DocumentaciÃ³n de la ejecuciÃ³n manual en Postman y automatizada con Newman.

## Comandos

### AplicaciÃ³n en marcha

```powershell
.\mvnw.cmd spring-boot:run
```

### ColecciÃ³n con Newman

```powershell
.\postman\run-newman.ps1
```

### EjecuciÃ³n directa

```powershell
newman run postman\CodeLab.postman_collection.json --reporters "cli,json" --reporter-json-export target\newman-report.json
```

## Evidencia para la entrega

- [x] Newman ejecuta **8 peticiones** y **22 aserciones** sin fallos.
- [x] El reporte `target/newman-report.json` se genera correctamente.
- [x] La suite JUnit se mantiene en **57 pruebas** en verde.

## Siguiente versiÃ³n

`version/06` incorpora las pruebas funcionales con Selenium IDE.
