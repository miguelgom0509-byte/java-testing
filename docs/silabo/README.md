# SÃ­labo de Pruebas de Software y versiones del proyecto

Este documento relaciona las **16 semanas de contenido** del sÃ­labo (sesiones NÂ° 1 a NÂ° 16) con las 16 ramas semanales del repositorio. La socializaciÃ³n del sÃ­labo y el ingreso de notas son hitos administrativos y se gestionan fuera de estas 16 semanas.

## Mapa de semanas, sesiones y ramas

| Semana | SesiÃ³n | Tema principal | Rama | Evidencia principal |
|---|---|---|---|---|
| 1 | NÂ° 1 | Fundamentos y diseÃ±o de pruebas | `version/01` | AplicaciÃ³n CodeLab completa con interfaz profesional, catÃ¡logo, detalle, ruta, acerca, contacto, 404 y gestor de tareas. |
| 2 | NÂ° 2 | DiseÃ±o de pruebas unitarias | `version/02` | `CursoServiceTest` con 15 pruebas sobre listado, bÃºsqueda, filtros, estadÃ­sticas y coherencia del temario. |
| 3 | NÂ° 3 | JUnit 5 y Mockito | `version/03` | `TareaServiceTest` con 6 pruebas de creaciÃ³n, validaciÃ³n, cambio de estado y borrado. |
| 4 | NÂ° 4 | Pruebas de integraciÃ³n y Postman | `version/04` | `CatalogoIntegracionTest` con 13 pruebas de pÃ¡ginas, filtros, bÃºsqueda y detalle. |
| 5 | NÂ° 5 | AutomatizaciÃ³n con Newman | `version/05` | Script `postman/run-newman.ps1` con reporte en `target/newman-report.json`. |
| 6 | NÂ° 6 | Pruebas funcionales con Selenium IDE | `version/06` | Proyecto `selenium-ide/codelab.side` con el recorrido de inicio, catÃ¡logo y detalle. |
| 7 | NÂ° 7 | Selenium WebDriver y Cross Browser | `version/07` | Dependencia `selenium-java` y perfil Maven `e2e`. |
| 8 | NÂ° 8 | Elementos y localizadores | `version/08` | `CatalogoE2EIT` con 5 pruebas: navegaciÃ³n, filtros, bÃºsqueda, temario, ruta, acerca y contacto. |
| 9 | NÂ° 9 | Interacciones con elementos web | `version/09` | `TareasE2EIT` con 2 pruebas: flujo completo del gestor y error de tÃ­tulo vacÃ­o. |
| 10 | NÂ° 10 | Localizadores avanzados | `version/10` | `NavegacionE2EIT` con 3 pruebas: pie de pÃ¡gina, menÃº mÃ³vil y secciÃ³n activa. |
| 11 | NÂ° 11 | SincronizaciÃ³n y esperas | `version/11` | `EsperasE2EIT` con 3 pruebas: confirmaciÃ³n de contacto, cambio de estado de una tarea y resultados de bÃºsqueda. |
| 12 | NÂ° 12 | Manejo de excepciones y diagnÃ³stico | `version/12` | `ErroresE2EIT` con 3 pruebas: errores de contacto, pÃ¡gina 404 y tÃ­tulo vacÃ­o. |
| 13 | NÂ° 13 | Page Object Model | `version/13` | Paquete `e2e/pages/` con `PaginaBase`, `InicioPage`, `CatalogoPage`, `CursoDetallePage`, `ContactoPage`, `RutaPage`, `AcercaPage`, `Pagina404Page` y `TareasPage`. |
| 14 | NÂ° 14 | TestNG y DataProvider | `version/14` | Dependencia TestNG y perfil Maven `testng`. |
| 15 | NÂ° 15 | Pruebas con base de datos | `version/15` | Dependencias de prueba `spring-jdbc` y `h2`. |
| 16 | NÂ° 16 | Proyecto final | `version/16` | `ProyectoFinalE2EIT`: un estudiante busca un curso, abre su temario, envÃ­a una solicitud de contacto y usa el gestor de tareas. |

## Hitos administrativos

- **SocializaciÃ³n del sÃ­labo:** presentaciÃ³n de la unidad, lineamientos y acta de socializaciÃ³n.
- **Ingreso de notas:** registro final en el Sistema Registra.

## CÃ³mo recorrer las versiones

```powershell
git branch -a
git checkout version/01
.\mvnw.cmd test
```

Cada rama tiene su propio `docs/versions/XX-*.md` con el alcance, los comandos y la lista de verificaciÃ³n. Las ramas son acumulativas: `version/16` contiene todo el proyecto y `main` integra la entrega final.

## Criterios de entrega

- La aplicaciÃ³n compila con Java 21 y Maven Wrapper.
- Las pruebas de la versiÃ³n pasan con el comando indicado en su documento.
- La rama conserva solo las pruebas y dependencias de su alcance.
- `main` integra la versiÃ³n final con la interfaz profesional y todas las pruebas.
