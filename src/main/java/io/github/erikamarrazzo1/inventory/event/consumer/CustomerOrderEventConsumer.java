package io.github.erikamarrazzo1.inventory.event.consumer;

import io.github.erikamarrazzo1.inventory.event.message.CustomerOrderEventMessage;
import io.github.erikamarrazzo1.inventory.exception.ProductStockNotAvailableException;
import io.github.erikamarrazzo1.inventory.service.CustomerOrderProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import static io.github.erikamarrazzo1.inventory.config.EventExchangeConfig.CUSTOMER_ORDERS_QUEUE;

@Component
@Slf4j
public class CustomerOrderEventConsumer {

    private final CustomerOrderProductService customerOrderProductService;

    public CustomerOrderEventConsumer(CustomerOrderProductService customerOrderProductService) {
        this.customerOrderProductService = customerOrderProductService;
    }

    @RabbitListener(queues = CUSTOMER_ORDERS_QUEUE)
    public void receiveCustomerOrderCreated(CustomerOrderEventMessage message) {
        boolean customerOrderFinalized =
                customerOrderProductService.processCustomerOrder(message.getOrderNumber());

        if (!customerOrderFinalized) {
            throw new ProductStockNotAvailableException("The customer order " + message.getOrderNumber() + " cannot be finalized.");
        }
    }


}
