# Pruebas de integraciÃ³n con Postman y Newman â€” semana 5

Esta carpeta contiene la colecciÃ³n de integraciÃ³n creada en la semana 4 y su automatizaciÃ³n con Newman en la semana 5.

## Requisitos

- AplicaciÃ³n en marcha en `http://localhost:8080`.
- Postman para ejecutar la colecciÃ³n de forma interactiva.
- Node.js y Newman para la ejecuciÃ³n automatizada:

```powershell
npm install -g newman
```

## Ejecutar con Postman

1. Importa `CodeLab.postman_collection.json`.
2. Verifica la variable `baseUrl`.
3. Ejecuta la colecciÃ³n completa con **Run collection**.

## Ejecutar con Newman

Con la aplicaciÃ³n en marcha:

```powershell
.\postman\run-newman.ps1
```

O directamente:

```powershell
newman run postman\CodeLab.postman_collection.json --reporters "cli,json" --reporter-json-export target\newman-report.json
```

## Cobertura

- Inicio y marca CodeLab.
- CatÃ¡logo completo y filtro por nivel.
- Detalle de un curso y temario.
- Contacto vÃ¡lido con mensaje de confirmaciÃ³n.
- Contacto invÃ¡lido con error de validaciÃ³n.
