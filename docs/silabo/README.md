# Sílabo de Pruebas de Software y versiones del proyecto

Este documento relaciona las **16 semanas de contenido** del sílabo (sesiones N° 1 a N° 16) con las ramas y versiones del repositorio. La socialización del sílabo y el ingreso de notas son hitos administrativos y se gestionan fuera de estas 16 semanas.

## Mapa de semanas, sesiones y ramas

| Semana | Sesión | Tema principal | Rama / versión | Evidencia en el repositorio |
|---|---|---|---|---|
| 1 | N° 1 | Fundamentos y diseño de pruebas automatizadas | `version/01-fundamentos` | Casos de prueba y criterios de aceptación |
| 2 | N° 2 | Diseño de pruebas unitarias (caja blanca y cobertura) | `version/01-fundamentos` | Pruebas de `CursoService`, `TareaService` y `ContactoService` |
| 3 | N° 3 | Desarrollo de pruebas unitarias con JUnit | `version/01-fundamentos` | `src/test/java/**/*ServiceTest.java` |
| 4 | N° 4 | Diseño de pruebas de integración y Postman | `version/02-integracion` | `src/test/java/**/*IntegracionTest.java`, `postman/` |
| 5 | N° 5 | Automatización de integración con Newman | `version/02-integracion` | `postman/run-newman.ps1` |
| 6 | N° 6 | Pruebas funcionales y Selenium IDE | `version/03-selenium` | `docs/versions/03-selenium.md` |
| 7 | N° 7 | Selenium WebDriver y Cross Browser | `version/03-selenium` | `DriverFactory`, `CrossBrowserE2EIT` |
| 8 | N° 8 | Manejo de elementos y localizadores | `version/03-selenium` | `CatalogoE2EIT` |
| 9 | N° 9 | Interacciones con elementos web | `version/03-selenium` | `NavegacionE2EIT`, `TareasE2EIT` |
| 10 | N° 10 | Localizadores avanzados y Select | `version/03-selenium` | XPath, CSS y localizadores relativos en la suite E2E |
| 11 | N° 11 | Sincronización y esperas | `version/03-selenium` | `WebDriverWait` y `ExpectedConditions` |
| 12 | N° 12 | Manejo de excepciones | `version/03-selenium` | Diagnóstico con captura y HTML en `E2EBase` |
| 13 | N° 13 | Patrón Page Object Model | `version/04-pom` | `src/test/java/**/e2e/pages/` |
| 14 | N° 14 | TestNG y DataProvider | `version/05-testng` | `src/test/testng/java/` y perfil Maven `testng` |
| 15 | N° 15 | Pruebas automatizadas con base de datos | `version/06-bd` | `BaseDatosTest` con H2 |
| 16 | N° 16 | Proyecto final | `version/07-proyecto-final` y `main` | Suite completa y aplicación integrada |

## Hitos administrativos

- **Socialización del sílabo:** presentación de la unidad, lineamientos y acta de socialización.
- **Ingreso de notas:** registro final en el Sistema Registra.

## Cómo recorrer las versiones

```powershell
git branch -a
git checkout version/01-fundamentos
.\mvnw.cmd test
```

Cada rama tiene su propio `docs/versions/XX-*.md` con el alcance, los comandos y la lista de verificación.

## Criterios de entrega

- La aplicación compila con Java 21 y Maven Wrapper.
- Las pruebas de la versión pasan con el comando indicado en su documento.
- La rama conserva solo las pruebas y dependencias de su alcance.
- `main` integra la versión final con la interfaz profesional y todas las pruebas.
