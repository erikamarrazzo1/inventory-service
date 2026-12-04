package io.github.erikamarrazzo1.inventory.service;

import io.github.erikamarrazzo1.inventory.model.customerorder.CustomerOrder;
import io.github.erikamarrazzo1.inventory.model.customerorder.CustomerOrderStatus;
import io.github.erikamarrazzo1.inventory.model.customerorderlogerror.dto.CustomerOrderLogErrorDto;
import io.github.erikamarrazzo1.inventory.model.customerorderproduct.CustomerOrderProduct;
import io.github.erikamarrazzo1.inventory.model.product.Product;
import io.github.erikamarrazzo1.inventory.repository.CustomerOrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class CustomerOrderProductServiceTest {

    @InjectMocks
    private CustomerOrderProductService customerOrderProductService;

    @Mock
    private CustomerOrderRepository customerOrderRepository;

    @Mock
    private CustomerOrderLogErrorService customerOrderLogErrorService;

    @Mock
    private CustomerOrderIndexService customerOrderIndexService;

    private CustomerOrder customerOrder;
    private Product product;
    private CustomerOrderProduct customerOrderProduct;

    @BeforeEach
    void setUp() {
        product = new Product();
        product.setProductNumber("P123");
        product.setAvailableStock(10L);

        customerOrderProduct = new CustomerOrderProduct();
        customerOrderProduct.setProduct(product);
        customerOrderProduct.setProductOrderedQuantity(5L);

        customerOrder = new CustomerOrder();
        customerOrder.setOrderNumber("ORDER123");
        customerOrder.setCustomerOrderProducts(List.of(customerOrderProduct));
    }

    @Test
    void testProcessCustomerOrder_Success() {
        when(customerOrderRepository.findByOrderNumber("ORDER123")).thenReturn(Optional.of(customerOrder));
        doNothing().when(customerOrderIndexService).indexOrder(any(CustomerOrder.class));

        boolean result = customerOrderProductService.processCustomerOrder("ORDER123");

        assertTrue(result);
        assertEquals(CustomerOrderStatus.COMPLETED, customerOrder.getStatus());
        assertEquals(5, product.getAvailableStock());
        verify(customerOrderRepository, times(1)).findByOrderNumber("ORDER123");
        verify(customerOrderLogErrorService, times(0)).save(any());
        verify(customerOrderIndexService, times(1)).indexOrder(customerOrder);
    }

    @Test
    void testProcessCustomerOrder_Failure() {
        product.setAvailableStock(2L);
        customerOrderProduct.setProductOrderedQuantity(5L);

        when(customerOrderRepository.findByOrderNumber("ORDER123")).thenReturn(Optional.of(customerOrder));
        doNothing().when(customerOrderLogErrorService).save(any(CustomerOrderLogErrorDto.class));
        doNothing().when(customerOrderIndexService).indexOrder(any(CustomerOrder.class));

        boolean result = customerOrderProductService.processCustomerOrder("ORDER123");

        assertFalse(result);
        assertEquals(CustomerOrderStatus.FAILED, customerOrder.getStatus());
        assertEquals(2, product.getAvailableStock());
        verify(customerOrderRepository, times(1)).findByOrderNumber("ORDER123");
        verify(customerOrderLogErrorService, times(1)).save(any(CustomerOrderLogErrorDto.class));
        verify(customerOrderIndexService, times(1)).indexOrder(customerOrder);
    }

    @Test
    void testProcessCustomerOrder_OrderNotFound() {
        when(customerOrderRepository.findByOrderNumber("ORDER123")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> customerOrderProductService.processCustomerOrder("ORDER123"));

        verify(customerOrderRepository, times(1)).findByOrderNumber("ORDER123");
        verify(customerOrderLogErrorService, times(0)).save(any());
        verify(customerOrderIndexService, times(0)).indexOrder(any());
    }
}
