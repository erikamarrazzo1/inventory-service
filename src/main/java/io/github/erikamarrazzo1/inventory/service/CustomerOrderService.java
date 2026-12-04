package io.github.erikamarrazzo1.inventory.service;

import io.github.erikamarrazzo1.inventory.event.message.CustomerOrderEventMessage;
import io.github.erikamarrazzo1.inventory.event.producer.CustomerOrderEventProducer;
import io.github.erikamarrazzo1.inventory.model.customerorder.CustomerOrder;
import io.github.erikamarrazzo1.inventory.model.customerorder.dto.CustomerOrderDto;
import io.github.erikamarrazzo1.inventory.model.customerorder.mapper.CustomerOrderMapper;
import io.github.erikamarrazzo1.inventory.repository.CustomerOrderRepository;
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

    public CustomerOrder create(List<CustomerOrderDto.CustomerOrderProductDto> orderedProducts) {
        log.info("Creating new customer order...");
        CustomerOrder customerOrder = customerOrderMapper.createCustomerOrderEntity(orderedProducts);
        customerOrder = createOrUpdateCustomerOrder(customerOrder);
        return customerOrder;
    }

    @Transactional
    public CustomerOrderDto update(String orderNumber, CustomerOrderDto customerOrderDto) {
        log.info("Updating customer order with order number: {}...", customerOrderDto.getOrderNumber());
        Optional<CustomerOrder> customerOrder = customerOrderRepository.findByOrderNumber(orderNumber);
        Assert.isTrue(customerOrder.isPresent(), "Customer order not found.");
        CustomerOrder customerOrderUpdate = customerOrderMapper.partialUpdate(customerOrderDto, customerOrder.get());
        customerOrderUpdate = createOrUpdateCustomerOrder(customerOrderUpdate);
        customerOrderIndexService.indexOrder(customerOrderUpdate);
        return customerOrderMapper.toDto(customerOrderUpdate);
    }

    private CustomerOrder createOrUpdateCustomerOrder(CustomerOrder customerOrder) {
        log.info("Saving customer order into database...");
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
    public CustomerOrderDto saveAndIndex(List<CustomerOrderDto.CustomerOrderProductDto> orderedProducts) {
        log.info("Saving request of a customer order...");

        // save the customer order
        CustomerOrder customerOrder = create(orderedProducts);

        // save products related to the customer order
        customerOrder = customerOrderMapper.createCustomerOrderProducts(orderedProducts, customerOrder);
        customerOrder = createOrUpdateCustomerOrder(customerOrder);
        log.info("Order with number {} saved in database successfully.", customerOrder.getOrderNumber());

        // put in the queue to process asynchronously
        CustomerOrderEventMessage customerOrderEventMessage = new CustomerOrderEventMessage(customerOrder.getOrderNumber());
        customerOrderEventProducer.sendCustomerOrderCreate(customerOrderEventMessage);

        // save customer order to elasticsearch index
        customerOrderIndexService.indexOrder(customerOrder);

        return customerOrderMapper.toDto(customerOrder);
    }

    @Transactional
    public void deleteByOrderNumber(String orderNumber) {
        customerOrderRepository.deleteByOrderNumber(orderNumber);
        customerOrderIndexService.deleteFromIndex(orderNumber);
    }
}
