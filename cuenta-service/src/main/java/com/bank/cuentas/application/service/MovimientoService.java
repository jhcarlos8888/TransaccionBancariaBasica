package com.bank.cuentas.application.service;

import com.bank.cuentas.application.dto.MovimientoRequest;
import com.bank.cuentas.application.dto.MovimientoResponse;

public interface MovimientoService {

    MovimientoResponse create(MovimientoRequest request);

}
