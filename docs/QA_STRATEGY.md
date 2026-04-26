# QA Strategy

## Alcance
Automatizar un flujo end-to-end de e-commerce en Liverpool: búsqueda, selección de productos, selección de talla cuando aplica, agregar a bolsa y comenzar checkout.

## Decisiones técnicas
- Selenium Java por compatibilidad con el examen.
- TestNG para organización, assertions, suite XML y listeners.
- Page Object Model para separar test logic de page interaction.
- WebDriverWait en lugar de Thread.sleep para reducir flakiness.

## Evidencia
- Screenshots manuales por paso crítico.
- Screenshots automáticos en fallos mediante TestListener y BaseTest.
- Reportes TestNG.

## Riesgos
- Selectores inestables por cambios de DOM.
- Productos sin stock.
- Popups variables.
- Tiempo de carga variable.

## Mejoras
- Allure Report.
- CI/CD.
- Test data externa.
- Tags smoke/regression/e2e.
