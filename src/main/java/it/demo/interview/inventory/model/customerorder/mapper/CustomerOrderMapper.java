package it.demo.interview.inventory.model.customerorder.mapper;

import it.demo.interview.inventory.model.customerorder.CustomerOrder;
import it.demo.interview.inventory.model.customerorder.dto.CustomerOrderDto;
import it.demo.interview.inventory.model.customerorderproduct.CustomerOrderProduct;
import it.demo.interview.inventory.model.customerorderproduct.CustomerOrderProductId;
import it.demo.interview.inventory.model.product.Product;
import it.demo.interview.inventory.model.product.dto.ProductDto;
import it.demo.interview.inventory.utils.UUIDUtils;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class CustomerOrderMapper {

    public CustomerOrder createCustomerOrderEntity(List<ProductDto> orderedProducts) {
        CustomerOrder customerOrder = new CustomerOrder();
        customerOrder.setOrderNumber(UUIDUtils.generateOrderNumber());

        BigDecimal totalAmount = orderedProducts.stream()
                .map(ProductDto::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        customerOrder.setTotalAmount(totalAmount);
        customerOrder.setTotalProductsQuantity((long) orderedProducts.size());

        return customerOrder;
    }

    public CustomerOrder createCustomerOrderProducts(List<ProductDto> orderedProducts, CustomerOrder customerOrder) {
        List<CustomerOrderProduct> customerOrderProducts = new ArrayList<>();
        for (ProductDto productDto : orderedProducts) {
            CustomerOrderProduct customerOrderProduct = new CustomerOrderProduct();

            CustomerOrderProductId customerOrderProductId = new CustomerOrderProductId();
            customerOrderProductId.setProductId(productDto.getId());
            customerOrderProductId.setCustomerOrderId(customerOrder.getId());

            customerOrderProduct.setCustomerOrder(customerOrder);
            Product product = new Product();
            product.setId(productDto.getId());
            customerOrderProduct.setProduct(product);

            customerOrderProduct.setQuantity(productDto.getQuantity());
            customerOrderProduct.setTotalAmount(productDto.getAmount());
            customerOrderProduct.setId(customerOrderProductId);
            customerOrderProducts.add(customerOrderProduct);
        }
        customerOrder.setCustomerOrderProducts(customerOrderProducts);
        return customerOrder;
    }

    public CustomerOrder partialUpdate(CustomerOrderDto dto, CustomerOrder entity) {
        CustomerOrder partialUpdateCustomerOrder = new CustomerOrder();
        partialUpdateCustomerOrder.setId(entity.getId());
        partialUpdateCustomerOrder.setOrderNumber(entity.getOrderNumber());

        partialUpdateCustomerOrder.setTotalProductsQuantity(dto.getTotalProductsQuantity());
        partialUpdateCustomerOrder.setTotalAmount(dto.getTotalAmount());

        List<CustomerOrderProduct> partialUpdateCustomerOrderProducts = new ArrayList<>();
        for (CustomerOrderDto.ProductDto productDto : dto.getProducts()) {
            CustomerOrderProduct customerOrderProduct = new CustomerOrderProduct();
            customerOrderProduct.setQuantity(productDto.getQuantity());
            customerOrderProduct.setTotalAmount(dto.getTotalAmount());
            partialUpdateCustomerOrderProducts.add(customerOrderProduct);
        }

        partialUpdateCustomerOrder.setCustomerOrderProducts(partialUpdateCustomerOrderProducts);
        return partialUpdateCustomerOrder;
    }

    public CustomerOrderDto toDto(CustomerOrder customerOrder) {
        CustomerOrderDto customerOrderDto = new CustomerOrderDto();
        customerOrderDto.setOrderNumber(customerOrder.getOrderNumber());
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
            productDto.setProductNumber(customerOrderProduct.getProduct().getProductNumber());
            productDto.setProductName(customerOrderProduct.getProduct().getName());
            productDto.setQuantity(customerOrderProduct.getQuantity());
            productDto.setTotalAmount(customerOrderProduct.getTotalAmount());

            products.add(productDto);
        }
        return products;
    }
}
