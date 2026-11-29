package pe.mypeinventario.consulta;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Vista del historial de una devolución.
 *
 * @param id identificador de la devolución
 * @param detalleVentaId línea de la venta original
 * @param sku variante devuelta
 * @param cantidad unidades devueltas
 * @param fecha fecha del movimiento que repuso el stock
 * @param motivo explicación registrada
 */
public record DevolucionResumen(Long id, Long detalleVentaId, String sku, int cantidad,
                                LocalDateTime fecha, String motivo) {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    /** @return fecha lista para mostrar en la web */
    public String fechaTexto() {
        return FORMATO_FECHA.format(fecha);
    }
}
