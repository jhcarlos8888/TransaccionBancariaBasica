package com.bank.cuentas.application.service.impl;

import com.bank.cuentas.application.dto.CuentaRequest;
import com.bank.cuentas.application.dto.CuentaResponse;
import com.bank.cuentas.application.dto.CuentaUpdateRequest;
import com.bank.cuentas.application.mapper.CuentaMapper;
import com.bank.cuentas.domain.exception.ClienteNotFoundException;
import com.bank.cuentas.domain.exception.CuentaAlreadyExistsException;
import com.bank.cuentas.domain.exception.CuentaNotFoundException;
import com.bank.cuentas.domain.model.Cuenta;
import com.bank.cuentas.domain.repository.ClienteSnapshotRepository;
import com.bank.cuentas.domain.repository.CuentaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CuentaServiceImplTest {

    @Mock
    private CuentaRepository cuentaRepository;

    @Mock
    private ClienteSnapshotRepository clienteRepository;

    @Mock
    private CuentaMapper cuentaMapper;

    @InjectMocks
    private CuentaServiceImpl service;

    @Test
    void shouldCreateAccountSuccessfully() {

        CuentaRequest request =
                new CuentaRequest();

        request.setNumeroCuenta("478758");
        request.setTipoCuenta("AHORROS");
        request.setSaldoInicial(
                BigDecimal.valueOf(2000)
        );
        request.setEstado(true);
        request.setClienteId("CLI001");

        Cuenta cuenta = new Cuenta();

        cuenta.setId(1L);
        cuenta.setNumeroCuenta("478758");
        cuenta.setTipoCuenta("AHORROS");
        cuenta.setSaldoInicial(
                BigDecimal.valueOf(2000)
        );
        cuenta.setSaldoActual(
                BigDecimal.valueOf(2000)
        );
        cuenta.setEstado(true);
        cuenta.setClienteId("CLI001");

        CuentaResponse response =
                CuentaResponse.builder()
                        .id(1L)
                        .numeroCuenta("478758")
                        .build();

        when(
                clienteRepository.existsByClienteId(
                        "CLI001"
                )
        ).thenReturn(true);

        when(
                cuentaRepository.existsByNumeroCuenta(
                        "478758"
                )
        ).thenReturn(false);

        when(
                cuentaRepository.save(any(Cuenta.class))
        ).thenReturn(cuenta);

        when(
                cuentaMapper.toResponse(cuenta)
        ).thenReturn(response);

        CuentaResponse result =
                service.create(request);

        assertNotNull(result);

        assertEquals(
                "478758",
                result.getNumeroCuenta()
        );

        verify(cuentaRepository)
                .save(any(Cuenta.class));
    }

    @Test
    void shouldThrowExceptionWhenClientDoesNotExist() {

        CuentaRequest request =
                new CuentaRequest();

        request.setClienteId("CLI999");

        when(
                clienteRepository.existsByClienteId(
                        "CLI999"
                )
        ).thenReturn(false);

        assertThrows(
                ClienteNotFoundException.class,
                () -> service.create(request)
        );

        verify(
                cuentaRepository,
                never()
        ).save(any());
    }

    @Test
    void shouldThrowExceptionWhenAccountAlreadyExists() {

        CuentaRequest request =
                new CuentaRequest();

        request.setNumeroCuenta("478758");
        request.setClienteId("CLI001");

        when(
                clienteRepository.existsByClienteId(
                        "CLI001"
                )
        ).thenReturn(true);

        when(
                cuentaRepository.existsByNumeroCuenta(
                        "478758"
                )
        ).thenReturn(true);

        assertThrows(
                CuentaAlreadyExistsException.class,
                () -> service.create(request)
        );
    }

    @Test
    void shouldFindAccountById() {

        Cuenta cuenta = new Cuenta();

        cuenta.setId(1L);
        cuenta.setNumeroCuenta("478758");

        CuentaResponse response =
                CuentaResponse.builder()
                        .id(1L)
                        .numeroCuenta("478758")
                        .build();

        when(
                cuentaRepository.findById(1L)
        ).thenReturn(
                Optional.of(cuenta)
        );

        when(
                cuentaMapper.toResponse(cuenta)
        ).thenReturn(response);

        CuentaResponse result =
                service.findById(1L);

        assertEquals(
                "478758",
                result.getNumeroCuenta()
        );
    }

    @Test
    void shouldThrowExceptionWhenAccountNotFound() {

        when(
                cuentaRepository.findById(1L)
        ).thenReturn(
                Optional.empty()
        );

        assertThrows(
                CuentaNotFoundException.class,
                () -> service.findById(1L)
        );
    }

    @Test
    void shouldUpdateAccountSuccessfully() {

        Cuenta cuenta = new Cuenta();

        cuenta.setId(1L);
        cuenta.setTipoCuenta("AHORROS");
        cuenta.setEstado(true);

        CuentaUpdateRequest request =
                new CuentaUpdateRequest();

        request.setTipoCuenta("CORRIENTE");
        request.setEstado(false);

        CuentaResponse response =
                CuentaResponse.builder()
                        .id(1L)
                        .tipoCuenta("CORRIENTE")
                        .estado(false)
                        .build();

        when(
                cuentaRepository.findById(1L)
        ).thenReturn(
                Optional.of(cuenta)
        );

        when(
                cuentaRepository.save(any(Cuenta.class))
        ).thenReturn(cuenta);

        when(
                cuentaMapper.toResponse(any(Cuenta.class))
        ).thenReturn(response);

        CuentaResponse result =
                service.update(
                        1L,
                        request
                );

        assertEquals(
                "CORRIENTE",
                result.getTipoCuenta()
        );

        assertFalse(
                result.getEstado()
        );
    }

    @Test
    void shouldReturnAllAccounts() {

        Cuenta cuenta = new Cuenta();

        cuenta.setId(1L);
        cuenta.setNumeroCuenta("478758");

        CuentaResponse response =
                CuentaResponse.builder()
                        .id(1L)
                        .numeroCuenta("478758")
                        .build();

        when(
                cuentaRepository.findAll()
        ).thenReturn(
                List.of(cuenta)
        );

        when(
                cuentaMapper.toResponse(cuenta)
        ).thenReturn(response);

        List<CuentaResponse> result =
                service.findAll();

        assertEquals(
                1,
                result.size()
        );
    }
}