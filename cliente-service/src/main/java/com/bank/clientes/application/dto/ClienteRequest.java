package com.bank.clientes.application.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class ClienteRequest {

    @NotBlank
    private String clienteId;

    @NotBlank
    private String nombre;

    private String genero;

    private Integer edad;

    @NotBlank
    private String identificacion;

    private String direccion;

    private String telefono;

    @NotBlank
    private String password;

    @NotNull
    private Boolean estado;
}
