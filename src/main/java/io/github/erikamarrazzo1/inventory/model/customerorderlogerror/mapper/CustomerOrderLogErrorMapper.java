package io.github.erikamarrazzo1.inventory.model.customerorderlogerror.mapper;

import io.github.erikamarrazzo1.inventory.model.customerorderlogerror.CustomerOrderLogError;
import io.github.erikamarrazzo1.inventory.model.customerorderlogerror.dto.CustomerOrderLogErrorDto;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
public class CustomerOrderLogErrorMapper {

    public CustomerOrderLogErrorDto toDto(CustomerOrderLogError customerOrderLogError) {
        CustomerOrderLogErrorDto customerOrderLogErrorDto = new CustomerOrderLogErrorDto();
        customerOrderLogErrorDto.setOrderNumber(customerOrderLogError.getOrderNumber());
        customerOrderLogErrorDto.setDateTime(customerOrderLogError.getDateTime());
        customerOrderLogErrorDto.setErrors(Collections.singletonList(customerOrderLogError.getErrors()));

        return customerOrderLogErrorDto;
    }

    public CustomerOrderLogError fromDto(CustomerOrderLogErrorDto customerOrderLogErrorDto) {
        CustomerOrderLogError customerOrderLogError = new CustomerOrderLogError();
        customerOrderLogError.setOrderNumber(customerOrderLogErrorDto.getOrderNumber());
        customerOrderLogError.setDateTime(customerOrderLogErrorDto.getDateTime());
        customerOrderLogError.setErrors(customerOrderLogErrorDto.getErrors().toString());
        return customerOrderLogError;
    }
}
