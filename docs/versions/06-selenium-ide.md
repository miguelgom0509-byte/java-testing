# VersiÃ³n 06 â€” Pruebas funcionales con Selenium IDE

**Semana:** 6
**SesiÃ³n:** NÂ° 6
**Rama:** `version/06`
**Nivel:** Intermedio

## Objetivo

Grabar y ejecutar un recorrido funcional con Selenium IDE antes de programar la misma lÃ³gica con WebDriver.

## Contenido del sÃ­labo cubierto

- Pruebas funcionales y pruebas de interfaz.
- GrabaciÃ³n, reproducciÃ³n y ediciÃ³n de scripts.
- Selenium IDE y proyectos `.side`.
- Del script grabado al cÃ³digo mantenible.

## QuÃ© incluye esta rama

- Todo lo de `version/05`.
- Proyecto `selenium-ide/codelab.side` con el recorrido de inicio, catÃ¡logo y detalle.
- GuÃ­a de uso de Selenium IDE y relaciÃ³n con la suite WebDriver.

## Comandos

### AplicaciÃ³n en marcha

```powershell
.\mvnw.cmd spring-boot:run
```

### Abrir Selenium IDE

```powershell
Abrir selenium-ide/codelab.side en la extensiÃ³n Selenium IDE
```

## Evidencia para la entrega

- [x] El proyecto `.side` se abre en Selenium IDE.
- [x] El recorrido valida inicio, catÃ¡logo y detalle de un curso.
- [x] La suite JUnit y Newman se mantienen sin cambios.

## Siguiente versiÃ³n

`version/07` implementa el mismo recorrido con Selenium WebDriver y cross browser.
