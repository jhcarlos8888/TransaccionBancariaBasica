package com.bank.cuentas.application.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class MovimientoRequest {

    @NotBlank
    private String numeroCuenta;

    @NotBlank
    private String tipoMovimiento;

    @NotNull
    private BigDecimal valor;

}
