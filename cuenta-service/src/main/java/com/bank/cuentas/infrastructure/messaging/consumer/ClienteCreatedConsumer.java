package com.bank.cuentas.infrastructure.messaging.consumer;


import com.bank.cuentas.domain.model.ClienteSnapshot;
import com.bank.cuentas.domain.repository.ClienteSnapshotRepository;
import com.bank.cuentas.infrastructure.config.RabbitConfig;
import com.bank.cuentas.infrastructure.messaging.event.ClienteCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ClienteCreatedConsumer {

    private final ClienteSnapshotRepository repository;

    @RabbitListener(
            queues = RabbitConfig.CLIENT_CREATED_QUEUE
    )
    public void consume(
            ClienteCreatedEvent event) {

        log.info(
                "Evento recibido {}",
                event.getClienteId()
        );

        if (repository.existsByClienteId(
                event.getClienteId())) {

            log.info(
                    "Cliente ya sincronizado {}",
                    event.getClienteId()
            );

            return;
        }

        ClienteSnapshot cliente =
                new ClienteSnapshot();

        cliente.setClienteId(
                event.getClienteId());

        cliente.setNombre(
                event.getNombre());

        cliente.setIdentificacion(
                event.getIdentificacion());

        cliente.setEstado(
                event.getEstado());

        repository.save(cliente);

        log.info(
                "Cliente sincronizado {}",
                event.getClienteId()
        );
    }

}
