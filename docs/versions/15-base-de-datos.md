# VersiÃ³n 15 â€” Pruebas con base de datos

**Semana:** 15
**SesiÃ³n:** NÂ° 15
**Rama:** `version/15`
**Nivel:** Avanzado

## Objetivo

Automatizar pruebas contra una base de datos relacional con H2 en memoria, `JdbcTemplate` y SQL real: esquema, CRUD, restricciones y consultas.

## Contenido del sÃ­labo cubierto

- PreparaciÃ³n de una base de datos de prueba aislada.
- Esquema, carga de datos y limpieza.
- InserciÃ³n, consulta, actualizaciÃ³n y borrado.
- Restricciones de integridad y consultas con filtros.

## QuÃ© incluye esta rama

- Todo lo de `version/14`.
- Dependencias de prueba `spring-jdbc` y `h2`.
- `BaseDatosTest` con 6 pruebas: CRUD, restricciÃ³n `NOT NULL`, conteo y consulta filtrada.
- Base H2 en memoria `jdbc:h2:mem:codelab_bd`, recreada antes de cada prueba.

## Comandos

### Suite JUnit + integraciÃ³n + BD

```powershell
.\mvnw.cmd test
```

### Suite TestNG

```powershell
.\mvnw.cmd test -Ptestng
```

### Suite completa con navegador

```powershell
.\mvnw.cmd clean verify -Pe2e
```

## Evidencia para la entrega

- [x] ` .\mvnw.cmd test` ejecuta **63 pruebas** en verde, incluidas las 6 de base de datos.
- [x] El esquema se crea y se destruye de forma aislada en cada prueba.
- [x] Se validan restricciones de integridad y consultas con filtros.
- [x] La suite con navegador suma **81 pruebas** (63 JUnit + 18 E2E).

## Siguiente versiÃ³n

`version/16` integra la prueba de aceptaciÃ³n y la documentaciÃ³n final.
