package com.bank.clientes.infrastructure.messaging.producer;


import com.bank.clientes.infrastructure.config.RabbitConfig;
import com.bank.clientes.infrastructure.messaging.event.ClienteCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ClienteEventProducer {

    private final RabbitTemplate rabbitTemplate;

    public void publishClienteCreated(
            ClienteCreatedEvent event) {

        rabbitTemplate.convertAndSend(
                RabbitConfig.EXCHANGE,
                RabbitConfig.CLIENT_CREATED_ROUTING_KEY,
                event
        );

        log.info(
                "Evento CLIENT_CREATED publicado {}",
                event.getClienteId()
        );
    }

}
