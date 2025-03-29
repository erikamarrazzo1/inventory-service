package it.demo.interview.inventory.event.consumer;

import it.demo.interview.inventory.event.message.CustomerOrderEventMessage;
import it.demo.interview.inventory.exception.ProductStockNotAvailableException;
import it.demo.interview.inventory.service.CustomerOrderProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import static it.demo.interview.inventory.config.EventExchangeConfig.CUSTOMER_ORDERS_QUEUE;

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
