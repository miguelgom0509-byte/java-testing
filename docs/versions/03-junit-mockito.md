# VersiÃ³n 03 â€” JUnit 5 y Mockito

**Semana:** 3
**SesiÃ³n:** NÂ° 3
**Rama:** `version/03`
**Nivel:** BÃ¡sico

## Objetivo

Completar la suite unitaria con JUnit 5 y Mockito, aislando dependencias y cubriendo validaciones, estados y excepciones.

## Contenido del sÃ­labo cubierto

- Anotaciones `@Test`, `@BeforeEach` y ciclo de vida.
- PatrÃ³n Arrange-Act-Assert.
- Aserciones de JUnit 5 y AssertJ.
- Mockito: mocks, stubs y verificaciÃ³n de interacciones.
- Pruebas de excepciones y lÃ­mites.

## QuÃ© incluye esta rama

- Todo lo de `version/02`.
- `TareaServiceTest` con 6 pruebas de creaciÃ³n, validaciÃ³n, cambio de estado y borrado.
- `ContactoServiceTest` con 10 pruebas de validaciÃ³n, normalizaciÃ³n e identificadores.

## Comandos

### Suite unitaria completa

```powershell
.\mvnw.cmd test
```

## Evidencia para la entrega

- [x] ` .\mvnw.cmd test` termina con `BUILD SUCCESS` y **33 pruebas** en verde.
- [x] Las pruebas unitarias no levantan el contexto web.
- [x] Se validan entradas vacÃ­as, longitudes mÃ¡ximas y correos invÃ¡lidos.

## Siguiente versiÃ³n

`version/04` aÃ±ade las pruebas de integraciÃ³n y la colecciÃ³n de Postman.
