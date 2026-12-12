# Selenium IDE â€” sesiÃ³n NÂ° 6

Este proyecto de Selenium IDE reproduce un recorrido funcional bÃ¡sico sobre CodeLab. Es el punto de partida de las pruebas E2E que se programan con WebDriver a partir de la semana 7.

## CÃ³mo usarlo

1. Instala la extensiÃ³n **Selenium IDE** en Chrome o Firefox.
2. Abre Selenium IDE y elige **Open an existing project**.
3. Selecciona `selenium-ide/codelab.side`.
4. Arranca la aplicaciÃ³n:

```powershell
.\mvnw.cmd spring-boot:run
```

5. Ejecuta la suite **CodeLab Â· SesiÃ³n NÂ° 6**.

## QuÃ© valida

- La pÃ¡gina de inicio carga y muestra su tÃ­tulo.
- El enlace **Cursos** abre el catÃ¡logo.
- El catÃ¡logo contiene tarjetas de cursos.
- El enlace **Java desde cero** abre el detalle del curso.

## RelaciÃ³n con el sÃ­labo

- Semana 6 Â· SesiÃ³n NÂ° 6: introducciÃ³n a las pruebas funcionales, Selenium IDE y creaciÃ³n de scripts.
- La misma lÃ³gica se implementa con Selenium WebDriver a partir de `version/07`.
