package it.demo.interview.inventory.model.customerorder.mapper;

import it.demo.interview.inventory.model.customerorder.CustomerOrder;
import it.demo.interview.inventory.model.customerorder.CustomerOrderStatus;
import it.demo.interview.inventory.model.customerorder.dto.CustomerOrderDto;
import it.demo.interview.inventory.model.customerorderproduct.CustomerOrderProduct;
import it.demo.interview.inventory.model.customerorderproduct.CustomerOrderProductId;
import it.demo.interview.inventory.model.product.Product;
import it.demo.interview.inventory.model.product.dto.ProductDto;
import it.demo.interview.inventory.util.UUIDUtils;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class CustomerOrderMapper {

    private final static int ORDER_NUMBER_LENGTH = 12;

    public CustomerOrder createCustomerOrderEntity(List<CustomerOrderDto.ProductDto> orderedProducts) {
        CustomerOrder customerOrder = new CustomerOrder();
        customerOrder.setOrderNumber(UUIDUtils.generateID(ORDER_NUMBER_LENGTH));

        BigDecimal totalAmount = orderedProducts.stream()
                .map(CustomerOrderDto.ProductDto::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        customerOrder.setStatus(CustomerOrderStatus.PENDING);
        customerOrder.setTotalAmount(totalAmount);
        customerOrder.setTotalProductsQuantity((long) orderedProducts.size());

        return customerOrder;
    }

    public CustomerOrder createCustomerOrderProducts(List<CustomerOrderDto.ProductDto> orderedProducts, CustomerOrder customerOrder) {
        List<CustomerOrderProduct> customerOrderProducts = new ArrayList<>();
        for (CustomerOrderDto.ProductDto productDto : orderedProducts) {
            CustomerOrderProduct customerOrderProduct = new CustomerOrderProduct();

            CustomerOrderProductId customerOrderProductId = new CustomerOrderProductId();
            customerOrderProductId.setProductId(productDto.getId());
            customerOrderProductId.setCustomerOrderId(customerOrder.getId());

            customerOrderProduct.setCustomerOrder(customerOrder);
            Product product = new Product();
            product.setId(productDto.getId());
            customerOrderProduct.setProduct(product);

            customerOrderProduct.setProductOrderedQuantity(productDto.getOrderedQuantity());
            customerOrderProduct.setTotalAmount(productDto.getTotalAmount());
            customerOrderProduct.setId(customerOrderProductId);
            customerOrderProducts.add(customerOrderProduct);
        }
        customerOrder.setCustomerOrderProducts(customerOrderProducts);
        return customerOrder;
    }

    public CustomerOrder partialUpdate(CustomerOrderDto dto, CustomerOrder entity) {
        entity.setTotalProductsQuantity(dto.getTotalProductsQuantity());
        entity.setTotalAmount(dto.getTotalAmount());
        entity.setStatus(CustomerOrderStatus.valueOf(dto.getStatus()));

        List<CustomerOrderProduct> partialUpdateCustomerOrderProducts = new ArrayList<>();
        for (CustomerOrderDto.ProductDto productDto : dto.getProducts()) {
            CustomerOrderProduct customerOrderProduct = new CustomerOrderProduct();
            customerOrderProduct.setProductOrderedQuantity(productDto.getOrderedQuantity());
            customerOrderProduct.setTotalAmount(dto.getTotalAmount());
            partialUpdateCustomerOrderProducts.add(customerOrderProduct);
        }

        entity.setCustomerOrderProducts(partialUpdateCustomerOrderProducts);
        return entity;
    }

    public CustomerOrderDto toDto(CustomerOrder customerOrder) {
        CustomerOrderDto customerOrderDto = new CustomerOrderDto();
        customerOrderDto.setOrderNumber(customerOrder.getOrderNumber());
        customerOrderDto.setStatus(customerOrder.getStatus().name());
        customerOrderDto.setTotalAmount(customerOrder.getTotalAmount());
        customerOrderDto.setOrderCreatedAt(customerOrder.getCreateDateTime());
        customerOrderDto.setTotalProductsQuantity(customerOrder.getTotalProductsQuantity());

        List<CustomerOrderDto.ProductDto> products = getProductDtos(customerOrder);

        customerOrderDto.setProducts(products);
        return customerOrderDto;
    }

    private static List<CustomerOrderDto.ProductDto> getProductDtos(CustomerOrder customerOrder) {
        List<CustomerOrderDto.ProductDto> products = new ArrayList<>();

        for (CustomerOrderProduct customerOrderProduct : customerOrder.getCustomerOrderProducts()) {
            CustomerOrderDto.ProductDto productDto = new CustomerOrderDto.ProductDto();
            productDto.setId(customerOrderProduct.getProduct().getId());
            productDto.setProductNumber(customerOrderProduct.getProduct().getProductNumber());
            productDto.setName(customerOrderProduct.getProduct().getName());
            productDto.setOrderedQuantity(customerOrderProduct.getProductOrderedQuantity());
            productDto.setTotalAmount(customerOrderProduct.getTotalAmount());

            products.add(productDto);
        }
        return products;
    }
}
