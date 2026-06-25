package com.bank.clientes.application.service.impl;

import com.bank.clientes.application.dto.ClienteRequest;
import com.bank.clientes.application.dto.ClienteResponse;
import com.bank.clientes.application.mapper.ClienteMapper;
import com.bank.clientes.domain.exception.ClienteAlreadyExistsException;
import com.bank.clientes.domain.exception.ClienteNotFoundException;
import com.bank.clientes.domain.model.Cliente;
import com.bank.clientes.domain.repository.ClienteRepository;
import com.bank.clientes.infrastructure.messaging.producer.ClienteEventProducer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceImplTest {

    @Mock
    private ClienteRepository repository;

    @Mock
    private ClienteMapper mapper;

    @Mock
    private ClienteEventProducer producer;

    @InjectMocks
    private ClienteServiceImpl service;

    @Test
    void shouldCreateClientSuccessfully() {

        ClienteRequest request =
                new ClienteRequest();

        request.setClienteId("CLI001");
        request.setNombre("Juan Carlos Herrera");

        Cliente cliente =
                new Cliente();

        cliente.setClienteId("CLI001");
        cliente.setNombre("Juan Carlos Herrera");

        ClienteResponse response =
                ClienteResponse.builder()
                        .clienteId("CLI001")
                        .nombre("Juan Carlos Herrera")
                        .build();

        when(
                repository.existsByClienteId(
                        "CLI001"
                )
        ).thenReturn(false);

        when(
                mapper.toEntity(request)
        ).thenReturn(cliente);

        when(
                repository.save(cliente)
        ).thenReturn(cliente);

        when(
                mapper.toResponse(cliente)
        ).thenReturn(response);

        ClienteResponse result =
                service.crearCliente(request);

        assertNotNull(result);

        assertEquals(
                "CLI001",
                result.getClienteId()
        );

        verify(producer)
                .publishClienteCreated(any());
    }

    @Test
    void shouldThrowExceptionWhenClientAlreadyExists() {

        ClienteRequest request =
                new ClienteRequest();

        request.setClienteId("CLI001");

        when(
                repository.existsByClienteId(
                        "CLI001"
                )
        ).thenReturn(true);

        assertThrows(
                ClienteAlreadyExistsException.class,
                () -> service.crearCliente(request)
        );

        verify(
                producer,
                never()
        ).publishClienteCreated(any());
    }

    @Test
    void shouldFindClientById() {

        Cliente cliente =
                new Cliente();

        cliente.setClienteId("CLI001");

        ClienteResponse response =
                ClienteResponse.builder()
                        .clienteId("CLI001")
                        .build();

        when(
                repository.findByClienteId(
                        "CLI001"
                )
        ).thenReturn(
                Optional.of(cliente)
        );

        when(
                mapper.toResponse(cliente)
        ).thenReturn(response);

        ClienteResponse result =
                service.buscarCliente("CLI001");

        assertEquals(
                "CLI001",
                result.getClienteId()
        );
    }

    @Test
    void shouldThrowExceptionWhenClientNotFound() {

        when(
                repository.findByClienteId(
                        "CLI001"
                )
        ).thenReturn(
                Optional.empty()
        );

        assertThrows(
                ClienteNotFoundException.class,
                () -> service.buscarCliente("CLI001")
        );
    }

    @Test
    void shouldReturnAllClients() {

        Cliente cliente =
                new Cliente();

        cliente.setClienteId("CLI001");

        ClienteResponse response =
                ClienteResponse.builder()
                        .clienteId("CLI001")
                        .build();

        when(
                repository.findAll()
        ).thenReturn(
                List.of(cliente)
        );

        when(
                mapper.toResponse(cliente)
        ).thenReturn(response);

        List<ClienteResponse> result =
                service.listarClientes();

        assertEquals(
                1,
                result.size()
        );
    }

    @Test
    void shouldUpdateClientSuccessfully() {

        Cliente cliente =
                new Cliente();

        cliente.setClienteId("CLI001");
        cliente.setNombre("Nombre Viejo");

        ClienteRequest request =
                new ClienteRequest();

        request.setNombre("Nombre Nuevo");
        request.setGenero("Masculino");
        request.setEdad(35);
        request.setIdentificacion("123456");
        request.setDireccion("Manizales");
        request.setTelefono("3001234567");
        request.setPassword("12345");
        request.setEstado(true);

        ClienteResponse response =
                ClienteResponse.builder()
                        .clienteId("CLI001")
                        .nombre("Nombre Nuevo")
                        .build();

        when(
                repository.findByClienteId(
                        "CLI001"
                )
        ).thenReturn(
                Optional.of(cliente)
        );

        when(
                repository.save(any(Cliente.class))
        ).thenReturn(cliente);

        when(
                mapper.toResponse(any(Cliente.class))
        ).thenReturn(response);

        ClienteResponse result =
                service.actualizarCliente(
                        "CLI001",
                        request
                );

        assertEquals(
                "Nombre Nuevo",
                result.getNombre()
        );
    }

    @Test
    void shouldDeleteClientSuccessfully() {

        Cliente cliente =
                new Cliente();

        cliente.setClienteId("CLI001");

        when(
                repository.findByClienteId(
                        "CLI001"
                )
        ).thenReturn(
                Optional.of(cliente)
        );

        service.eliminarCliente("CLI001");

        verify(repository)
                .delete(cliente);
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistingClient() {

        when(
                repository.findByClienteId(
                        "CLI001"
                )
        ).thenReturn(
                Optional.empty()
        );

        assertThrows(
                ClienteNotFoundException.class,
                () -> service.eliminarCliente("CLI001")
        );
    }
}