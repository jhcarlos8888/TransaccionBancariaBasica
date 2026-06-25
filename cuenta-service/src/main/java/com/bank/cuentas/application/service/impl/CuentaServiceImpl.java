package com.bank.cuentas.application.service.impl;


import com.bank.cuentas.application.dto.CuentaRequest;
import com.bank.cuentas.application.dto.CuentaResponse;
import com.bank.cuentas.application.dto.CuentaUpdateRequest;
import com.bank.cuentas.application.mapper.CuentaMapper;
import com.bank.cuentas.application.service.CuentaService;
import com.bank.cuentas.domain.exception.ClienteNotFoundException;
import com.bank.cuentas.domain.exception.CuentaAlreadyExistsException;
import com.bank.cuentas.domain.exception.CuentaNotFoundException;
import com.bank.cuentas.domain.model.Cuenta;
import com.bank.cuentas.domain.repository.ClienteSnapshotRepository;
import com.bank.cuentas.domain.repository.CuentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CuentaServiceImpl implements CuentaService {

    private final CuentaRepository cuentaRepository;
    private final ClienteSnapshotRepository clienteRepository;
    private final CuentaMapper cuentaMapper;

    @Override
    public CuentaResponse create(CuentaRequest request) {

        if (!clienteRepository.existsByClienteId(
                request.getClienteId())) {

            throw new ClienteNotFoundException(
                    request.getClienteId());
        }

        if (cuentaRepository.existsByNumeroCuenta(
                request.getNumeroCuenta())) {

            throw new CuentaAlreadyExistsException(
                    request.getNumeroCuenta());
        }

        Cuenta cuenta = new Cuenta();

        cuenta.setNumeroCuenta(
                request.getNumeroCuenta());

        cuenta.setTipoCuenta(
                request.getTipoCuenta());

        cuenta.setSaldoInicial(
                request.getSaldoInicial());

        cuenta.setSaldoActual(
                request.getSaldoInicial());

        cuenta.setEstado(
                request.getEstado());

        cuenta.setClienteId(
                request.getClienteId());

        Cuenta saved =
                cuentaRepository.save(cuenta);

        return cuentaMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CuentaResponse> findAll() {

        return cuentaRepository.findAll()
                .stream()
                .map(cuentaMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CuentaResponse findById(Long id) {

        Cuenta cuenta =
                cuentaRepository.findById(id)
                        .orElseThrow(
                                () -> new CuentaNotFoundException(id)
                        );

        return cuentaMapper.toResponse(cuenta);
    }


    @Override
    public CuentaResponse update(
            Long id,
            CuentaUpdateRequest request) {

        Cuenta cuenta =
                cuentaRepository.findById(id)
                        .orElseThrow(
                                () -> new CuentaNotFoundException(id)
                        );

        cuenta.setTipoCuenta(
                request.getTipoCuenta());

        cuenta.setEstado(
                request.getEstado());

        Cuenta updated =
                cuentaRepository.save(cuenta);

        return cuentaMapper.toResponse(updated);
    }
}
