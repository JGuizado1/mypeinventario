package pe.mypeinventario.service;

import java.math.BigDecimal;
import pe.mypeinventario.decorator.DesgloseIgv;

/** Calcula el importe final de una venta sin guardar datos ni modificar el inventario. */
public interface CalculadorTotalVenta {

    /**
     * Aplica primero el descuento porcentual y luego el descuento fijo. El precio
     * resultante incluye IGV, que se separa sin sumarlo otra vez.
     *
     * @param subtotal importe antes de descuentos, no negativo
     * @param porcentaje porcentaje de descuento, o {@code null}
     * @param monto descuento fijo, o {@code null}
     * @return total y desglose tributario con dos decimales
     */
    DesgloseIgv calcular(BigDecimal subtotal, BigDecimal porcentaje, BigDecimal monto);
}
