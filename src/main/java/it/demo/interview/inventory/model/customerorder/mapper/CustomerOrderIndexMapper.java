package it.demo.interview.inventory.model.customerorder.mapper;

import it.demo.interview.inventory.model.customerorder.CustomerOrder;
import it.demo.interview.inventory.model.customerorder.CustomerOrderIndex;
import it.demo.interview.inventory.model.customerorder.dto.CustomerOrderDto;
import it.demo.interview.inventory.model.customerorderproduct.CustomerOrderProduct;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class CustomerOrderIndexMapper {

    public CustomerOrderIndex toOrderIndex(CustomerOrder customerOrder) {
        CustomerOrderIndex customerOrderIndex = new CustomerOrderIndex();

        customerOrderIndex.setOrderNumber(customerOrder.getOrderNumber());
        customerOrderIndex.setCreateDate(LocalDate.from(customerOrder.getCreateDateTime()));
        customerOrderIndex.setTotalProductsQuantity(customerOrder.getTotalProductsQuantity());
        customerOrderIndex.setTotalAmount(customerOrder.getTotalAmount());
        customerOrderIndex.setStatus(customerOrder.getStatus().name());

        List<CustomerOrderIndex.ProductIndex> productIndexes = toProductsIndex(customerOrder);

        customerOrderIndex.setProducts(productIndexes);
        return customerOrderIndex;
    }

    public CustomerOrderDto toCustomerOrderDto(CustomerOrderIndex index) {
        CustomerOrderDto customerOrderDto = new CustomerOrderDto();
        customerOrderDto.setOrderNumber(index.getOrderNumber());
        customerOrderDto.setOrderCreatedAt(index.getCreateDate().atStartOfDay());
        customerOrderDto.setTotalProductsQuantity(index.getTotalProductsQuantity());
        customerOrderDto.setTotalAmount(index.getTotalAmount());
        customerOrderDto.setStatus(index.getStatus());

        List<CustomerOrderDto.ProductDto> productDtos = new ArrayList<>();
        for (CustomerOrderIndex.ProductIndex productIndex : index.getProducts()) {
            CustomerOrderDto.ProductDto productDto = new CustomerOrderDto.ProductDto();
            productDto.setId(productIndex.getId());
            productDto.setName(productIndex.getName());
            productDto.setTotalAmount(productIndex.getTotalAmount());
            productDto.setProductNumber(productIndex.getProductNumber());
            productDto.setOrderedQuantity(productIndex.getOrderedProductsQuantity());
            productDtos.add(productDto);
        }

        customerOrderDto.setProducts(productDtos);
        return customerOrderDto;
    }

    private static List<CustomerOrderIndex.ProductIndex> toProductsIndex(CustomerOrder customerOrder) {
        List<CustomerOrderIndex.ProductIndex> productIndexes = new ArrayList<>();
        for (CustomerOrderProduct customerOrderProduct : customerOrder.getCustomerOrderProducts()) {
            CustomerOrderIndex.ProductIndex productIndex = new CustomerOrderIndex.ProductIndex();
            productIndex.setId(customerOrderProduct.getProduct().getId());
            productIndex.setProductNumber(customerOrderProduct.getProduct().getProductNumber());
            productIndex.setName(customerOrderProduct.getProduct().getName());
            productIndex.setOrderedProductsQuantity(customerOrderProduct.getProductOrderedQuantity());
            productIndex.setTotalAmount(customerOrderProduct.getTotalAmount());

            productIndexes.add(productIndex);
        }
        return productIndexes;
    }
}
