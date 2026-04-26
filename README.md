# Liverpool QA Automation Exam - Selenium Java

Framework de automatización creado para resolver el examen técnico QA Automation de Liverpool.

## Contexto del examen
El flujo solicitado consiste en automatizar pruebas sobre:

`https://www.liverpool.com.mx/tienda/home`

Con sesión iniciada, se debe certificar:

1. Navegación/búsqueda de productos:
   - Zapatos de hombre
     - Botas
     - Mocasines
   - Perfumes
   - Electrónicos
     - Computadora Lenovo
     - Pantalla Sony
     - Xbox
2. Agregar productos a la bolsita.
3. Ir a comprar ahora.

> Nota QA Lead: el examen pide sesión iniciada, pero no proporciona credenciales. El framework deja validado el flujo hasta inicio de checkout/login. En un ambiente real se debe agregar un `LoginPage` con usuario de prueba.

## Stack técnico

- Java 11
- Selenium WebDriver 4
- TestNG
- Maven
- WebDriverManager
- Page Object Model

## Estructura del proyecto

```text
liverpool-qa-automation/
├── pom.xml
├── testng.xml
├── README.md
├── docs/
│   └── TEST_STRATEGY.md
├── src/main/java/com/liverpool/
│   ├── base/
│   │   ├── BaseTest.java
│   │   └── DriverFactory.java
│   ├── pages/
│   │   ├── BasePage.java
│   │   ├── HomePage.java
│   │   ├── SearchResultsPage.java
│   │   ├── ProductDetailPage.java
│   │   ├── BagPage.java
│   │   └── CheckoutPage.java
│   └── utils/
│       ├── ConfigReader.java
│       └── ScreenshotUtil.java
└── src/test/java/com/liverpool/tests/
    ├── LiverpoolShoppingFlowTest.java
    └── LiverpoolNegativeAndEdgeCasesTest.java
```

## Cómo ejecutar

### 1. Clonar el repositorio

```bash
git clone <url-del-repositorio>
cd liverpool-qa-automation
```

### 2. Ejecutar pruebas en Chrome

```bash
mvn clean test
```

### 3. Ejecutar en modo headless

```bash
mvn clean test -Dheadless=true
```

### 4. Cambiar navegador

```bash
mvn clean test -Dbrowser=edge
mvn clean test -Dbrowser=firefox
```

### 5. Cambiar URL base

```bash
mvn clean test -DbaseUrl=https://www.liverpool.com.mx/tienda/home
```

## Casos automatizados

### Casos funcionales

| ID | Caso | Resultado esperado |
|---|---|---|
| TC-001 | Buscar botas hombre y agregar a bolsa | Producto agregado correctamente |
| TC-002 | Buscar mocasines hombre y agregar a bolsa | Producto agregado correctamente |
| TC-003 | Buscar perfumes y agregar a bolsa | Producto agregado correctamente |
| TC-004 | Buscar computadora Lenovo y agregar a bolsa | Producto agregado correctamente |
| TC-005 | Buscar pantalla Sony y agregar a bolsa | Producto agregado correctamente |
| TC-006 | Buscar Xbox y agregar a bolsa | Producto agregado correctamente |
| TC-007 | Agregar producto e ir a Comprar ahora | Se inicia checkout/login/compra |

### Casos negativos

| ID | Caso | Resultado esperado |
|---|---|---|
| NEG-001 | Buscar producto inexistente | Mensaje controlado de sin resultados |
| NEG-002 | Abrir bolsa vacía | No debe permitir checkout directo |

### Edge cases

| ID | Caso | Resultado esperado |
|---|---|---|
| EDGE-001 | Buscar con caracteres especiales | La aplicación no debe romperse |
| EDGE-002 | Producto con talla obligatoria | Se selecciona talla si existe selector visible |
| EDGE-003 | Cookies/popups | Se aceptan o se ignoran sin romper el flujo |

## Decisiones de diseño

### 1. Page Object Model
Cada página encapsula sus propios elementos y acciones. Esto reduce duplicidad, facilita mantenimiento y evita que los tests conozcan detalles internos del DOM.

### 2. Waits explícitos
No se usa `Thread.sleep`. Se usan `WebDriverWait` y `ExpectedConditions` para evitar flaky tests por cargas lentas o elementos dinámicos.

### 3. Selectores tolerantes
Como Liverpool es un sitio productivo con cambios frecuentes, se usan selectores por texto, atributos comunes y CSS flexible. En un ambiente corporativo ideal se pedirían `data-testid` estables.

### 4. Data-driven testing
Los productos del examen se ejecutan con `@DataProvider` de TestNG. Esto permite escalar fácilmente más categorías sin duplicar código.

### 5. Evidencia en fallos
Si una prueba falla, se genera screenshot automáticamente en la carpeta `screenshots/`.

### 6. Seguridad del flujo de compra
No se finaliza una compra real. Solo se valida que el usuario pueda llegar al inicio de checkout o a la solicitud de login/datos.

## Riesgos identificados

- Inventario dinámico: un producto puede no estar disponible.
- Sitio productivo: puede tener cambios de DOM, promociones o banners.
- Login no automatizado por falta de credenciales.
- Antibot/captcha puede bloquear ejecución repetitiva.
- Checkout no debe completarse en producción.

## Recomendación para GitHub

```bash
git init
git add .
git commit -m "Add Liverpool Selenium Java QA automation exam framework"
git branch -M main
git remote add origin <url-del-repositorio>
git push -u origin main
```

