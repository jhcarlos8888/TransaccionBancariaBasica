package com.bank.cuentas.infrastructure.controller;


import com.bank.cuentas.application.dto.MovimientoRequest;
import com.bank.cuentas.application.dto.MovimientoResponse;
import com.bank.cuentas.application.service.MovimientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/movimientos")
@RequiredArgsConstructor
public class MovimientoController {

    private final MovimientoService service;

    @PostMapping
    public ResponseEntity<MovimientoResponse> create(
            @Valid
            @RequestBody MovimientoRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        service.create(request)
                );
    }
}
