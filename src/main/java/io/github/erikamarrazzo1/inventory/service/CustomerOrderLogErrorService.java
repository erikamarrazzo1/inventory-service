package io.github.erikamarrazzo1.inventory.service;

import io.github.erikamarrazzo1.inventory.model.customerorderlogerror.CustomerOrderLogError;
import io.github.erikamarrazzo1.inventory.model.customerorderlogerror.dto.CustomerOrderLogErrorDto;
import io.github.erikamarrazzo1.inventory.model.customerorderlogerror.mapper.CustomerOrderLogErrorMapper;
import io.github.erikamarrazzo1.inventory.repository.CustomerOrderLogErrorRepository;
import org.springframework.stereotype.Service;

@Service
public class CustomerOrderLogErrorService {

    private final CustomerOrderLogErrorRepository customerOrderLogErrorRepository;
    private final CustomerOrderLogErrorMapper customerOrderLogErrorMapper;

    public CustomerOrderLogErrorService(CustomerOrderLogErrorRepository customerOrderLogErrorRepository,
                                        CustomerOrderLogErrorMapper customerOrderLogErrorMapper) {
        this.customerOrderLogErrorRepository = customerOrderLogErrorRepository;
        this.customerOrderLogErrorMapper = customerOrderLogErrorMapper;
    }

    public void save(CustomerOrderLogErrorDto customerOrderLogErrorDto) {
        CustomerOrderLogError customerOrderLogError = customerOrderLogErrorMapper.fromDto(customerOrderLogErrorDto);
        customerOrderLogErrorRepository.save(customerOrderLogError);
    }

    public CustomerOrderLogErrorDto getErrorByOrderNumber(String orderNumber) {
        return customerOrderLogErrorMapper.toDto(customerOrderLogErrorRepository.findByOrderNumber(orderNumber));
    }
}
