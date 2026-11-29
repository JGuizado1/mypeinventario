# Guion de demostración efectiva

Duración sugerida: 10 a 12 minutos. Una persona conduce la pantalla y las otras explican dominio, patrones y pruebas. Hacer un ensayo completo antes de exponer.

## Preparación

1. Confirmar JDK 25 con `java -version` y ejecutar `mvn clean verify` desde la raíz. Mostrar el resultado de pruebas y abrir `target/site/jacoco/index.html`.
2. Iniciar la aplicación con `mvn spring-boot:run "-Dspring-boot.run.profiles=demo"`. Esperar a que aparezca el mensaje de inicio de Spring.
3. Abrir `http://localhost:8080/login`. Ingresar con `demo@mypeinventario.pe` y `demo12345`; elegir **Moda Rosa**.

La base H2 es temporal. Para repetir el guion desde cero, detener y volver a iniciar la aplicación. No reutilizar una sesión que ya alteró las existencias.

## Recorrido en vivo

| Tiempo | Acción | Resultado que se debe señalar |
| --- | --- | --- |
| 0–2 min | Abrir Productos y localizar la variante **CAS-M-GRI**. | Stock inicial **6**, stock mínimo **2**. Es un producto de Moda Rosa. |
| 2–4 min | Registrar una venta de **5** unidades de CAS-M-GRI. Abrir el detalle de esa venta. | Stock **1**, venta persistida con total e IGV; aparece una alerta de reposición. |
| 4–5 min | Desde el detalle, devolver **1** unidad con motivo «Talla incorrecta». | Stock **2**, aparece una fila en **Historial de devoluciones**. El total de la venta original no cambia. |
| 5–6 min | Intentar una nueva venta de **100** unidades de CAS-M-GRI. | La aplicación rechaza la venta por stock insuficiente. Volver al producto y mostrar que el stock sigue en **2**. |
| 6–8 min | Registrar una compra de **4** unidades de CAS-M-GRI al proveedor de muestra. | Stock **6** y alerta cerrada al recuperar el nivel suficiente. |
| 8–9 min | Abrir Reportes y elegir un periodo que incluya la fecha actual. | Mostrar resumen de ventas y agregación por categoría. |
| 9–12 min | Mostrar código y resultados de pruebas. | Relacionar la venta con `CalculadorTotalVentaImpl` y Decorator; el movimiento con Factory Method; la alerta con Observer; el reporte con Composite. |

Si un formulario ofrece varios productos, usar el SKU para identificar la variante. El perfil demo también contiene alertas anteriores; distinguirlas por SKU al explicar la alerta creada durante la exposición.

## Evidencia para la sustentación

- Presentar una operación correcta, una operación rechazada y sus efectos observables en stock y alertas.
- Mostrar el historial de la devolución como evidencia de la vigésima entidad del dominio.
- Abrir una prueba de cálculo de descuentos y una prueba de integración de devolución; explicar qué regla protegen.
- Señalar los resultados de Maven y JaCoCo generados **en esa ejecución**. No usar cifras de un reporte antiguo.
- Si el puerto 8080 está ocupado o el perfil no carga, detener esa ejecución, corregir el problema y reiniciar antes de continuar. No improvisar datos distintos a los del guion.
