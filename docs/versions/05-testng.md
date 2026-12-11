# Versión 05 — TestNG y DataProvider

**Semana:** 15
**Sesión:** N° 14
**Rama:** `version/05-testng`

## Objetivo

Incorporar **TestNG** y `DataProvider` para ejecutar el mismo caso de prueba con varios conjuntos de datos, manteniendo separadas las suites de JUnit y TestNG.

## Contenido del sílabo cubierto

- Introducción a TestNG y diferencias con JUnit.
- Anotaciones `@BeforeClass`, `@Test` y `@DataProvider`.
- Parametrización de pruebas con filas de datos.
- Ejecución selectiva mediante perfiles de Maven.

## Qué incluye esta rama

- Todo lo de `version/04-pom`.
- Dependencia de TestNG en el perfil `testng`.
- Fuente de pruebas `src/test/testng/java`.
- `CatalogoDataProviderTest` con 13 ejecuciones:
  - 6 filas para recuperar cada curso por slug.
  - 6 filas para búsquedas por texto y nivel.
  - 1 prueba de estadísticas del catálogo.
- `build-helper-maven-plugin` para añadir la fuente de TestNG solo al activar el perfil.

## Comandos

Suite JUnit + integración (57 pruebas):

```powershell
.\mvnw.cmd test
```

Suite TestNG (13 ejecuciones):

```powershell
.\mvnw.cmd test -Ptestng
```

E2E con navegadores visibles:

```powershell
.\mvnw.cmd clean verify -Pe2e
```

## Evidencia para la entrega

- [x] `.\mvnw.cmd test` mantiene las **57 pruebas JUnit** en verde.
- [x] `.\mvnw.cmd test -Ptestng` ejecuta **13 pruebas TestNG** en verde.
- [x] El perfil `testng` no altera la suite JUnit por defecto.
- [x] Las pruebas usan `DataProvider` y no duplican el cuerpo del caso.

## Siguiente versión

`version/06-bd` añade pruebas automatizadas contra una base de datos H2.
