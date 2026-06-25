package com.bank.cuentas.domain.exception;

public class ClienteNotFoundException extends RuntimeException{

    public ClienteNotFoundException(
            String clienteId) {

        super(
                "Cliente no encontrado: "
                        + clienteId
        );
    }

}
