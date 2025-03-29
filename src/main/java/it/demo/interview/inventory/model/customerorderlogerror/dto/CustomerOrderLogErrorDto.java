package it.demo.interview.inventory.model.customerorderlogerror.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerOrderLogErrorDto {
    private String orderNumber;
    private List<String> errors;
}
