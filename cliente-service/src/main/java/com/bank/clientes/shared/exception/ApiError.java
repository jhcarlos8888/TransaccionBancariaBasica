package com.bank.clientes.shared.exception;


import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ApiError {

    private LocalDateTime timestamp;

    private Integer status;

    private String message;

}
