package it.demo.interview.inventory.model.customerorder;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Document(indexName = "customer_order")
public class CustomerOrderIndex {

    @Id
    private String orderNumber;

    // @Field(type = FieldType.Date, format = DateFormat.epoch_millis)
    //private LocalDateTime createDateTime;

    //@Field(type = FieldType.Date, format = DateFormat.epoch_millis)
    //private LocalDateTime lastModifiedDateTime;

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
