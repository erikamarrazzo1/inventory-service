package it.demo.interview.inventory.service;

import it.demo.interview.inventory.model.customerorderlogerror.CustomerOrderLogError;
import it.demo.interview.inventory.model.customerorderlogerror.dto.CustomerOrderLogErrorDto;
import it.demo.interview.inventory.model.customerorderlogerror.mapper.CustomerOrderLogErrorMapper;
import it.demo.interview.inventory.repository.CustomerOrderLogErrorRepository;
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
