package it.demo.interview.inventory.service;

import it.demo.interview.inventory.model.customerorder.CustomerOrder;
import it.demo.interview.inventory.model.customerorder.dto.CustomerOrderDto;
import it.demo.interview.inventory.model.customerorder.mapper.CustomerOrderMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.*;

class CustomerCustomerOrderServiceTest {

    @Mock
    private CustomerOrderMapper customerOrderMapper;

    @InjectMocks
    private CustomerOrderService customerOrderService;

    private CustomerOrderDto customerOrderDto;
    private CustomerOrder customerOrder;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        customerOrderDto = new CustomerOrderDto();
        customerOrderDto.setOrderNumber("INVTR00001");
        customerOrderDto.setTotalAmount(BigDecimal.valueOf(10.0));
        customerOrderDto.setTotalProductsQuantity(2L);

        CustomerOrderDto.ProductDto product1 = new CustomerOrderDto.ProductDto();
        product1.setProductId(1L);
        CustomerOrderDto.ProductDto product2 = new CustomerOrderDto.ProductDto();
        product1.setProductId(1L);

        List<CustomerOrderDto.ProductDto> products = List.of(product1, product2);
        customerOrderDto.setProducts(products);

        customerOrder = new CustomerOrder();
        customerOrder.setOrderNumber("INVTR00001");
        customerOrder.setTotalAmount(BigDecimal.valueOf(10.0));
        customerOrder.setTotalProductsQuantity(2L);
    }

    @Test
    @Transactional
    void testSaveAndIndexOrder() {
        when(customerOrderMapper.toEntity(customerOrderDto)).thenReturn(customerOrder);
        customerOrderService.saveAndIndexOrder(customerOrder);

        verify(customerOrderMapper).toEntity(customerOrderDto);
        verify(customerOrderService).createOrUpdateOrder(customerOrder);
        verify(customerOrderService).indexOrder(customerOrder);

        verify(customerOrderMapper, times(1)).toEntity(customerOrderDto);
        verify(customerOrderService, times(1)).createOrUpdateOrder(customerOrder);
        verify(customerOrderService, times(1)).indexOrder(customerOrder);
    }
}
