package io.github.erikamarrazzo1.inventory.model.customerorderlogerror.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerOrderLogErrorDto {
    private String orderNumber;
    private LocalDateTime dateTime;
    private List<String> errors;
}
