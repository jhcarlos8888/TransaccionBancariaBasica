package com.bank.clientes.domain.exception;

public class ClienteAlreadyExistsException extends RuntimeException{

    public ClienteAlreadyExistsException(String clienteId) {
        super("Cliente ya existe: " + clienteId);
    }

}
