package io.github.erikamarrazzo1.inventory.service;

import io.github.erikamarrazzo1.inventory.model.customerorderlogerror.CustomerOrderLogError;
import io.github.erikamarrazzo1.inventory.model.customerorderlogerror.dto.CustomerOrderLogErrorDto;
import io.github.erikamarrazzo1.inventory.model.customerorderlogerror.mapper.CustomerOrderLogErrorMapper;
import io.github.erikamarrazzo1.inventory.repository.CustomerOrderLogErrorRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerOrderLogErrorServiceTest {

    @InjectMocks
    private CustomerOrderLogErrorService customerOrderLogErrorService;

    @Mock
    private CustomerOrderLogErrorRepository customerOrderLogErrorRepository;

    @Mock
    private CustomerOrderLogErrorMapper customerOrderLogErrorMapper;

    private CustomerOrderLogErrorDto customerOrderLogErrorDto;
    private CustomerOrderLogError customerOrderLogError;

    @BeforeEach
    void setUp() {
        customerOrderLogErrorDto = new CustomerOrderLogErrorDto();
        customerOrderLogErrorDto.setOrderNumber("ORD123");
        customerOrderLogErrorDto.setErrors(List.of("Error1", "Error2"));

        customerOrderLogError = new CustomerOrderLogError();
        customerOrderLogError.setOrderNumber("ORD123");
        customerOrderLogError.setErrors(List.of("Error1", "Error2").toString());
    }

    @Test
    void testSave() {
        when(customerOrderLogErrorMapper.fromDto(customerOrderLogErrorDto)).thenReturn(customerOrderLogError);
        customerOrderLogErrorService.save(customerOrderLogErrorDto);
        verify(customerOrderLogErrorMapper, times(1)).fromDto(customerOrderLogErrorDto);
        verify(customerOrderLogErrorRepository, times(1)).save(customerOrderLogError);
    }

    @Test
    void testGetErrorByOrderNumber() {
        when(customerOrderLogErrorRepository.findByOrderNumber("ORD123")).thenReturn(customerOrderLogError);
        when(customerOrderLogErrorMapper.toDto(customerOrderLogError)).thenReturn(customerOrderLogErrorDto);
        CustomerOrderLogErrorDto result = customerOrderLogErrorService.getErrorByOrderNumber("ORD123");
        verify(customerOrderLogErrorRepository, times(1)).findByOrderNumber("ORD123");
        verify(customerOrderLogErrorMapper, times(1)).toDto(customerOrderLogError);
        Assertions.assertEquals(result.getOrderNumber(), "ORD123");
    }
}

