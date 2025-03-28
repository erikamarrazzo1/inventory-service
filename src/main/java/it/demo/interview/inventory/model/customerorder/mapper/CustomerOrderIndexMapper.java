package it.demo.interview.inventory.model.customerorder.mapper;

import it.demo.interview.inventory.model.customerorder.CustomerOrder;
import it.demo.interview.inventory.model.customerorder.CustomerOrderIndex;
import it.demo.interview.inventory.model.customerorderproduct.CustomerOrderProduct;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CustomerOrderIndexMapper {

    public CustomerOrderIndex toOrderIndex(CustomerOrder customerOrder) {
        CustomerOrderIndex customerOrderIndex = new CustomerOrderIndex();

        customerOrderIndex.setOrderNumber(customerOrder.getOrderNumber());
        //customerOrderIndex.setCreateDateTime(customerOrder.getCreateDateTime());
        customerOrderIndex.setTotalProductsQuantity(customerOrder.getTotalProductsQuantity());
        customerOrderIndex.setTotalAmount(customerOrder.getTotalAmount());

        List<CustomerOrderIndex.ProductIndex> productIndexes = toProductsIndex(customerOrder);

        customerOrderIndex.setProducts(productIndexes);
        return customerOrderIndex;
    }

    private static List<CustomerOrderIndex.ProductIndex> toProductsIndex(CustomerOrder customerOrder) {
        List<CustomerOrderIndex.ProductIndex> productIndexes = new ArrayList<>();
        for (CustomerOrderProduct customerOrderProduct : customerOrder.getCustomerOrderProducts()) {
            CustomerOrderIndex.ProductIndex productIndex = new CustomerOrderIndex.ProductIndex();
            productIndex.setProductNumber(customerOrderProduct.getProduct().getProductNumber());
            productIndex.setProductName(customerOrderProduct.getProduct().getName());
            productIndex.setQuantity(customerOrderProduct.getQuantity());
            productIndex.setTotalAmount(customerOrderProduct.getTotalAmount());

            productIndexes.add(productIndex);
        }
        return productIndexes;
    }
}
