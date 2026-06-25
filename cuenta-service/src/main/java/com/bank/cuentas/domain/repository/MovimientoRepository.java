package com.bank.cuentas.domain.repository;

import com.bank.cuentas.domain.model.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;


public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {

    List<Movimiento> findByCuentaClienteIdAndFechaBetweenOrderByFechaDesc(
            String clienteId,
            LocalDateTime fechaInicio,
            LocalDateTime fechaFin
    );

}
