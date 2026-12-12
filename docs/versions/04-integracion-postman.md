# VersiÃ³n 04 â€” Pruebas de integraciÃ³n y Postman

**Semana:** 4
**SesiÃ³n:** NÂ° 4
**Rama:** `version/04`
**Nivel:** Intermedio

## Objetivo

Validar la integraciÃ³n entre controladores, servicios y vistas con pruebas HTTP y una colecciÃ³n de Postman ejecutable.

## Contenido del sÃ­labo cubierto

- Pruebas de integraciÃ³n y frontend.
- Peticiones GET y POST, cÃ³digos de estado y redirecciones.
- DiseÃ±o de una colecciÃ³n de Postman.
- Variables, scripts de prueba y aserciones.

## QuÃ© incluye esta rama

- Todo lo de `version/03`.
- `CatalogoIntegracionTest` con 13 pruebas de pÃ¡ginas, filtros, bÃºsqueda y detalle.
- `ContactoIntegracionTest` con 6 pruebas de formulario, validaciÃ³n y normalizaciÃ³n.
- `TareaIntegracionTest` con 5 pruebas de creaciÃ³n, estado y borrado.
- ColecciÃ³n `postman/CodeLab.postman_collection.json` con 8 peticiones.

## Comandos

### Suite JUnit de unidad e integraciÃ³n

```powershell
.\mvnw.cmd test
```

### AplicaciÃ³n para ejecutar Postman

```powershell
.\mvnw.cmd spring-boot:run
```

## Evidencia para la entrega

- [x] ` .\mvnw.cmd test` termina con `BUILD SUCCESS` y **57 pruebas** en verde.
- [x] La colecciÃ³n de Postman se importa y ejecuta sin errores.
- [x] Las pruebas cubren respuestas vÃ¡lidas, bÃºsqueda, filtros y validaciones de error.

## Siguiente versiÃ³n

`version/05` automatiza la colecciÃ³n con Newman y publica un reporte JSON.
