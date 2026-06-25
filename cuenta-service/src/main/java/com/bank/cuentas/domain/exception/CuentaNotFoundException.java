package com.bank.cuentas.domain.exception;

public class CuentaNotFoundException extends RuntimeException{

    public CuentaNotFoundException(Long id) {
        super("Cuenta no encontrada: " + id);
    }

}
