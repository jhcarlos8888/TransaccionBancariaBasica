package com.bank.cuentas.infrastructure.controller;


import com.bank.cuentas.application.dto.CuentaRequest;
import com.bank.cuentas.application.dto.CuentaResponse;
import com.bank.cuentas.application.dto.CuentaUpdateRequest;
import com.bank.cuentas.application.service.CuentaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cuentas")
@RequiredArgsConstructor
public class CuentaController {

    private final CuentaService service;

    @PostMapping
    public ResponseEntity<CuentaResponse> create(
            @Valid
            @RequestBody CuentaRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        service.create(request)
                );
    }

    @GetMapping
    public ResponseEntity<List<CuentaResponse>> findAll() {

        return ResponseEntity.ok(
                service.findAll()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CuentaResponse> findById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.findById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<CuentaResponse> update(
            @PathVariable Long id,
            @Valid
            @RequestBody CuentaUpdateRequest request) {

        return ResponseEntity.ok(
                service.update(id, request)
        );
    }

}
