# Swag Labs: pruebas del checkout

Pruebas automatizadas del checkout de la app Android de demostración **Swag Labs** (Sauce Labs), escritas en Gherkin en español.

**Tecnologías:** Java 17 · Appium 3 (UiAutomator2) · Selenium 4 · Cucumber 7 · JUnit 5 · Maven

**Última ejecución local:** 4 pruebas, 0 fallos, en un emulador Pixel 8 Pro.

## Qué se prueba

| Caso | Resultado esperado |
|---|---|
| Apellido vacío | Error "Last Name is required" |
| Código postal vacío | Error "Postal Code is required" |
| Resumen de la compra | $29.99 + $2.40 de impuestos = $32.39 |
| Seguir comprando | Vuelve al catálogo y el carrito conserva el producto |

## Capturas

| Sin apellido | Total con impuestos | Seguir comprando |
|:---:|:---:|:---:|
| <img src="docs/capturas/sin-apellido.png" width="220" alt="Error: Last Name is required"> | <img src="docs/capturas/total-con-impuestos.png" width="220" alt="Resumen con total de 32.39 dólares"> | <img src="docs/capturas/seguir-comprando.png" width="220" alt="Catálogo con un producto en el carrito"> |

## Cómo ejecutarlo

Necesitas JDK 17, Maven, Node.js, Android SDK, las variables `JAVA_HOME` y `ANDROID_HOME`, y un emulador con Swag Labs instalada. El APK no está incluido.

1. Instala Appium (solo la primera vez):

   ```powershell
   npm install -g appium
   appium driver install uiautomator2
   ```

2. Inicia `appium` y deja esa terminal abierta.
3. En otra terminal, ejecuta `mvn test`, o abre `RunCucumberTest` en IntelliJ.
4. Abre el reporte: `target/cucumber-report.html`.

Para usar otro dispositivo, cambia `device.name` en `src/test/resources/config.properties`.
