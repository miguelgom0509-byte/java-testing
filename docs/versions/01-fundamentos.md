# VersiÃ³n 01 â€” Fundamentos y diseÃ±o de pruebas

**Semana:** 1
**SesiÃ³n:** NÂ° 1
**Rama:** `version/01`
**Nivel:** BÃ¡sico

## Objetivo

Construir la base de la aplicaciÃ³n CodeLab y establecer el lenguaje comÃºn de calidad: tipos de prueba, criterios de aceptaciÃ³n, diseÃ±o de casos y primeras pruebas de arranque.

## Contenido del sÃ­labo cubierto

- IntroducciÃ³n a QA, QC y testing.
- Tipos de prueba y pirÃ¡mide de automatizaciÃ³n.
- Criterios de aceptaciÃ³n y diseÃ±o de casos de prueba.
- Particiones de equivalencia y valores lÃ­mite.
- Pruebas de humo del contexto Spring Boot y del endpoint de ejemplo.

## QuÃ© incluye esta rama

- AplicaciÃ³n CodeLab completa con interfaz profesional, catÃ¡logo, detalle, ruta, acerca, contacto, 404 y gestor de tareas.
- `JavaTestingApplicationTests`: verifica que el contexto de Spring Boot carga.
- `HelloControllerTests`: verifica el endpoint `/api/hello`.
- GuÃ­a de diseÃ±o de casos de prueba y criterios de aceptaciÃ³n.

## Comandos

### Pruebas de arranque

```powershell
.\mvnw.cmd test
```

### AplicaciÃ³n en marcha

```powershell
.\mvnw.cmd spring-boot:run
```

## Evidencia para la entrega

- [x] `.\mvnw.cmd test` termina con `BUILD SUCCESS` y **2 pruebas** en verde.
- [x] La aplicaciÃ³n abre en `http://localhost:8080` con todas las pÃ¡ginas.
- [x] Los criterios de aceptaciÃ³n y los casos de prueba estÃ¡n documentados.

## Siguiente versiÃ³n

`version/02` inicia el diseÃ±o de la suite unitaria sobre el catÃ¡logo.
