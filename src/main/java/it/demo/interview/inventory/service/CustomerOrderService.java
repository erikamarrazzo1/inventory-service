package it.demo.interview.inventory.service;

import it.demo.interview.inventory.event.producer.CustomerOrderEventProducer;
import it.demo.interview.inventory.model.customerorder.CustomerOrder;
import it.demo.interview.inventory.model.customerorder.dto.CustomerOrderDto;
import it.demo.interview.inventory.model.customerorder.mapper.CustomerOrderMapper;
import it.demo.interview.inventory.model.product.dto.ProductDto;
import it.demo.interview.inventory.repository.customerorder.CustomerOrderRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class CustomerOrderService {

    private final CustomerOrderMapper customerOrderMapper;
    private final CustomerOrderRepository customerOrderRepository;
    private final CustomerOrderIndexService customerOrderIndexService;
    private final CustomerOrderEventProducer customerOrderEventProducer;

    public CustomerOrderService(CustomerOrderMapper customerOrderMapper,
                                CustomerOrderRepository customerOrderRepository,
                                CustomerOrderIndexService customerOrderIndexService,
                                CustomerOrderEventProducer customerOrderEventProducer) {
        this.customerOrderRepository = customerOrderRepository;
        this.customerOrderMapper = customerOrderMapper;
        this.customerOrderIndexService = customerOrderIndexService;
        this.customerOrderEventProducer = customerOrderEventProducer;
    }

    public CustomerOrder create(List<ProductDto> orderedProducts) {
        log.info("Creating new customer order...");
        CustomerOrder customerOrder = customerOrderMapper.createCustomerOrderEntity(orderedProducts);
        customerOrder = createOrUpdateCustomerOrder(customerOrder);
        return customerOrder;
    }

    public CustomerOrderDto update(String orderNumber, CustomerOrderDto customerOrderDto) {
        log.info("Updating customer order with order number: {}...", customerOrderDto.getOrderNumber());
        Optional<CustomerOrder> customerOrder = customerOrderRepository.findByOrderNumber(orderNumber);
        Assert.isTrue(customerOrder.isPresent(), "Customer order not found");
        CustomerOrder customerOrderUpdate = customerOrderMapper.partialUpdate(customerOrderDto, customerOrder.get());
        customerOrderUpdate = createOrUpdateCustomerOrder(customerOrderUpdate);
        return customerOrderMapper.toDto(customerOrderUpdate);
    }

    private CustomerOrder createOrUpdateCustomerOrder(CustomerOrder customerOrder) {
        if (customerOrder.getId() == null) {
            customerOrder.setCreateDateTime(LocalDateTime.now());
        }
        customerOrder.setLastModifiedDateTime(LocalDateTime.now());
        return customerOrderRepository.save(customerOrder);
    }

    public Optional<CustomerOrderDto> getByOrderNumber(String orderNumber) {
        return customerOrderRepository.findByOrderNumber(orderNumber).map(customerOrderMapper::toDto);
    }

    @Transactional
    public CustomerOrderDto saveAndIndex(List<ProductDto> orderedProducts) {
        log.info("Saving order in database...");
        CustomerOrder customerOrder = create(orderedProducts);
        customerOrder = customerOrderMapper.createCustomerOrderProducts(orderedProducts, customerOrder);
        customerOrder = createOrUpdateCustomerOrder(customerOrder);

        CustomerOrderDto customerOrderDto = customerOrderMapper.toDto(customerOrder);
        customerOrderEventProducer.sendCustomerOrderCreate(customerOrderDto);
        log.info("Order with number {} saved in database successfully.", customerOrder.getOrderNumber());

        log.info("Indexing order with number {} on elasticsearch...", customerOrder.getOrderNumber());
        customerOrderIndexService.indexOrder(customerOrder);
        log.info("Order with number {} indexed successfully.", customerOrder.getOrderNumber());

        return customerOrderMapper.toDto(customerOrder);
    }

    public void deleteByOrderNumber(String orderNumber) {
        customerOrderRepository.deleteByOrderNumber(orderNumber);
    }
}
