package pe.mypeinventario.service.impl;

import java.math.BigDecimal;
import org.springframework.stereotype.Service;
import pe.mypeinventario.config.ParametrosTributarios;
import pe.mypeinventario.decorator.CalculoImporte;
import pe.mypeinventario.decorator.DesgloseIgv;
import pe.mypeinventario.decorator.DescuentoMontoFijo;
import pe.mypeinventario.decorator.DescuentoPorcentual;
import pe.mypeinventario.decorator.ImporteBase;
import pe.mypeinventario.service.CalculadorTotalVenta;

/** Composición de decoradores para descuentos y desglose del IGV incluido. */
@Service
public class CalculadorTotalVentaImpl implements CalculadorTotalVenta {

    private final ParametrosTributarios parametrosTributarios;

    /** @param parametrosTributarios tasa de IGV compartida por la aplicación */
    public CalculadorTotalVentaImpl(ParametrosTributarios parametrosTributarios) {
        this.parametrosTributarios = parametrosTributarios;
    }

    @Override
    public DesgloseIgv calcular(BigDecimal subtotal, BigDecimal porcentaje, BigDecimal monto) {
        CalculoImporte importe = new ImporteBase(subtotal);
        if (porcentaje != null) {
            importe = new DescuentoPorcentual(importe, porcentaje);
        }
        if (monto != null) {
            importe = new DescuentoMontoFijo(importe, monto);
        }
        return DesgloseIgv.desde(importe.importe(), parametrosTributarios.getIgv());
    }
}
