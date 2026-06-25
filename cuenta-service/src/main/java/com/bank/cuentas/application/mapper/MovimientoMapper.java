package com.bank.cuentas.application.mapper;


import com.bank.cuentas.application.dto.MovimientoResponse;
import com.bank.cuentas.domain.model.Movimiento;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MovimientoMapper {

    @Mapping(
            target = "numeroCuenta",
            source = "cuenta.numeroCuenta"
    )
    MovimientoResponse toResponse(Movimiento movimiento);
}
