package it.demo.interview.inventory.model.customerorder.search;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class CustomerOrderSearchParams {
    private String orderNumber;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private int page;
    private int size;
}
