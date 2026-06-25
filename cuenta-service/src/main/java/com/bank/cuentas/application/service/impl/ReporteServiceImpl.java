package com.bank.cuentas.application.service.impl;


import com.bank.cuentas.application.dto.ReporteResponse;
import com.bank.cuentas.application.service.ReporteService;
import com.bank.cuentas.domain.model.ClienteSnapshot;
import com.bank.cuentas.domain.model.Cuenta;
import com.bank.cuentas.domain.model.Movimiento;
import com.bank.cuentas.domain.repository.ClienteSnapshotRepository;
import com.bank.cuentas.domain.repository.MovimientoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReporteServiceImpl implements ReporteService {

    private final MovimientoRepository movimientoRepository;

    private final ClienteSnapshotRepository clienteSnapshotRepository;

    @Override
    public List<ReporteResponse> generarReporte(
            String clienteId,
            LocalDate fechaInicio,
            LocalDate fechaFin) {

        ClienteSnapshot cliente =
                clienteSnapshotRepository
                        .findByClienteId(clienteId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Cliente no encontrado"
                                )
                        );

        LocalDateTime inicio =
                fechaInicio.atStartOfDay();

        LocalDateTime fin =
                fechaFin.atTime(
                        LocalTime.MAX
                );

        List<Movimiento> movimientos =
                movimientoRepository
                        .findByCuentaClienteIdAndFechaBetweenOrderByFechaDesc(
                                clienteId,
                                inicio,
                                fin
                        );

        return movimientos.stream()
                .map(movimiento -> {

                    Cuenta cuenta =
                            movimiento.getCuenta();

                    return ReporteResponse.builder()
                            .fecha(
                                    movimiento.getFecha()
                            )
                            .cliente(
                                    cliente.getNombre()
                            )
                            .numeroCuenta(
                                    cuenta.getNumeroCuenta()
                            )
                            .tipoCuenta(
                                    cuenta.getTipoCuenta()
                            )
                            .saldoInicial(
                                    cuenta.getSaldoInicial()
                            )
                            .estado(
                                    cuenta.getEstado()
                            )
                            .tipoMovimiento(
                                    movimiento.getTipoMovimiento()
                            )
                            .movimiento(
                                    movimiento.getValor()
                            )
                            .saldoDisponible(
                                    movimiento.getSaldoDisponible()
                            )
                            .build();
                })
                .toList();
    }

}
