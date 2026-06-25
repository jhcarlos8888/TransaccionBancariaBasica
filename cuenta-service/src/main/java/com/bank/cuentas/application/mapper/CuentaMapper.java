package com.bank.cuentas.application.mapper;


import com.bank.cuentas.application.dto.CuentaResponse;
import com.bank.cuentas.domain.model.Cuenta;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CuentaMapper {
    CuentaResponse toResponse(Cuenta cuenta);
}
