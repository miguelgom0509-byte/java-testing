# Versión 02 — Diseño de pruebas unitarias

**Semana:** 2
**Sesión:** N° 2
**Rama:** `version/02`
**Nivel:** Básico

## Objetivo

Diseñar la suite unitaria del catálogo aplicando particiones de equivalencia, valores límite y cobertura de caminos.

## Contenido del sílabo cubierto

- Caja negra y caja blanca.
- Particiones de equivalencia y análisis de valores límite.
- Cobertura de sentencias, decisiones y caminos.
- Diseño de aserciones significativas.

## Qué incluye esta rama

- Todo lo de `version/01`.
- `CursoServiceTest` con 15 pruebas sobre listado, búsqueda, filtros, estadísticas y coherencia del temario.
- Casos válidos, inválidos, límites y combinaciones de búsqueda con nivel.
- HTML con metadatos Open Graph y Twitter, búsqueda con teclado optimizado, tarjetas enlazadas por su título y región de resultados anunciada con `aria-live`.

## Comandos

### Suite unitaria

```powershell
.\mvnw.cmd test
```

## Evidencia para la entrega

- [x] ` .\mvnw.cmd test` termina con `BUILD SUCCESS` y **17 pruebas** en verde.
- [x] Cada regla del catálogo tiene al menos un caso válido y uno inválido.
- [x] Las pruebas cubren búsqueda por título, tecnología, instructor y módulo.

## Siguiente versión

`version/03` completa la suite unitaria con JUnit 5 y Mockito.
