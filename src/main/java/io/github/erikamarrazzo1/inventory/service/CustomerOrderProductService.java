package io.github.erikamarrazzo1.inventory.service;

import io.github.erikamarrazzo1.inventory.model.customerorder.CustomerOrder;
import io.github.erikamarrazzo1.inventory.model.customerorder.CustomerOrderStatus;
import io.github.erikamarrazzo1.inventory.model.customerorderlogerror.dto.CustomerOrderLogErrorDto;
import io.github.erikamarrazzo1.inventory.model.customerorderproduct.CustomerOrderProduct;
import io.github.erikamarrazzo1.inventory.model.product.Product;
import io.github.erikamarrazzo1.inventory.repository.CustomerOrderRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static java.time.LocalDateTime.now;

@Service
@Slf4j
public class CustomerOrderProductService {

    private final CustomerOrderRepository customerOrderRepository;
    private final CustomerOrderLogErrorService customerOrderLogErrorService;
    private final CustomerOrderIndexService customerOrderIndexService;

    public CustomerOrderProductService(CustomerOrderRepository customerOrderRepository,
                                       CustomerOrderLogErrorService customerOrderLogErrorService,
                                       CustomerOrderIndexService customerOrderIndexService) {
        this.customerOrderRepository = customerOrderRepository;
        this.customerOrderLogErrorService = customerOrderLogErrorService;
        this.customerOrderIndexService = customerOrderIndexService;
    }

    @Transactional
    public boolean processCustomerOrder(String orderNumber) {
        log.info("Processing order with order number: {}", orderNumber);
        Optional<CustomerOrder> customerOrder = customerOrderRepository.findByOrderNumber(orderNumber);
        Assert.isTrue(customerOrder.isPresent(), "Customer order not found.");

        List<String> customerOrderErrors = new ArrayList<>();

        List<CustomerOrderProduct> customerOrderProducts = customerOrder.get().getCustomerOrderProducts();
        // we place the order only if all products requested have available stock
        boolean canFinalizeOrder = canFinalizeOrder(customerOrderProducts, customerOrderErrors);

        if (canFinalizeOrder) {
            // update the available stock for all products in the customer order
            for (CustomerOrderProduct requestedProduct : customerOrderProducts) {
                Product product = requestedProduct.getProduct();
                product.setAvailableStock(product.getAvailableStock() - requestedProduct.getProductOrderedQuantity());
            }
            // set customer order status to completed
            customerOrder.get().setStatus(CustomerOrderStatus.COMPLETED);
        } else {
            // set customer order status to failed
            customerOrder.get().setStatus(CustomerOrderStatus.FAILED);
            CustomerOrderLogErrorDto customerOrderLogErrorDto = new CustomerOrderLogErrorDto(orderNumber, now(), customerOrderErrors);
            customerOrderLogErrorService.save(customerOrderLogErrorDto);
        }

        // reindex the order to set current status
        customerOrderIndexService.indexOrder(customerOrder.get());

        return canFinalizeOrder;
    }

    private boolean canFinalizeOrder(List<CustomerOrderProduct> customerOrderProducts, List<String> customerOrderErrors) {
        boolean result = true;

        for (CustomerOrderProduct requestedProduct : customerOrderProducts) {
            if (requestedProduct.getProductOrderedQuantity() > requestedProduct.getProductAvailableStock()) {
                log.error("Product {} has not sufficient stock.", requestedProduct.getProductNumber());
                customerOrderErrors.add("Product + " + requestedProduct.getProductNumber() + " has not sufficient stock.");
                result = false;
            }
        }

        return result;
    }
}
