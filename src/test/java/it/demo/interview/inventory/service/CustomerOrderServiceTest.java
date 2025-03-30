package it.demo.interview.inventory.service;

import it.demo.interview.inventory.event.producer.CustomerOrderEventProducer;
import it.demo.interview.inventory.model.customerorder.CustomerOrder;
import it.demo.interview.inventory.model.customerorder.dto.CustomerOrderDto;
import it.demo.interview.inventory.model.customerorder.mapper.CustomerOrderMapper;
import it.demo.interview.inventory.model.product.dto.ProductDto;
import it.demo.interview.inventory.repository.CustomerOrderRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.testcontainers.elasticsearch.ElasticsearchContainer;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerOrderServiceTest {

    @InjectMocks
    private CustomerOrderService customerOrderService;

    @Mock
    private CustomerOrderRepository customerOrderRepository;

    @Mock
    private CustomerOrderMapper customerOrderMapper;

    @Mock
    private CustomerOrderIndexService customerOrderIndexService;

    @Mock
    private CustomerOrderEventProducer customerOrderEventProducer;

    private List<CustomerOrderDto.ProductDto> productList;

    @BeforeEach
    void setUp() {
        productList = new ArrayList<>();
    }

    @Test
    void testCreate() {
        CustomerOrder mockOrder = mock(CustomerOrder.class);
        when(customerOrderMapper.createCustomerOrderEntity(productList)).thenReturn(mockOrder);
        when(customerOrderRepository.save(mockOrder)).thenReturn(mockOrder);

        CustomerOrder createdOrder = customerOrderService.create(productList);

        Assertions.assertNotNull(createdOrder);
        verify(customerOrderRepository, times(1)).save(mockOrder);
    }

    @Test
    void testUpdate() {
        String orderNumber = "ORD123";
        CustomerOrderDto customerOrderDto = new CustomerOrderDto();
        customerOrderDto.setOrderNumber(orderNumber);
        CustomerOrder existingOrder = mock(CustomerOrder.class);
        when(customerOrderRepository.findByOrderNumber(orderNumber)).thenReturn(Optional.of(existingOrder));
        when(customerOrderMapper.partialUpdate(customerOrderDto, existingOrder)).thenReturn(existingOrder);
        when(customerOrderRepository.save(existingOrder)).thenReturn(existingOrder);

        customerOrderService.update(orderNumber, customerOrderDto);

        verify(customerOrderRepository, times(1)).save(existingOrder);
    }

    @Test
    void testSaveAndIndex() {
        List<CustomerOrderDto.ProductDto> orderedProducts = new ArrayList<>();
        CustomerOrder mockOrder = mock(CustomerOrder.class);
        when(customerOrderMapper.createCustomerOrderEntity(orderedProducts)).thenReturn(mockOrder);
        when(customerOrderMapper.createCustomerOrderProducts(orderedProducts, mockOrder)).thenReturn(mockOrder);
        when(customerOrderRepository.save(mockOrder)).thenReturn(mockOrder);
        when(customerOrderMapper.toDto(mockOrder)).thenReturn(new CustomerOrderDto());

        doNothing().when(customerOrderIndexService).indexOrder(mockOrder);
        doNothing().when(customerOrderEventProducer).sendCustomerOrderCreate(any());

        CustomerOrderDto createdAndIndexedCustomerOrder = customerOrderService.saveAndIndex(orderedProducts);

        Assertions.assertNotNull(createdAndIndexedCustomerOrder);
        verify(customerOrderRepository, times(2)).save(mockOrder);
        verify(customerOrderEventProducer, times(1)).sendCustomerOrderCreate(any());
        verify(customerOrderIndexService, times(1)).indexOrder(mockOrder);
    }

    @Test
    void testDeleteByOrderNumber() {
        String orderNumber = "ORD123";

        customerOrderService.deleteByOrderNumber(orderNumber);

        verify(customerOrderRepository, times(1)).deleteByOrderNumber(orderNumber);
        verify(customerOrderIndexService, times(1)).deleteFromIndex(orderNumber);
    }

    @Test
    void testGetByOrderNumber() {
        String orderNumber = "ORD123";
        CustomerOrder mockOrder = mock(CustomerOrder.class);
        CustomerOrderDto mockOrderDto = mock(CustomerOrderDto.class);
        when(customerOrderRepository.findByOrderNumber(orderNumber)).thenReturn(Optional.of(mockOrder));
        when(customerOrderMapper.toDto(mockOrder)).thenReturn(mockOrderDto);

        Optional<CustomerOrderDto> customerOrder = customerOrderService.getByOrderNumber(orderNumber);

        Assertions.assertTrue(customerOrder.isPresent());
        verify(customerOrderRepository, times(1)).findByOrderNumber(orderNumber);
    }

    @Test
    void testUpdateOrderNotFound() {
        String orderNumber = "ORD123";
        CustomerOrderDto customerOrderDto = new CustomerOrderDto();
        when(customerOrderRepository.findByOrderNumber(orderNumber)).thenReturn(Optional.empty());

        try {
            customerOrderService.update(orderNumber, customerOrderDto);
        } catch (IllegalArgumentException e) {
            Assertions.assertTrue(e.getMessage().contains("Customer order not found."));
        }

        verify(customerOrderRepository, times(1)).findByOrderNumber(orderNumber);
    }


}