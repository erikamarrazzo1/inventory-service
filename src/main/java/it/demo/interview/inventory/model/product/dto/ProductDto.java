package it.demo.interview.inventory.model.product.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {

    private Long id;

    private String productNumber;

    private String name;

    private Long productCategoryId;

    private Long availableStock;

    private BigDecimal price;

}
