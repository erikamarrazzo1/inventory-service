package io.github.erikamarrazzo1.inventory.model.product.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {

    private Long id;

    private String productNumber;

    private String name;

    private LocalDateTime createDateTime;

    private Long productCategoryId;

    private Long availableStock;

    private BigDecimal price;

}
