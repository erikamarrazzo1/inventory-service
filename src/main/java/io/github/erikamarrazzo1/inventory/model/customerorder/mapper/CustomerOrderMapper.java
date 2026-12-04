package io.github.erikamarrazzo1.inventory.model.customerorder.mapper;

import io.github.erikamarrazzo1.inventory.model.customerorder.CustomerOrder;
import io.github.erikamarrazzo1.inventory.model.customerorder.CustomerOrderStatus;
import io.github.erikamarrazzo1.inventory.model.customerorder.dto.CustomerOrderDto;
import io.github.erikamarrazzo1.inventory.model.customerorderproduct.CustomerOrderProduct;
import io.github.erikamarrazzo1.inventory.model.customerorderproduct.CustomerOrderProductId;
import io.github.erikamarrazzo1.inventory.model.product.Product;
import io.github.erikamarrazzo1.inventory.util.UUIDUtils;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class CustomerOrderMapper {

    private final static int ORDER_NUMBER_LENGTH = 12;

    public CustomerOrder createCustomerOrderEntity(List<CustomerOrderDto.CustomerOrderProductDto> orderedProducts) {
        CustomerOrder customerOrder = new CustomerOrder();
        customerOrder.setOrderNumber(UUIDUtils.generateID(ORDER_NUMBER_LENGTH));

        BigDecimal totalAmount = orderedProducts.stream()
                .map(CustomerOrderDto.CustomerOrderProductDto::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        customerOrder.setStatus(CustomerOrderStatus.PENDING);
        customerOrder.setTotalAmount(totalAmount);
        customerOrder.setTotalProductsQuantity((long) orderedProducts.size());

        return customerOrder;
    }

    public CustomerOrder createCustomerOrderProducts(List<CustomerOrderDto.CustomerOrderProductDto> orderedProducts, CustomerOrder customerOrder) {
        List<CustomerOrderProduct> customerOrderProducts = new ArrayList<>();
        for (CustomerOrderDto.CustomerOrderProductDto customerOrderProductDto : orderedProducts) {
            CustomerOrderProduct customerOrderProduct = new CustomerOrderProduct();

            CustomerOrderProductId customerOrderProductId = new CustomerOrderProductId();
            customerOrderProductId.setProductId(customerOrderProductDto.getId());
            customerOrderProductId.setCustomerOrderId(customerOrder.getId());

            customerOrderProduct.setCustomerOrder(customerOrder);
            Product product = new Product();
            product.setId(customerOrderProductDto.getId());
            customerOrderProduct.setProduct(product);

            customerOrderProduct.setProductOrderedQuantity(customerOrderProductDto.getOrderedQuantity());
            customerOrderProduct.setTotalAmount(customerOrderProductDto.getTotalAmount());
            customerOrderProduct.setId(customerOrderProductId);
            customerOrderProducts.add(customerOrderProduct);
        }
        customerOrder.setCustomerOrderProducts(customerOrderProducts);
        return customerOrder;
    }

    public CustomerOrder partialUpdate(CustomerOrderDto dto, CustomerOrder entity) {
        entity.setTotalProductsQuantity(dto.getTotalProductsQuantity());
        entity.setTotalAmount(dto.getTotalAmount());

        if (dto.getStatus() != null) {
            entity.setStatus(CustomerOrderStatus.valueOf(dto.getStatus()));
        }

        List<CustomerOrderProduct> partialUpdateCustomerOrderProducts = new ArrayList<>();
        if (dto.getProducts() != null) {
            for (CustomerOrderDto.CustomerOrderProductDto customerOrderProductDto : dto.getProducts()) {
                CustomerOrderProduct customerOrderProduct = new CustomerOrderProduct();
                customerOrderProduct.setProductOrderedQuantity(customerOrderProductDto.getOrderedQuantity());
                customerOrderProduct.setTotalAmount(dto.getTotalAmount());
                partialUpdateCustomerOrderProducts.add(customerOrderProduct);
            }
            entity.setCustomerOrderProducts(partialUpdateCustomerOrderProducts);
        }

        return entity;
    }

    public CustomerOrderDto toDto(CustomerOrder customerOrder) {
        CustomerOrderDto customerOrderDto = new CustomerOrderDto();
        customerOrderDto.setOrderNumber(customerOrder.getOrderNumber());
        customerOrderDto.setStatus(customerOrder.getStatus().toString());
        customerOrderDto.setTotalAmount(customerOrder.getTotalAmount());
        customerOrderDto.setOrderCreatedAt(customerOrder.getCreateDateTime());
        customerOrderDto.setTotalProductsQuantity(customerOrder.getTotalProductsQuantity());

        List<CustomerOrderDto.CustomerOrderProductDto> products = getProductDtos(customerOrder);

        customerOrderDto.setProducts(products);
        return customerOrderDto;
    }

    private static List<CustomerOrderDto.CustomerOrderProductDto> getProductDtos(CustomerOrder customerOrder) {
        List<CustomerOrderDto.CustomerOrderProductDto> products = new ArrayList<>();

        for (CustomerOrderProduct customerOrderProduct : customerOrder.getCustomerOrderProducts()) {
            CustomerOrderDto.CustomerOrderProductDto customerOrderProductDto = new CustomerOrderDto.CustomerOrderProductDto();
            customerOrderProductDto.setId(customerOrderProduct.getProduct().getId());
            customerOrderProductDto.setProductNumber(customerOrderProduct.getProduct().getProductNumber());
            customerOrderProductDto.setName(customerOrderProduct.getProduct().getName());
            customerOrderProductDto.setOrderedQuantity(customerOrderProduct.getProductOrderedQuantity());
            customerOrderProductDto.setTotalAmount(customerOrderProduct.getTotalAmount());

            products.add(customerOrderProductDto);
        }
        return products;
    }
}
