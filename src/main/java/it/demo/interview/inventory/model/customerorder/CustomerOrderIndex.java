package it.demo.interview.inventory.model.customerorder;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Document(indexName = "customer_order")
public class CustomerOrderIndex {

    @Id
    private String orderNumber;

    private LocalDateTime createDateTime;

    private LocalDateTime lastModifiedDateTime;

    private Long totalProductsQuantity;

    private BigDecimal totalAmount;

    private List<ProductIndex> products;

    @Getter
    @Setter
    public static class ProductIndex {

        private String productNumber;

        private String productName;

        private Long quantity;

        private BigDecimal totalAmount;
    }
}
