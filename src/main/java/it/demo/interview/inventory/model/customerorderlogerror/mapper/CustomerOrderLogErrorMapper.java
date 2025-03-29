package it.demo.interview.inventory.model.customerorderlogerror.mapper;

import it.demo.interview.inventory.model.customerorderlogerror.CustomerOrderLogError;
import it.demo.interview.inventory.model.customerorderlogerror.dto.CustomerOrderLogErrorDto;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
public class CustomerOrderLogErrorMapper {

    public CustomerOrderLogErrorDto toDto(CustomerOrderLogError customerOrderLogError) {
        CustomerOrderLogErrorDto customerOrderLogErrorDto = new CustomerOrderLogErrorDto();
        customerOrderLogErrorDto.setOrderNumber(customerOrderLogError.getOrderNumber());
        customerOrderLogErrorDto.setErrors(Collections.singletonList(customerOrderLogError.getErrorMessage()));

        return customerOrderLogErrorDto;
    }

    public CustomerOrderLogError fromDto(CustomerOrderLogErrorDto customerOrderLogErrorDto) {
        CustomerOrderLogError customerOrderLogError = new CustomerOrderLogError();
        customerOrderLogError.setOrderNumber(customerOrderLogErrorDto.getOrderNumber());
        customerOrderLogError.setErrorMessage(customerOrderLogErrorDto.getErrors().toString());
        return customerOrderLogError;
    }
}
