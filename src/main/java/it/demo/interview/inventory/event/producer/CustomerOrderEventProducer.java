package it.demo.interview.inventory.event.producer;

import it.demo.interview.inventory.model.customerorder.CustomerOrder;
import it.demo.interview.inventory.model.customerorder.dto.CustomerOrderDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import static it.demo.interview.inventory.config.EventExchangeConfig.CUSTOMER_ORDERS_EXCHANGE;
import static it.demo.interview.inventory.config.EventExchangeConfig.CUSTOMER_ORDERS_ROUTING_KEY;

@Component
@Slf4j
public class CustomerOrderEventProducer {

    private final RabbitTemplate rabbitTemplate;

    public CustomerOrderEventProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendCustomerOrderCreate(CustomerOrderDto message) {
        log.debug("Sending customer order creation event: {}", message.getOrderNumber());
        rabbitTemplate.convertAndSend(CUSTOMER_ORDERS_EXCHANGE, CUSTOMER_ORDERS_ROUTING_KEY, message);
    }
}


