package com.bank.cuentas.application.service;

import com.bank.cuentas.application.dto.ReporteResponse;

import java.time.LocalDate;
import java.util.List;

public interface ReporteService {

    List<ReporteResponse> generarReporte(
            String clienteId,
            LocalDate fechaInicio,
            LocalDate fechaFin
    );

}
