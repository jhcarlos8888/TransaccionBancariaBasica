package com.bank.cuentas.application.service;

import com.bank.cuentas.application.dto.*;

import java.util.List;

public interface CuentaService {

    CuentaResponse create(CuentaRequest request);

    List<CuentaResponse> findAll();

    CuentaResponse findById(Long id);

    CuentaResponse update(Long id, CuentaUpdateRequest request);

}
