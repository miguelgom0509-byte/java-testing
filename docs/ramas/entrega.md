# Rama `entrega`

Rama principal estable para presentar y entregar el proyecto CodeLab.

## Propósito

- Conservar la versión final verificada de la aplicación (interfaz completa, pruebas y documentación).
- Servir como referencia de entrega frente a `main` y `desarrollo`.
- Reflejar la paridad con `version/16` y `main`.

## Contenido de la entrega

- Aplicación Spring Boot con catálogo, detalle de curso, ruta, contacto y gestor de tareas.
- Suite JUnit + integración + base de datos, suite TestNG con DataProvider y E2E con Selenium en Chrome, Edge y Firefox.
- Documentación de las 16 semanas en `docs/versions/` y el sílabo en `docs/silabo/README.md`.

## Verificación de entrega

```powershell
.\mvnw.cmd test
.\mvnw.cmd test -Ptestng
.\mvnw.cmd verify -Pe2e -Dheadless.e2e=true
```

## Ramas principales

| Rama | Rol |
|---|---|
| `main` | Entrega final integrada |
| `interface` | Referencia visual base |
| `desarrollo` | Integración del trabajo en curso |
| `entrega` | Versión estable para presentar |
