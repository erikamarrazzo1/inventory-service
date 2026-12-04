package io.github.erikamarrazzo1.inventory.event;

import io.github.erikamarrazzo1.inventory.event.message.CustomerOrderEventMessage;
import io.github.erikamarrazzo1.inventory.event.producer.CustomerOrderEventProducer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import static io.github.erikamarrazzo1.inventory.config.EventExchangeConfig.CUSTOMER_ORDERS_EXCHANGE;
import static io.github.erikamarrazzo1.inventory.config.EventExchangeConfig.CUSTOMER_ORDERS_ROUTING_KEY;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MockitoExtension.class)
public class CustomerOrderEventProducerTest {

    @Mock
    private RabbitTemplate rabbitTemplate;

    @InjectMocks
    private CustomerOrderEventProducer customerOrderEventProducer;

    private CustomerOrderEventMessage customerOrderEventMessage;

    @BeforeEach
    public void setUp() {
        customerOrderEventMessage = new CustomerOrderEventMessage();
        customerOrderEventMessage.setOrderNumber("ORDER123");
    }

    @Test
    void testSendCustomerOrderCreate() {
        customerOrderEventProducer.sendCustomerOrderCreate(customerOrderEventMessage);

        verify(rabbitTemplate, times(1)).convertAndSend(
                eq(CUSTOMER_ORDERS_EXCHANGE),
                eq(CUSTOMER_ORDERS_ROUTING_KEY),
                any(CustomerOrderEventMessage.class)
        );
    }
}
