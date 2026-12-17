# Rama `desarrollo`

Rama principal de integración del trabajo en curso de CodeLab.

## Propósito

- Integrar las mejoras de interfaz, documentación y pruebas antes de llevarlas a `main`.
- Servir de punto de partida para nuevas ramas de trabajo.
- Mantener la paridad de la aplicación con `version/16` y `main` en cada entrega.

## Flujo recomendado

1. Crear una rama de trabajo desde `desarrollo`.
2. Ejecutar `.\mvnw.cmd test` y `.\mvnw.cmd verify -Pe2e` antes de integrar.
3. Integrar en `desarrollo`; cuando esté estable, llevar los cambios a `main` y a `entrega`.

## Comandos

```powershell
.\mvnw.cmd test
.\mvnw.cmd verify -Pe2e
.\mvnw.cmd test -Ptestng
```
