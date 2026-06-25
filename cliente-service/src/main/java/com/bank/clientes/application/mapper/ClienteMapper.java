package com.bank.clientes.application.mapper;

import com.bank.clientes.application.dto.ClienteRequest;
import com.bank.clientes.application.dto.ClienteResponse;
import com.bank.clientes.domain.model.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface ClienteMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Cliente toEntity(ClienteRequest request);

    ClienteResponse toResponse(Cliente cliente);

}
