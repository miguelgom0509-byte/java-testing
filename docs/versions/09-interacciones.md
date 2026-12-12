# VersiÃ³n 09 â€” Interacciones con elementos web

**Semana:** 9
**SesiÃ³n:** NÂ° 9
**Rama:** `version/09`
**Nivel:** Intermedio

## Objetivo

Automatizar interacciones completas: escribir, hacer clic, enviar formularios, leer estados y encadenar acciones sobre la interfaz.

## Contenido del sÃ­labo cubierto

- `sendKeys`, `clear`, `click` y `submit`.
- Formularios y validaciÃ³n en el navegador.
- Estados dinÃ¡micos y atributos `class`.
- Flujos completos de crear, completar y eliminar.

## QuÃ© incluye esta rama

- Todo lo de `version/08`.
- `TareasE2EIT` con 2 pruebas: flujo completo del gestor y error de tÃ­tulo vacÃ­o.

## Comandos

### Suite completa con navegador

```powershell
.\mvnw.cmd clean verify -Pe2e
```

## Evidencia para la entrega

- [x] La suite suma **70 pruebas** con navegador (57 JUnit + 13 E2E).
- [x] El flujo crea, completa y elimina una tarea.
- [x] La validaciÃ³n de tÃ­tulo vacÃ­o muestra el mensaje esperado.

## Siguiente versiÃ³n

`version/10` resuelve localizadores avanzados en el pie, el menÃº y la navegaciÃ³n activa.
