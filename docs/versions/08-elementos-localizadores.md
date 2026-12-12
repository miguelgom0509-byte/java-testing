# VersiÃ³n 08 â€” Elementos y localizadores

**Semana:** 8
**SesiÃ³n:** NÂ° 8
**Rama:** `version/08`
**Nivel:** Intermedio

## Objetivo

Localizar y manipular los elementos del catÃ¡logo con id, name, CSS, XPath y linkText, verificando contenido y navegaciÃ³n.

## Contenido del sÃ­labo cubierto

- DOM y estrategias de localizaciÃ³n.
- Localizadores por id, name, className, CSS y XPath.
- Lectura de texto, atributos y listas de elementos.
- BÃºsqueda combinada y detalle de curso.

## QuÃ© incluye esta rama

- Todo lo de `version/07`.
- `CatalogoE2EIT` con 5 pruebas: navegaciÃ³n, filtros, bÃºsqueda, temario, ruta, acerca y contacto.

## Comandos

### Suite completa con navegador

```powershell
.\mvnw.cmd clean verify -Pe2e
```

## Evidencia para la entrega

- [x] La suite suma **68 pruebas** con navegador (57 JUnit + 11 E2E).
- [x] Las pruebas usan al menos cinco estrategias de localizaciÃ³n.
- [x] El catÃ¡logo, el detalle y el contacto funcionan en Chrome.

## Siguiente versiÃ³n

`version/09` automatiza interacciones completas sobre el gestor de tareas.
