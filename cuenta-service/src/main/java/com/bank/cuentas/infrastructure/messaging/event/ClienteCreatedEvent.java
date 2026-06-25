package com.bank.cuentas.infrastructure.messaging.event;


import lombok.Data;

@Data
public class ClienteCreatedEvent {

    private String eventType;

    private String clienteId;

    private String nombre;

    private String identificacion;

    private Boolean estado;

}
