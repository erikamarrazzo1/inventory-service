package it.demo.interview.inventory.model.customerorderproduct;

import it.demo.interview.inventory.model.customerorder.CustomerOrder;
import it.demo.interview.inventory.model.product.Product;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "customer_order_product")
@Getter
@Setter
@ToString
public class CustomerOrderProduct implements Serializable {

    @EmbeddedId
    private CustomerOrderProductId id;

    @ManyToOne
    @MapsId("customerOrderId")
    @JoinColumn(name = "customer_order_id")
    private CustomerOrder customerOrder;

    @ManyToOne
    @MapsId("productId")
    @JoinColumn(name = "product_id")
    private Product product;

    @Column(nullable = false)
    private Long productOrderedQuantity;

    private BigDecimal totalAmount;

    public Long getProductAvailableStock() {
        return product.getAvailableStock();
    }

    public String getProductNumber() {
        return product.getProductNumber();
    }

    public String getCustomerOrderNumber() {
        return customerOrder.getOrderNumber();
    }

}
