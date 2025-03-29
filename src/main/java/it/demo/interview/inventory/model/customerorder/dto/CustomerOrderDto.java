package it.demo.interview.inventory.model.customerorder.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerOrderDto {

    private String orderNumber;

    private LocalDateTime orderCreatedAt;

    private Long totalProductsQuantity;

    private BigDecimal totalAmount;

    private String status;

    private List<ProductDto> products;

    @Getter
    @Setter
    public static class ProductDto {

        private Long productId;

        private String productNumber;

        private String productName;

        private Long quantity;

        private BigDecimal totalAmount;
    }
}
