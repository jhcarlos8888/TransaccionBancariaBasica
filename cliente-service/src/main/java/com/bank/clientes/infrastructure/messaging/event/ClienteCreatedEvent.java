package com.bank.clientes.infrastructure.messaging.event;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ClienteCreatedEvent {

    private String eventType;

    private String clienteId;

    private String nombre;

    private String identificacion;

    private Boolean estado;

}
