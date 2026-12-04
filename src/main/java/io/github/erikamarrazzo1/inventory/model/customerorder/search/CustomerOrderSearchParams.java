package io.github.erikamarrazzo1.inventory.model.customerorder.search;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Schema(description = "Search parameters to get customer orders from index.")
public class CustomerOrderSearchParams {

    @Schema(description = "Number of order.", example = "F930C8FEC28B")
    private String orderNumber;

    @Schema(description = "Start date of customer order creation data.", example = "2025-01-01")
    private LocalDate startDate;

    @Schema(description = "End date of customer order creation data.", example = "2025-01-01")
    private LocalDate endDate;

    @Schema(description = "Value of page requested.", example = "0")
    private int page;

    @Schema(description = "Number of order.", example = "F930C8FEC28B")
    private String status;

    @Schema(description = "Number of elements in the page requested.", example = "10")
    private int size;
}
