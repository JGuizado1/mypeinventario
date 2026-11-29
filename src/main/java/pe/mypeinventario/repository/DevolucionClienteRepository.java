package pe.mypeinventario.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.mypeinventario.domain.DevolucionCliente;

/** Persistencia y consulta de devoluciones comerciales de clientes. */
public interface DevolucionClienteRepository extends JpaRepository<DevolucionCliente, Long> {

    /** @return devoluciones de una venta, de la más reciente a la más antigua */
    List<DevolucionCliente> findByVentaIdOrderByFechaDescIdDesc(Long ventaId);
}
