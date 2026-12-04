package io.github.erikamarrazzo1.inventory.model.customerorder.dto;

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

    private List<CustomerOrderProductDto> products;

    @Getter
    @Setter
    public static class CustomerOrderProductDto {

        private Long id;

        private String productNumber;

        private String name;

        private Long orderedQuantity;

        private BigDecimal totalAmount;
    }
}
