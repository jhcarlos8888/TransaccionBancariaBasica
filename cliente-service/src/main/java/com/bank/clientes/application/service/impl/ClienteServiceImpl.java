package com.bank.clientes.application.service.impl;

import com.bank.clientes.application.dto.ClienteRequest;
import com.bank.clientes.application.dto.ClienteResponse;
import com.bank.clientes.application.mapper.ClienteMapper;
import com.bank.clientes.application.service.ClienteService;
import com.bank.clientes.domain.exception.ClienteAlreadyExistsException;
import com.bank.clientes.domain.exception.ClienteNotFoundException;
import com.bank.clientes.domain.model.Cliente;
import com.bank.clientes.domain.repository.ClienteRepository;
import com.bank.clientes.infrastructure.messaging.event.ClienteCreatedEvent;
import com.bank.clientes.infrastructure.messaging.producer.ClienteEventProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository repository;
    private final ClienteMapper mapper;

    private final ClienteEventProducer producer;


    @Override
    public ClienteResponse crearCliente(
            ClienteRequest request) {

        if (repository.existsByClienteId(
                request.getClienteId())) {

            throw new ClienteAlreadyExistsException(
                    request.getClienteId());
        }

        Cliente cliente = mapper.toEntity(request);

        Cliente saved = repository.save(cliente);

        ClienteCreatedEvent event =
                ClienteCreatedEvent.builder()
                        .eventType("CLIENT_CREATED")
                        .clienteId(saved.getClienteId())
                        .nombre(saved.getNombre())
                        .identificacion(saved.getIdentificacion())
                        .estado(saved.getEstado())
                        .build();

        producer.publishClienteCreated(event);

        return mapper.toResponse(saved);
    }


    @Override
    public ClienteResponse buscarCliente(
            String clienteId) {

        Cliente cliente = repository
                .findByClienteId(clienteId)
                .orElseThrow(() ->
                        new ClienteNotFoundException(clienteId));

        return mapper.toResponse(cliente);
    }


    @Override
    public List<ClienteResponse> listarClientes() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public ClienteResponse actualizarCliente(
            String clienteId,
            ClienteRequest request) {

        Cliente cliente = repository
                .findByClienteId(clienteId)
                .orElseThrow(() ->
                        new ClienteNotFoundException(clienteId));

        cliente.setNombre(request.getNombre());
        cliente.setGenero(request.getGenero());
        cliente.setEdad(request.getEdad());
        cliente.setIdentificacion(request.getIdentificacion());
        cliente.setDireccion(request.getDireccion());
        cliente.setTelefono(request.getTelefono());
        cliente.setPassword(request.getPassword());
        cliente.setEstado(request.getEstado());

        Cliente updated = repository.save(cliente);

        return mapper.toResponse(updated);
    }


    @Override
    public void eliminarCliente(String clienteId) {

        Cliente cliente = repository
                .findByClienteId(clienteId)
                .orElseThrow(() ->
                        new ClienteNotFoundException(clienteId));

        repository.delete(cliente);
    }

}
