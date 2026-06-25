package com.bank.clientes.integration;

import com.bank.clientes.application.dto.ClienteRequest;
import com.bank.clientes.domain.model.Cliente;
import com.bank.clientes.domain.repository.ClienteRepository;
import com.bank.clientes.infrastructure.messaging.producer.ClienteEventProducer;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ClienteControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ClienteRepository repository;

    @MockBean
    private ClienteEventProducer producer;

    @Test
    void crearCliente_debePersistirCliente() throws Exception {

        ClienteRequest request = new ClienteRequest();

        request.setClienteId("cliente001");
        request.setNombre("Juan Carlos Herrera");
        request.setGenero("M");
        request.setEdad(35);
        request.setIdentificacion("123456789");
        request.setDireccion("Calle Principal");
        request.setTelefono("3001234567");
        request.setPassword("1234");
        request.setEstado(true);

        mockMvc.perform(
                        post("/api/clientes")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.clienteId").value("cliente001"))
                .andExpect(jsonPath("$.nombre").value("Juan Carlos Herrera"));

        Cliente cliente = repository
                .findByClienteId("cliente001")
                .orElse(null);

        assertThat(cliente).isNotNull();
        assertThat(cliente.getClienteId()).isEqualTo("cliente001");
        assertThat(cliente.getNombre()).isEqualTo("Juan Carlos Herrera");
        assertThat(cliente.getIdentificacion()).isEqualTo("123456789");
        assertThat(cliente.getEstado()).isTrue();
    }
}