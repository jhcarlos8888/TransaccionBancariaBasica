package com.bank.cuentas.application.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CuentaUpdateRequest {

    @NotBlank
    private String tipoCuenta;

    @NotNull
    private Boolean estado;

}
