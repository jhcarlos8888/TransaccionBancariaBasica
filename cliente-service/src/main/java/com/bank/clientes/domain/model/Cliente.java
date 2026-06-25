package com.bank.clientes.domain.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "clientes")
@PrimaryKeyJoinColumn(name = "persona_id")
public class Cliente extends Persona{

    @Column(
            name = "cliente_id",
            nullable = false,
            unique = true,
            length = 50
    )
    private String clienteId;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(nullable = false)
    private Boolean estado;

}
