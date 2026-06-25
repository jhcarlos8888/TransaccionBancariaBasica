package com.bank.clientes.application.service;

import com.bank.clientes.application.dto.ClienteRequest;
import com.bank.clientes.application.dto.ClienteResponse;

import java.util.List;

public interface ClienteService {


    ClienteResponse crearCliente(ClienteRequest request);
    ClienteResponse buscarCliente(String clienteId);

    List<ClienteResponse> listarClientes();
    ClienteResponse actualizarCliente(String clienteId, ClienteRequest request);
    void eliminarCliente(String clienteId);
}
