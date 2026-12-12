# VersiÃ³n 11 â€” SincronizaciÃ³n y esperas

**Semana:** 11
**SesiÃ³n:** NÂ° 11
**Rama:** `version/11`
**Nivel:** Avanzado

## Objetivo

Sincronizar la suite con esperas explÃ­citas y condiciones para eliminar esperas fijas y reducir pruebas inestables.

## Contenido del sÃ­labo cubierto

- Esperas implÃ­citas, explÃ­citas y fluidas.
- `WebDriverWait` y `ExpectedConditions`.
- Condiciones personalizadas con lambdas.
- Buenas prÃ¡cticas contra `Thread.sleep`.

## QuÃ© incluye esta rama

- Todo lo de `version/10`.
- `EsperasE2EIT` con 3 pruebas: confirmaciÃ³n de contacto, cambio de estado de una tarea y resultados de bÃºsqueda.

## Comandos

### Suite completa con navegador

```powershell
.\mvnw.cmd clean verify -Pe2e
```

## Evidencia para la entrega

- [x] La suite suma **76 pruebas** con navegador (57 JUnit + 19 E2E).
- [x] Las pruebas esperan condiciones reales y no usan `Thread.sleep`.
- [x] Los mensajes y estados dinÃ¡micos se detectan de forma estable.

## Siguiente versiÃ³n

`version/12` aÃ±ade manejo de excepciones y diagnÃ³stico de fallos.
