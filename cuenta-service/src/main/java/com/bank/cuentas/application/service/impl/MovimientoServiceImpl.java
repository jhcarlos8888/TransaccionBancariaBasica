package com.bank.cuentas.application.service.impl;

import com.bank.cuentas.application.service.MovimientoService;

import com.bank.cuentas.application.dto.MovimientoRequest;
import com.bank.cuentas.application.dto.MovimientoResponse;
import com.bank.cuentas.application.mapper.MovimientoMapper;
import com.bank.cuentas.domain.exception.CuentaNotFoundException;
import com.bank.cuentas.domain.exception.SaldoNoDisponibleException;
import com.bank.cuentas.domain.model.Cuenta;
import com.bank.cuentas.domain.model.Movimiento;
import com.bank.cuentas.domain.repository.CuentaRepository;
import com.bank.cuentas.domain.repository.MovimientoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class MovimientoServiceImpl implements MovimientoService {

    private final CuentaRepository cuentaRepository;

    private final MovimientoRepository movimientoRepository;

    private final MovimientoMapper movimientoMapper;

    @Override
    public MovimientoResponse create(
            MovimientoRequest request) {

        Cuenta cuenta =
                cuentaRepository
                        .findByNumeroCuenta(
                                request.getNumeroCuenta())
                        .orElseThrow(
                                () -> new CuentaNotFoundException(
                                        -1L
                                )
                        );

        BigDecimal saldoActual =
                cuenta.getSaldoActual();

        BigDecimal nuevoSaldo;

        if ("DEPOSITO".equalsIgnoreCase(
                request.getTipoMovimiento())) {

            nuevoSaldo =
                    saldoActual.add(
                            request.getValor());

        } else if ("RETIRO".equalsIgnoreCase(
                request.getTipoMovimiento())) {

            nuevoSaldo =
                    saldoActual.subtract(
                            request.getValor());

            if (nuevoSaldo.compareTo(
                    BigDecimal.ZERO) < 0) {

                throw new SaldoNoDisponibleException();
            }

        } else {

            throw new IllegalArgumentException(
                    "Tipo de movimiento inválido"
            );
        }

        cuenta.setSaldoActual(
                nuevoSaldo);

        cuentaRepository.save(
                cuenta);

        Movimiento movimiento =
                new Movimiento();

        movimiento.setFecha(
                LocalDateTime.now());

        movimiento.setTipoMovimiento(
                request.getTipoMovimiento());

        movimiento.setValor(
                request.getValor());

        movimiento.setSaldoDisponible(
                nuevoSaldo);

        movimiento.setCuenta(
                cuenta);

        Movimiento saved =
                movimientoRepository.save(
                        movimiento);

        return movimientoMapper
                .toResponse(saved);
    }
}
