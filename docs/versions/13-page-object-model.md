# VersiÃ³n 13 â€” Page Object Model

**Semana:** 13
**SesiÃ³n:** NÂ° 13
**Rama:** `version/13`
**Nivel:** Avanzado

## Objetivo

Refactorizar la suite E2E con Page Object Model: cada pÃ¡gina encapsula sus localizadores y acciones, y las pruebas expresan intenciÃ³n de negocio.

## Contenido del sÃ­labo cubierto

- SeparaciÃ³n entre pruebas y pÃ¡ginas.
- EncapsulaciÃ³n de localizadores y acciones.
- ReutilizaciÃ³n de esperas y clics.
- Mantenimiento cuando cambia la interfaz.

## QuÃ© incluye esta rama

- Todo lo de `version/12`.
- Paquete `e2e/pages/` con `PaginaBase`, `InicioPage`, `CatalogoPage`, `CursoDetallePage`, `ContactoPage`, `RutaPage`, `AcercaPage`, `Pagina404Page` y `TareasPage`.
- Las 18 pruebas E2E reescritas con Page Objects; las pruebas didÃ¡cticas de esperas y errores se consolidan en las clases POM.

## Comandos

### Suite completa con navegador

```powershell
.\mvnw.cmd clean verify -Pe2e
```

## Evidencia para la entrega

- [x] La suite suma **75 pruebas** con navegador (57 JUnit + 18 E2E).
- [x] Las pruebas no contienen localizadores `By` de la interfaz.
- [x] Cada pÃ¡gina tiene una clase con sus acciones principales.

## Siguiente versiÃ³n

`version/14` incorpora TestNG y DataProvider.
