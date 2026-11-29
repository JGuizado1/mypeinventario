package pe.mypeinventario.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Registro comercial de una devolución de cliente. Se vincula al movimiento
 * que repone el stock, pero no modifica el total de la venta ni registra un
 * reembolso. El registro y su movimiento se guardan en la misma transacción.
 */
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DevolucionCliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "venta_id", nullable = false)
    private VentaPunto venta;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "detalle_venta_id", nullable = false)
    private DetalleVenta detalleVenta;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "movimiento_id", nullable = false, unique = true)
    private MovimientoInventario movimiento;

    @Column(nullable = false)
    private int cantidad;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(nullable = false, length = 255)
    private String motivo;

    /**
     * @param venta venta que contiene la línea devuelta
     * @param detalleVenta línea que el cliente devuelve
     * @param movimiento movimiento de entrada ya registrado para esa línea
     * @throws IllegalArgumentException si los datos no describen la misma devolución
     */
    public DevolucionCliente(VentaPunto venta, DetalleVenta detalleVenta,
                             MovimientoInventario movimiento) {
        if (venta == null || detalleVenta == null || movimiento == null) {
            throw new IllegalArgumentException("La venta, su línea y el movimiento son obligatorios");
        }
        if (venta.getDetalles().stream().noneMatch(linea -> linea == detalleVenta)) {
            throw new IllegalArgumentException("La línea no pertenece a la venta");
        }
        if (movimiento.getTipo() != TipoMovimiento.DEVOLUCION_CLIENTE
                || movimiento.getDetalleVenta() != detalleVenta
                || movimiento.getCantidad() <= 0) {
            throw new IllegalArgumentException("El movimiento no corresponde a la línea devuelta");
        }
        if (movimiento.getMotivo() == null || movimiento.getMotivo().isBlank()
                || movimiento.getMotivo().length() > 255) {
            throw new IllegalArgumentException("El motivo de la devolución debe tener entre 1 y 255 caracteres");
        }
        this.venta = venta;
        this.detalleVenta = detalleVenta;
        this.movimiento = movimiento;
        this.cantidad = movimiento.getCantidad();
        this.fecha = movimiento.getFecha();
        this.motivo = movimiento.getMotivo();
    }
}
