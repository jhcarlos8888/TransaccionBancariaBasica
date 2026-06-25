package com.bank.cuentas.application.service.impl;

import com.bank.cuentas.application.dto.ReporteResponse;
import com.bank.cuentas.domain.model.ClienteSnapshot;
import com.bank.cuentas.domain.model.Cuenta;
import com.bank.cuentas.domain.model.Movimiento;
import com.bank.cuentas.domain.repository.ClienteSnapshotRepository;
import com.bank.cuentas.domain.repository.MovimientoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReporteServiceImplTest {

    @Mock
    private MovimientoRepository movimientoRepository;

    @Mock
    private ClienteSnapshotRepository clienteSnapshotRepository;

    @InjectMocks
    private ReporteServiceImpl service;

    @Test
    void shouldGenerateReportSuccessfully() {

        ClienteSnapshot cliente =
                new ClienteSnapshot();

        cliente.setClienteId("CLI001");
        cliente.setNombre("Juan Carlos Herrera");

        Cuenta cuenta =
                new Cuenta();

        cuenta.setNumeroCuenta("478758");
        cuenta.setTipoCuenta("AHORROS");
        cuenta.setSaldoInicial(
                BigDecimal.valueOf(2000)
        );
        cuenta.setEstado(true);
        cuenta.setClienteId("CLI001");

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

        movimiento.setCuenta(
                cuenta
        );

        when(
                clienteSnapshotRepository.findByClienteId(
                        "CLI001"
                )
        ).thenReturn(
                Optional.of(cliente)
        );

        when(
                movimientoRepository
                        .findByCuentaClienteIdAndFechaBetweenOrderByFechaDesc(
                                eq("CLI001"),
                                any(),
                                any()
                        )
        ).thenReturn(
                List.of(movimiento)
        );

        List<ReporteResponse> result =
                service.generarReporte(
                        "CLI001",
                        LocalDate.now().minusDays(30),
                        LocalDate.now()
                );

        assertEquals(
                1,
                result.size()
        );

        assertEquals(
                "Juan Carlos Herrera",
                result.get(0).getCliente()
        );

        assertEquals(
                "478758",
                result.get(0).getNumeroCuenta()
        );

        assertEquals(
                "DEPOSITO",
                result.get(0).getTipoMovimiento()
        );
    }

    @Test
    void shouldThrowExceptionWhenClientDoesNotExist() {

        when(
                clienteSnapshotRepository.findByClienteId(
                        "CLI999"
                )
        ).thenReturn(
                Optional.empty()
        );

        RuntimeException exception =
                assertThrows(
                        RuntimeException.class,
                        () -> service.generarReporte(
                                "CLI999",
                                LocalDate.now().minusDays(30),
                                LocalDate.now()
                        )
                );

        assertEquals(
                "Cliente no encontrado",
                exception.getMessage()
        );
    }

    @Test
    void shouldReturnEmptyReportWhenNoMovementsExist() {

        ClienteSnapshot cliente =
                new ClienteSnapshot();

        cliente.setClienteId("CLI001");
        cliente.setNombre("Juan Carlos Herrera");

        when(
                clienteSnapshotRepository.findByClienteId(
                        "CLI001"
                )
        ).thenReturn(
                Optional.of(cliente)
        );

        when(
                movimientoRepository
                        .findByCuentaClienteIdAndFechaBetweenOrderByFechaDesc(
                                eq("CLI001"),
                                any(),
                                any()
                        )
        ).thenReturn(
                Collections.emptyList()
        );

        List<ReporteResponse> result =
                service.generarReporte(
                        "CLI001",
                        LocalDate.now().minusDays(30),
                        LocalDate.now()
                );

        assertTrue(
                result.isEmpty()
        );
    }
}