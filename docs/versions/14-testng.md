# VersiÃ³n 14 â€” TestNG y DataProvider

**Semana:** 14
**SesiÃ³n:** NÂ° 14
**Rama:** `version/14`
**Nivel:** Avanzado

## Objetivo

Incorporar TestNG y `DataProvider` para ejecutar el mismo caso con varios conjuntos de datos, manteniendo separadas las suites de JUnit y TestNG.

## Contenido del sÃ­labo cubierto

- IntroducciÃ³n a TestNG y diferencias con JUnit.
- Anotaciones `@BeforeClass` y `@Test`.
- ParametrizaciÃ³n con `@DataProvider`.
- Perfiles de Maven y ejecuciÃ³n selectiva.

## QuÃ© incluye esta rama

- Todo lo de `version/13`.
- Dependencia TestNG y perfil Maven `testng`.
- Fuente `src/test/testng/java` aÃ±adida solo con el perfil.
- `CatalogoDataProviderTest` con 13 ejecuciones: 6 slugs, 6 bÃºsquedas y 1 prueba de estadÃ­sticas.

## Comandos

### Suite JUnit + E2E

```powershell
.\mvnw.cmd clean verify -Pe2e
```

### Suite TestNG

```powershell
.\mvnw.cmd test -Ptestng
```

## Evidencia para la entrega

- [x] ` .\mvnw.cmd test -Ptestng` ejecuta **13 pruebas TestNG** en verde.
- [x] El perfil `testng` no altera la suite JUnit por defecto.
- [x] Las pruebas usan `DataProvider` y no duplican el cuerpo del caso.
- [x] La suite con navegador se mantiene en **75 pruebas**.

## Siguiente versiÃ³n

`version/15` aÃ±ade pruebas automatizadas con base de datos H2.
