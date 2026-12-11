# Versión 07 — Proyecto final

**Semanas:** 17 y 18
**Sesiones:** N° 16 y cierre
**Rama:** `version/07-proyecto-final`
**Integración final:** `main`

## Objetivo

Cerrar el proyecto con todas las suites integradas, una prueba de aceptación del recorrido completo y la documentación de entrega.

## Contenido del sílabo cubierto

- Integración de las pruebas unitarias, de integración, de base de datos y E2E.
- Prueba de aceptación del flujo de un estudiante.
- Organización del repositorio por versiones.
- Checklist de entrega y evidencias.

## Qué incluye esta rama

- Todo lo de `version/06-bd`.
- `ProyectoFinalE2EIT`: un estudiante busca un curso, abre su temario, envía una solicitud de contacto y usa el gestor de tareas.
- Documentación final del proyecto y mapa de ramas.

## Suite completa

| Suite | Pruebas |
|---|---|
| JUnit + integración + base de datos | 63 |
| E2E con Selenium (Chrome, Edge y Firefox) | 19 |
| **Total con navegador** | **82** |
| TestNG con DataProvider | 13 |
| **Total general** | **95** |

## Comandos

```powershell
# JUnit + integración + base de datos (63)
.\mvnw.cmd test

# TestNG + DataProvider (13)
.\mvnw.cmd test -Ptestng

# Suite completa con navegadores visibles (63 + 19 = 82)
.\mvnw.cmd clean verify -Pe2e

# Modo headless para integración continua
.\mvnw.cmd clean verify -Pe2e -Dheadless.e2e=true

# Forzar un navegador en las suites de navegación
.\mvnw.cmd verify -Pe2e -Dnavegador.e2e=edge
```

## Evidencia para la entrega

- [x] `.\mvnw.cmd test` termina con **63 pruebas** en verde.
- [x] `.\mvnw.cmd test -Ptestng` termina con **13 pruebas** en verde.
- [x] `.\mvnw.cmd clean verify -Pe2e` termina con **82 pruebas** en verde.
- [x] Chrome, Edge y Firefox ejecutan las pruebas cross browser.
- [x] La prueba de aceptación recorre búsqueda, detalle, contacto y tareas.
- [x] La documentación incluye el mapa de las 18 semanas y las ramas.

## Cierre

La rama `main` integra esta versión como entrega final. Las ramas `version/01-fundamentos` a `version/07-proyecto-final` permiten revisar la evolución del proyecto sesión por sesión.
