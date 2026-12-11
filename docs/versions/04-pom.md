# Versión 04 — Patrón Page Object Model

**Semana:** 13
**Sesión:** N° 13
**Rama:** `version/04-pom`

## Objetivo

Reorganizar la suite E2E con el patrón **Page Object Model (POM)**: cada página de la aplicación tiene una clase que encapsula sus localizadores y acciones, y las pruebas expresan intención de negocio sin repetir detalles del DOM.

## Contenido del sílabo cubierto

- Separación entre pruebas y páginas.
- Encapsulación de localizadores y acciones.
- Reutilización de esperas explícitas y clics con JavaScript.
- Mantenimiento de la suite cuando cambia la interfaz.

## Qué incluye esta rama

- Todo lo de `version/03-selenium`.
- Paquete `src/test/java/com/example/javatesting/e2e/pages/`:
  - `PaginaBase`: navegador, esperas, clics, menú, pie y navegación activa.
  - `InicioPage`: inicio y búsqueda global.
  - `CatalogoPage`: búsqueda, filtros, limpiar filtros y apertura de cursos.
  - `CursoDetallePage`: temario desplegable, módulos y compartir.
  - `ContactoPage`, `RutaPage`, `AcercaPage`, `Pagina404Page` y `TareasPage`.
- Las 18 pruebas E2E reescritas para usar los Page Objects, incluidas las de Chrome, Edge y Firefox.

## Comandos

Suite completa con navegadores visibles:

```powershell
.\mvnw.cmd clean verify -Pe2e
```

Modo headless:

```powershell
.\mvnw.cmd clean verify -Pe2e -Dheadless.e2e=true
```

## Evidencia para la entrega

- [x] `.\mvnw.cmd clean verify -Pe2e` termina con `BUILD SUCCESS` y **75 pruebas** en verde.
- [x] Las pruebas no contienen localizadores `By` de la interfaz; viven en los Page Objects.
- [x] Cada página tiene una clase con sus acciones principales.
- [x] Chrome, Edge y Firefox ejecutan las pruebas de cross browser.

## Siguiente versión

`version/05-testng` incorpora TestNG y `DataProvider` para la parametrización de datos.
