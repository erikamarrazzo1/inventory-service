package io.github.erikamarrazzo1.inventory.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EventExchangeConfig {

    public static final String CUSTOMER_ORDERS_QUEUE = "customer.orders.queue";
    public static final String CUSTOMER_ORDERS_EXCHANGE = "customer.orders.exchange";
    public static final String CUSTOMER_ORDERS_ROUTING_KEY = "customer.orders.routing.key";

    @Bean
    public Queue customerOrderQueue() {
        return QueueBuilder.durable(CUSTOMER_ORDERS_QUEUE).build();
    }

    @Bean
    public DirectExchange customerOrdersExchange() {
        return new DirectExchange(CUSTOMER_ORDERS_EXCHANGE);
    }

    @Bean
    public Binding customerOrdersBinding() {
        return BindingBuilder.bind(customerOrderQueue()).to(customerOrdersExchange()).with(CUSTOMER_ORDERS_ROUTING_KEY);
    }

}

