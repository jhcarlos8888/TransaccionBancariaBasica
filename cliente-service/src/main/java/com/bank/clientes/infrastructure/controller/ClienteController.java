package com.bank.clientes.infrastructure.controller;


import com.bank.clientes.application.dto.ClienteRequest;
import com.bank.clientes.application.dto.ClienteResponse;
import com.bank.clientes.application.service.ClienteService;
import com.bank.clientes.application.service.impl.ClienteServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    public ClienteResponse crearCliente(
            @Valid @RequestBody ClienteRequest request) {

        return clienteService.crearCliente(request);
    }

    @GetMapping("/{clienteId}")
    public ClienteResponse obtenerCliente(
            @PathVariable String clienteId) {

        return clienteService.buscarCliente(clienteId);
    }

    @GetMapping
    public List<ClienteResponse> listarClientes() {

        return clienteService.listarClientes();
    }

    @PutMapping("/{clienteId}")
    public ClienteResponse actualizarCliente(
            @PathVariable String clienteId,
            @Valid @RequestBody ClienteRequest request) {

        return clienteService.actualizarCliente(
                clienteId,
                request);
    }

    @DeleteMapping("/{clienteId}")
    public ResponseEntity<Void> eliminarCliente(
            @PathVariable String clienteId) {

        clienteService.eliminarCliente(clienteId);

        return ResponseEntity.noContent().build();
    }

}
