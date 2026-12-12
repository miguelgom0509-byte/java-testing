# VersiÃ³n 02 â€” DiseÃ±o de pruebas unitarias

**Semana:** 2
**SesiÃ³n:** NÂ° 2
**Rama:** `version/02`
**Nivel:** BÃ¡sico

## Objetivo

DiseÃ±ar la suite unitaria del catÃ¡logo aplicando particiones de equivalencia, valores lÃ­mite y cobertura de caminos.

## Contenido del sÃ­labo cubierto

- Caja negra y caja blanca.
- Particiones de equivalencia y anÃ¡lisis de valores lÃ­mite.
- Cobertura de sentencias, decisiones y caminos.
- DiseÃ±o de aserciones significativas.

## QuÃ© incluye esta rama

- Todo lo de `version/01`.
- `CursoServiceTest` con 15 pruebas sobre listado, bÃºsqueda, filtros, estadÃ­sticas y coherencia del temario.
- Casos vÃ¡lidos, invÃ¡lidos, lÃ­mites y combinaciones de bÃºsqueda con nivel.

## Comandos

### Suite unitaria

```powershell
.\mvnw.cmd test
```

## Evidencia para la entrega

- [x] ` .\mvnw.cmd test` termina con `BUILD SUCCESS` y **17 pruebas** en verde.
- [x] Cada regla del catÃ¡logo tiene al menos un caso vÃ¡lido y uno invÃ¡lido.
- [x] Las pruebas cubren bÃºsqueda por tÃ­tulo, tecnologÃ­a, instructor y mÃ³dulo.

## Siguiente versiÃ³n

`version/03` completa la suite unitaria con JUnit 5 y Mockito.
