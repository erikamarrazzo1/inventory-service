package io.github.erikamarrazzo1.inventory.event;

import io.github.erikamarrazzo1.inventory.event.consumer.CustomerOrderEventConsumer;
import io.github.erikamarrazzo1.inventory.event.message.CustomerOrderEventMessage;
import io.github.erikamarrazzo1.inventory.exception.ProductStockNotAvailableException;
import io.github.erikamarrazzo1.inventory.service.CustomerOrderProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MockitoExtension.class)
public class CustomerOrderEventConsumerTest {

    @Mock
    private CustomerOrderProductService customerOrderProductService;

    @InjectMocks
    private CustomerOrderEventConsumer customerOrderEventConsumer;

    private CustomerOrderEventMessage customerOrderEventMessage;

    @BeforeEach
    public void setUp() {
        customerOrderEventMessage = new CustomerOrderEventMessage();
        customerOrderEventMessage.setOrderNumber("ORDER123");
    }

    @Test
    void testReceiveCustomerOrderCreated_Success() {
        when(customerOrderProductService.processCustomerOrder("ORDER123")).thenReturn(true);
        customerOrderEventConsumer.receiveCustomerOrderCreated(customerOrderEventMessage);
        verify(customerOrderProductService, times(1)).processCustomerOrder("ORDER123");
    }

    @Test
    void testReceiveCustomerOrderCreated_Failure() {
        when(customerOrderProductService.processCustomerOrder("ORDER123")).thenReturn(false);
        ProductStockNotAvailableException exception = Assertions.assertThrows(ProductStockNotAvailableException.class, () -> {
            customerOrderEventConsumer.receiveCustomerOrderCreated(customerOrderEventMessage);
        });

        Assertions.assertTrue(exception.getMessage().contains("The customer order ORDER123 cannot be finalized."));

        verify(customerOrderProductService, times(1)).processCustomerOrder("ORDER123");
    }
}
