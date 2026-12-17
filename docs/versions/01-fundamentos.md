# Versión 01 — Fundamentos y diseño de pruebas

**Semana:** 1
**Sesión:** N° 1
**Rama:** `version/01`
**Nivel:** Básico

## Objetivo

Construir la base de la aplicación CodeLab y establecer el lenguaje común de calidad: tipos de prueba, criterios de aceptación, diseño de casos y primeras pruebas de arranque.

## Contenido del sílabo cubierto

- Introducción a QA, QC y testing.
- Tipos de prueba y pirámide de automatización.
- Criterios de aceptación y diseño de casos de prueba.
- Particiones de equivalencia y valores límite.
- Pruebas de humo del contexto Spring Boot y del endpoint de ejemplo.

## Qué incluye esta rama

- Aplicación CodeLab completa con interfaz profesional, catálogo, detalle, ruta, acerca, contacto, 404 y gestor de tareas.
- `JavaTestingApplicationTests`: verifica que el contexto de Spring Boot carga.
- `HelloControllerTests`: verifica el endpoint `/api/hello`.
- Guía de diseño de casos de prueba y criterios de aceptación.
- HTML semántico base: `aria-current` en la navegación, secciones etiquetadas con `aria-labelledby`, foco directo al contenido y metadatos de autor y esquema de color.

## Comandos

### Pruebas de arranque

```powershell
.\mvnw.cmd test
```

### Aplicación en marcha

```powershell
.\mvnw.cmd spring-boot:run
```

## Evidencia para la entrega

- [x] `.\mvnw.cmd test` termina con `BUILD SUCCESS` y **2 pruebas** en verde.
- [x] La aplicación abre en `http://localhost:8080` con todas las páginas.
- [x] Los criterios de aceptación y los casos de prueba están documentados.

## Siguiente versión

`version/02` inicia el diseño de la suite unitaria sobre el catálogo.
