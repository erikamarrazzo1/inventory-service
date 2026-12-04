package io.github.erikamarrazzo1.inventory.event.producer;

import io.github.erikamarrazzo1.inventory.event.message.CustomerOrderEventMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import static io.github.erikamarrazzo1.inventory.config.EventExchangeConfig.CUSTOMER_ORDERS_EXCHANGE;
import static io.github.erikamarrazzo1.inventory.config.EventExchangeConfig.CUSTOMER_ORDERS_ROUTING_KEY;

@Component
@Slf4j
public class CustomerOrderEventProducer {

    private final RabbitTemplate rabbitTemplate;

    public CustomerOrderEventProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendCustomerOrderCreate(CustomerOrderEventMessage message) {
        log.debug("Sending customer order creation event: {}", message.getOrderNumber());
        rabbitTemplate.convertAndSend(CUSTOMER_ORDERS_EXCHANGE, CUSTOMER_ORDERS_ROUTING_KEY, message);
    }
}


