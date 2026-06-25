package com.bank.clientes.infrastructure.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String EXCHANGE = "bank.exchange";

    public static final String CLIENT_CREATED_QUEUE =
            "cliente.created.queue";

    public static final String CLIENT_CREATED_ROUTING_KEY =
            "cliente.created";

    @Bean
    public TopicExchange bankExchange() {
        return new TopicExchange(EXCHANGE);
    }

    @Bean
    public Queue clientCreatedQueue() {
        return new Queue(CLIENT_CREATED_QUEUE);
    }

    @Bean
    public Binding clientCreatedBinding(
            Queue clientCreatedQueue,
            TopicExchange bankExchange) {

        return BindingBuilder
                .bind(clientCreatedQueue)
                .to(bankExchange)
                .with(CLIENT_CREATED_ROUTING_KEY);
    }

    @Bean
    public Jackson2JsonMessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

}
