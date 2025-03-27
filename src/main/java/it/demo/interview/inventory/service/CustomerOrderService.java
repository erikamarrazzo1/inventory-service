package it.demo.interview.inventory.service;

import it.demo.interview.inventory.model.customerorder.CustomerOrder;
import it.demo.interview.inventory.model.customerorder.CustomerOrderIndex;
import it.demo.interview.inventory.model.customerorder.dto.CustomerOrderDto;
import it.demo.interview.inventory.model.customerorder.mapper.CustomerOrderIndexMapper;
import it.demo.interview.inventory.model.customerorder.mapper.CustomerOrderMapper;
import it.demo.interview.inventory.model.product.dto.ProductDto;
import it.demo.interview.inventory.repository.order.OrderIndexRepository;
import it.demo.interview.inventory.repository.order.OrderRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class CustomerOrderService {

    private final CustomerOrderMapper customerOrderMapper;
    private final OrderRepository orderRepository;
    private final OrderIndexRepository orderIndexRepository;
    private final CustomerOrderIndexMapper customerOrderIndexMapper;

    public CustomerOrderService(CustomerOrderMapper customerOrderMapper,
                                OrderRepository orderRepository,
                                OrderIndexRepository orderIndexRepository,
                                CustomerOrderIndexMapper customerOrderIndexMapper) {
        this.orderRepository = orderRepository;
        this.customerOrderMapper = customerOrderMapper;
        this.orderIndexRepository = orderIndexRepository;
        this.customerOrderIndexMapper = customerOrderIndexMapper;
    }

    public CustomerOrder createOrUpdateOrder(CustomerOrder customerOrder) {
        if (customerOrder.getId() == null) {
            customerOrder.setCreateDateTime(LocalDateTime.now());
        }
        customerOrder.setLastModifiedDateTime(LocalDateTime.now());
        return orderRepository.save(customerOrder);
    }

    public void indexOrder(CustomerOrder customerOrder) {
        log.debug("Creating index of order with number {}...", customerOrder.getOrderNumber());
        CustomerOrderIndex customerOrderIndex = customerOrderIndexMapper.toOrderIndex(customerOrder);
        orderIndexRepository.save(customerOrderIndex);
        log.debug("Order with number {} indexed successfully.", customerOrder.getOrderNumber());
    }

    @Transactional
    public CustomerOrderDto saveAndIndexOrder(List<ProductDto> orderedProducts) {
        log.info("Saving order in database...");
        CustomerOrder customerOrder = customerOrderMapper.createCustomerOrderEntity(orderedProducts);
        customerOrder = createOrUpdateOrder(customerOrder);
        customerOrder = customerOrderMapper.createCustomerOrderProducts(orderedProducts, customerOrder);
        customerOrder = createOrUpdateOrder(customerOrder);
        log.info("Order with number {} saved in database successfully.", customerOrder.getOrderNumber());

        log.info("Indexing order with number {} on elasticsearch...", customerOrder.getOrderNumber());
        indexOrder(customerOrder);
        log.info("Order with number {} indexed successfully.", customerOrder.getOrderNumber());

        return customerOrderMapper.toDto(customerOrder);
    }
}
