package pe.mypeinventario.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import pe.mypeinventario.exception.OperacionInvalidaException;
import pe.mypeinventario.service.impl.CalculadorTotalVentaImpl;

/** Comprueba el orden de descuentos y el IGV incluido sin levantar la aplicación. */
class CalculadorTotalVentaTest {

    private final CalculadorTotalVenta calculador =
            new CalculadorTotalVentaImpl(() -> new BigDecimal("0.18"));

    @Test
    void aplicaPorcentajeAntesDelMontoFijoYSeparaElIgv() {
        var resultado = calculador.calcular(new BigDecimal("100.00"),
                new BigDecimal("10"), new BigDecimal("5.00"));

        assertThat(resultado.total()).isEqualByComparingTo("85.00");
        assertThat(resultado.igv()).isEqualByComparingTo("12.97");
        assertThat(resultado.baseImponible()).isEqualByComparingTo("72.03");
    }

    @Test
    void sinDescuentosConservaElSubtotal() {
        assertThat(calculador.calcular(new BigDecimal("118.00"), null, null).total())
                .isEqualByComparingTo("118.00");
    }

    @Test
    void rechazaUnPorcentajeFueraDeRango() {
        assertThatThrownBy(() -> calculador.calcular(new BigDecimal("100.00"),
                new BigDecimal("101"), null)).isInstanceOf(OperacionInvalidaException.class);
    }
}
