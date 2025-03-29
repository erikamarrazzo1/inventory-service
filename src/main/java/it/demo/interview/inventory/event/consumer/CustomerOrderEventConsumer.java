package it.demo.interview.inventory.event.consumer;

import org.springframework.amqp.core.Message;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.io.IOException;

import static it.demo.interview.inventory.config.EventExchangeConfig.CUSTOMER_ORDERS_QUEUE;

@Component
@Slf4j
public class CustomerOrderEventConsumer {

    @RabbitListener(queues = CUSTOMER_ORDERS_QUEUE)
    public void receiveOrder(Message message) throws IOException {
        try {
            log.error("Errore nell'elaborazione di! Trigger retry...");
            throw new RuntimeException("Errore nel messaggio!");
        } catch (Exception e) {
            log.error("Errore nell'elaborazione, rilancio l'eccezione per il retry", e);
            throw e;
        }
    }
}
