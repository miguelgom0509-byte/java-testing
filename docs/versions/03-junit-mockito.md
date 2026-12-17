# Versión 03 — JUnit 5 y Mockito

**Semana:** 3
**Sesión:** N° 3
**Rama:** `version/03`
**Nivel:** Básico

## Objetivo

Completar la suite unitaria con JUnit 5 y Mockito, aislando dependencias y cubriendo validaciones, estados y excepciones.

## Contenido del sílabo cubierto

- Anotaciones `@Test`, `@BeforeEach` y ciclo de vida.
- Patrón Arrange-Act-Assert.
- Aserciones de JUnit 5 y AssertJ.
- Mockito: mocks, stubs y verificación de interacciones.
- Pruebas de excepciones y límites.

## Qué incluye esta rama

- Todo lo de `version/02`.
- `TareaServiceTest` con 6 pruebas de creación, validación, cambio de estado y borrado.
- `ContactoServiceTest` con 10 pruebas de validación, normalización e identificadores.
- HTML accesible para formularios y tareas: ayudas asociadas con `aria-describedby`, botones con nombre contextual (`aria-label`), regiones de estado vivas, datos estructurados JSON-LD y navegación del pie como `nav` etiquetado.

## Comandos

### Suite unitaria completa

```powershell
.\mvnw.cmd test
```

## Evidencia para la entrega

- [x] ` .\mvnw.cmd test` termina con `BUILD SUCCESS` y **33 pruebas** en verde.
- [x] Las pruebas unitarias no levantan el contexto web.
- [x] Se validan entradas vacías, longitudes máximas y correos inválidos.

## Siguiente versión

`version/04` añade las pruebas de integración y la colección de Postman.
