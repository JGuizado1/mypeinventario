# Arquitectura, SOLID y patrones

## Mapa de paquetes

| Paquete | Responsabilidad |
| --- | --- |
| `domain` | Entidades JPA, relaciones y reglas locales: venta, compra, inventario, devolución, suscripción y catálogo. |
| `repository` | Persistencia y consultas JPA. |
| `service` y `service.impl` | Contratos de casos de uso, transacciones y reglas que abarcan varias entidades. |
| `consulta` y `reporte` | Resultados de lectura para la web y reportes. |
| `fachada` | Entrada simplificada para cada flujo web y comprobación de propiedad de tienda. |
| `web` | Rutas, formularios, sesión y presentación Thymeleaf. |
| `config` e `infraestructura` | Parámetros y ensamblaje de dependencias. |
| `factory`, `decorator`, `observer` y `composite` | Patrones usados por servicios y reportes. |

El dominio contiene **20 entidades JPA**, incluida la entidad abstracta `Usuario`. `DevolucionCliente` es un registro comercial de la devolución, ligado a la venta, su línea y el movimiento que repone stock. Su persistencia ocurre en la misma transacción que el movimiento. El historial se consulta en la pantalla de detalle de venta.

## Principios SOLID aplicados

| Principio | Evidencia y límite |
| --- | --- |
| Responsabilidad única | `VentaServiceImpl` coordina la venta y el inventario; `CalculadorTotalVentaImpl` calcula descuentos e IGV sin persistir datos. `ConsultaVentaServiceImpl` construye las vistas de lectura. |
| Abierto/cerrado | `CreadorMovimiento` permite variar las reglas por tipo mediante creadores concretos. `SujetoAlertas` admite nuevos observadores sin cambiar `InventarioServiceImpl`. Añadir un tipo nuevo todavía requiere registrarlo en la configuración. |
| Sustitución de Liskov | `NodoVentasCategoria` permite tratar hojas y grupos como nodos de reporte: ambos entregan unidades, ingresos y costos. Las pruebas de reportes cubren resultados simples y jerárquicos. |
| Segregación de interfaces | Las operaciones de venta, compra, devolución e inventario tienen interfaces separadas. `ParametrosStock` y `ParametrosTributarios` exponen solo la configuración que necesita cada consumidor. |
| Inversión de dependencias | Los servicios reciben contratos como `InventarioService`, `CalculadorTotalVenta`, `ParametrosTributarios` y `SujetoAlertas` por constructor. Spring conecta las implementaciones. |

Estas son decisiones observables en el código, no una afirmación de que todos los cambios futuros cumplirán SOLID automáticamente. Al agregar una función, se debe revisar si pertenece a una entidad, un caso de uso, un cálculo puro o una consulta antes de ampliar una clase existente.

## Patrones en flujos reales

- **Singleton:** `ConfiguracionTienda.getInstance()` proporciona parámetros compartidos; se expone como dos interfaces distintas.
- **Factory Method:** los creadores de movimientos aplican reglas propias a compra, venta, devolución y ajuste.
- **Decorator:** `CalculadorTotalVentaImpl` encadena descuentos porcentuales y fijos; después separa el IGV incluido.
- **Observer:** el servicio de inventario publica alertas después de confirmar la transacción; el registro y la bandeja las reciben.
- **Composite:** las ventas de categorías simples y grupos se agregan recursivamente para los reportes.
- **Facade:** las fachadas reúnen operaciones del servicio para cada pantalla y verifican acceso a la tienda.

## Invariantes principales

- La cantidad de un movimiento es positiva; `TipoMovimiento` define si suma o resta stock.
- Una venta congela el precio de sus líneas. Si falla una línea o falta stock, la transacción completa se revierte.
- Una devolución no puede superar las unidades vendidas menos las ya devueltas. Cada devolución comercial apunta a exactamente un movimiento de reposición.
- Los descuentos se aplican en orden: porcentaje y luego monto fijo. El IGV se desglosa del total, que ya lo incluye.
- Una alerta se crea cuando el stock alcanza el umbral y se cierra cuando se recupera. Los observadores reciben el evento después del commit.

## Límites conocidos

H2 es una base temporal para desarrollo y exposición. La aplicación no conserva datos entre reinicios. El flujo de devolución no emite notas de crédito ni realiza reembolsos. La cobertura de pruebas mide código ejecutado, pero no reemplaza una revisión de reglas y casos de error.
