# Selenium IDE — sesión N° 6

Este proyecto de Selenium IDE reproduce un recorrido funcional básico sobre CodeLab.

## Cómo usarlo

1. Instala la extensión **Selenium IDE** en Chrome o Firefox.
2. Abre Selenium IDE y elige **Open an existing project**.
3. Selecciona `selenium-ide/codelab.side`.
4. Arranca la aplicación:

```powershell
.\mvnw.cmd spring-boot:run
```

5. Ejecuta la suite **CodeLab · Sesión N° 6**.

## Qué valida

- La página de inicio carga y muestra su título.
- El enlace **Cursos** abre el catálogo.
- El catálogo contiene tarjetas de cursos.
- El enlace **Java desde cero** abre el detalle del curso.

## Relación con el sílabo

- Semana 7 · Sesión N° 6: introducción a las pruebas funcionales, Selenium IDE y creación de scripts.
- La misma lógica se implementa con Selenium WebDriver en la suite `e2e` de esta rama.
