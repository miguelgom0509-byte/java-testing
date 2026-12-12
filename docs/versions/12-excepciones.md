# VersiÃ³n 12 â€” Manejo de excepciones y diagnÃ³stico

**Semana:** 12
**SesiÃ³n:** NÂ° 12
**Rama:** `version/12`
**Nivel:** Avanzado

## Objetivo

Diagnosticar fallos con capturas, HTML y manejo de excepciones, y validar los errores controlados de la aplicaciÃ³n.

## Contenido del sÃ­labo cubierto

- Excepciones de Selenium y su lectura.
- Captura de pantalla y cÃ³digo fuente en fallos.
- Errores 404 y validaciones de formulario.
- Trazabilidad y depuraciÃ³n de la suite.

## QuÃ© incluye esta rama

- Todo lo de `version/11`.
- `ErroresE2EIT` con 3 pruebas: errores de contacto, pÃ¡gina 404 y tÃ­tulo vacÃ­o.
- DiagnÃ³stico automÃ¡tico en `target/e2e-debug/` desde `E2EBase`.

## Comandos

### Suite completa con navegador

```powershell
.\mvnw.cmd clean verify -Pe2e
```

## Evidencia para la entrega

- [x] La suite suma **79 pruebas** con navegador (57 JUnit + 22 E2E).
- [x] Los fallos generan captura e HTML en `target/e2e-debug/`.
- [x] La pÃ¡gina 404 y las validaciones muestran los mensajes esperados.

## Siguiente versiÃ³n

`version/13` refactoriza la suite E2E con Page Object Model.
