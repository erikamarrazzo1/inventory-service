package io.github.erikamarrazzo1.inventory.model.customerorder;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Document(indexName = "customer_order_index")
public class CustomerOrderIndex {

    @Id
    private String orderNumber;

    @Field(type = FieldType.Date, format = DateFormat.date, pattern = "yyyy-MM-dd")
    private LocalDate createDate;

    private Long totalProductsQuantity;

    private BigDecimal totalAmount;

    private String status;

    private List<ProductIndex> products;

    @Getter
    @Setter
    public static class ProductIndex {

        private Long id;

        private String productNumber;

        private String name;

        private Long orderedProductsQuantity;

        private BigDecimal totalAmount;
    }
}
