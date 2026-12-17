# Versión 04 — Pruebas de integración y Postman

**Semana:** 4
**Sesión:** N° 4
**Rama:** `version/04`
**Nivel:** Intermedio

## Objetivo

Validar la integración entre controladores, servicios y vistas con pruebas HTTP y una colección de Postman ejecutable.

## Contenido del sílabo cubierto

- Pruebas de integración y frontend.
- Peticiones GET y POST, códigos de estado y redirecciones.
- Diseño de una colección de Postman.
- Variables, scripts de prueba y aserciones.

## Qué incluye esta rama

- Todo lo de `version/03`.
- `CatalogoIntegracionTest` con 13 pruebas de páginas, filtros, búsqueda y detalle.
- `ContactoIntegracionTest` con 6 pruebas de formulario, validación y normalización.
- `TareaIntegracionTest` con 5 pruebas de creación, estado y borrado.
- Colección `postman/CodeLab.postman_collection.json` con 8 peticiones.
- HTML semántico y SEO base: `aria-current` en las migas, foco directo al contenido, metadatos de autor y Twitter, JSON-LD de organización y sitio, tarjetas enlazadas por su título y regiones de estado anunciadas con `aria-live`.

## Comandos

### Suite JUnit de unidad e integración

```powershell
.\mvnw.cmd test
```

### Aplicación para ejecutar Postman

```powershell
.\mvnw.cmd spring-boot:run
```

## Evidencia para la entrega

- [x] ` .\mvnw.cmd test` termina con `BUILD SUCCESS` y **57 pruebas** en verde.
- [x] La colección de Postman se importa y ejecuta sin errores.
- [x] Las pruebas cubren respuestas válidas, búsqueda, filtros y validaciones de error.

## Siguiente versión

`version/05` automatiza la colección con Newman y publica un reporte JSON.
