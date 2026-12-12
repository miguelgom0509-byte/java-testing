# VersiÃ³n 16 â€” Proyecto final

**Semana:** 16
**SesiÃ³n:** NÂ° 16
**Rama:** `version/16`
**Nivel:** Final

## Objetivo

Cerrar el proyecto con todas las suites integradas, una prueba de aceptaciÃ³n del recorrido completo y la documentaciÃ³n de entrega.

## Contenido del sÃ­labo cubierto

- IntegraciÃ³n de pruebas unitarias, de integraciÃ³n, de base de datos y E2E.
- Prueba de aceptaciÃ³n del flujo de un estudiante.
- OrganizaciÃ³n del repositorio por versiones.
- Checklist de entrega y evidencias.

## QuÃ© incluye esta rama

- Todo lo de `version/15`.
- `ProyectoFinalE2EIT`: un estudiante busca un curso, abre su temario, envÃ­a una solicitud de contacto y usa el gestor de tareas.
- DocumentaciÃ³n final con el mapa de las 16 semanas y las 16 ramas.

## Comandos

### JUnit + integraciÃ³n + base de datos

```powershell
.\mvnw.cmd test
```

### TestNG + DataProvider

```powershell
.\mvnw.cmd test -Ptestng
```

### Suite completa con navegadores visibles

```powershell
.\mvnw.cmd clean verify -Pe2e
```

### Modo headless para CI

```powershell
.\mvnw.cmd clean verify -Pe2e -Dheadless.e2e=true
```

## Evidencia para la entrega

- [x] ` .\mvnw.cmd test` termina con **63 pruebas** en verde.
- [x] ` .\mvnw.cmd test -Ptestng` termina con **13 pruebas** en verde.
- [x] ` .\mvnw.cmd clean verify -Pe2e` termina con **82 pruebas** en verde.
- [x] Chrome, Edge y Firefox ejecutan las pruebas cross browser.
- [x] La prueba de aceptaciÃ³n recorre bÃºsqueda, detalle, contacto y tareas.
- [x] La documentaciÃ³n incluye el mapa de las 16 semanas y las 16 ramas.

## Siguiente versiÃ³n

La rama `main` integra esta versiÃ³n como entrega final.
