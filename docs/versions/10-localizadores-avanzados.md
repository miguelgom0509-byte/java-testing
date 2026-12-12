# VersiÃ³n 10 â€” Localizadores avanzados

**Semana:** 10
**SesiÃ³n:** NÂ° 10
**Rama:** `version/10`
**Nivel:** Intermedio

## Objetivo

Resolver localizadores avanzados para el pie de pÃ¡gina, el menÃº responsive y el estado activo de la navegaciÃ³n.

## Contenido del sÃ­labo cubierto

- XPath con predicados y `normalize-space`.
- Selectores CSS y `linkText`.
- Elementos dentro de un contenedor.
- Estados activos y menÃº responsive.

## QuÃ© incluye esta rama

- Todo lo de `version/09`.
- `NavegacionE2EIT` con 3 pruebas: pie de pÃ¡gina, menÃº mÃ³vil y secciÃ³n activa.

## Comandos

### Suite completa con navegador

```powershell
.\mvnw.cmd clean verify -Pe2e
```

## Evidencia para la entrega

- [x] La suite suma **73 pruebas** con navegador (57 JUnit + 16 E2E).
- [x] Los enlaces del pie y del menÃº se localizan sin depender del orden.
- [x] La secciÃ³n activa se valida en cursos, ruta y acerca.

## Siguiente versiÃ³n

`version/11` incorpora sincronizaciÃ³n y esperas explÃ­citas.
