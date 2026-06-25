package com.bank.cuentas.application.service.impl;

import com.bank.cuentas.application.dto.MovimientoRequest;
import com.bank.cuentas.application.dto.MovimientoResponse;
import com.bank.cuentas.application.mapper.MovimientoMapper;
import com.bank.cuentas.domain.exception.SaldoNoDisponibleException;
import com.bank.cuentas.domain.model.Cuenta;
import com.bank.cuentas.domain.model.Movimiento;
import com.bank.cuentas.domain.repository.CuentaRepository;
import com.bank.cuentas.domain.repository.MovimientoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MovimientoServiceImplTest {

    @Mock
    private CuentaRepository cuentaRepository;

    @Mock
    private MovimientoRepository movimientoRepository;

    @Mock
    private MovimientoMapper movimientoMapper;

    @InjectMocks
    private MovimientoServiceImpl service;

    @Test
    void shouldCreateDepositSuccessfully() {

        MovimientoRequest request =
                new MovimientoRequest();

        request.setNumeroCuenta("478758");
        request.setTipoMovimiento("DEPOSITO");
        request.setValor(
                BigDecimal.valueOf(500)
        );

        Cuenta cuenta = new Cuenta();

        cuenta.setNumeroCuenta("478758");
        cuenta.setSaldoActual(
                BigDecimal.valueOf(2000)
        );

        Movimiento movimiento =
                new Movimiento();

        movimiento.setFecha(
                LocalDateTime.now()
        );

        movimiento.setTipoMovimiento(
                "DEPOSITO"
        );

        movimiento.setValor(
                BigDecimal.valueOf(500)
        );

        movimiento.setSaldoDisponible(
                BigDecimal.valueOf(2500)
        );

        MovimientoResponse response =
                MovimientoResponse.builder()
                        .numeroCuenta("478758")
                        .saldoDisponible(
                                BigDecimal.valueOf(2500)
                        )
                        .build();

        when(
                cuentaRepository.findByNumeroCuenta(
                        "478758"
                )
        ).thenReturn(
                Optional.of(cuenta)
        );

        when(
                movimientoRepository.save(any())
        ).thenReturn(
                movimiento
        );

        when(
                movimientoMapper.toResponse(
                        any()
                )
        ).thenReturn(
                response
        );

        MovimientoResponse result =
                service.create(request);

        assertNotNull(result);

        assertEquals(
                BigDecimal.valueOf(2500),
                cuenta.getSaldoActual()
        );

        verify(cuentaRepository)
                .save(cuenta);

        verify(movimientoRepository)
                .save(any(Movimiento.class));
    }

    @Test
    void shouldCreateWithdrawSuccessfully() {

        MovimientoRequest request =
                new MovimientoRequest();

        request.setNumeroCuenta("478758");
        request.setTipoMovimiento("RETIRO");
        request.setValor(
                BigDecimal.valueOf(300)
        );

        Cuenta cuenta = new Cuenta();

        cuenta.setNumeroCuenta("478758");
        cuenta.setSaldoActual(
                BigDecimal.valueOf(2000)
        );

        Movimiento movimiento =
                new Movimiento();

        movimiento.setSaldoDisponible(
                BigDecimal.valueOf(1700)
        );

        when(
                cuentaRepository.findByNumeroCuenta(
                        "478758"
                )
        ).thenReturn(
                Optional.of(cuenta)
        );

        when(
                movimientoRepository.save(any())
        ).thenReturn(
                movimiento
        );

        when(
                movimientoMapper.toResponse(any())
        ).thenReturn(
                MovimientoResponse.builder()
                        .saldoDisponible(
                                BigDecimal.valueOf(1700)
                        )
                        .build()
        );

        service.create(request);

        assertEquals(
                BigDecimal.valueOf(1700),
                cuenta.getSaldoActual()
        );
    }

    @Test
    void shouldThrowExceptionWhenBalanceIsInsufficient() {

        MovimientoRequest request =
                new MovimientoRequest();

        request.setNumeroCuenta("478758");
        request.setTipoMovimiento("RETIRO");
        request.setValor(
                BigDecimal.valueOf(5000)
        );

        Cuenta cuenta = new Cuenta();

        cuenta.setSaldoActual(
                BigDecimal.valueOf(2000)
        );

        when(
                cuentaRepository.findByNumeroCuenta(
                        "478758"
                )
        ).thenReturn(
                Optional.of(cuenta)
        );

        assertThrows(
                SaldoNoDisponibleException.class,
                () -> service.create(request)
        );

        verify(
                movimientoRepository,
                never()
        ).save(any());
    }

}