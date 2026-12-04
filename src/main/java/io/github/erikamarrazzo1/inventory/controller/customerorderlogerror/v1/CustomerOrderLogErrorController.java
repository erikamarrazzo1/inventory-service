package io.github.erikamarrazzo1.inventory.controller.customerorderlogerror.v1;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.github.erikamarrazzo1.inventory.model.customerorderlogerror.dto.CustomerOrderLogErrorDto;
import io.github.erikamarrazzo1.inventory.service.CustomerOrderLogErrorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static io.github.erikamarrazzo1.inventory.constant.ApiResourcePaths.CUSTOMER_ORDER_LOG_ERRORS_V1;

@Tag(name = "Customer Order Log Error API")
@Slf4j
@RestController
@RequestMapping(CUSTOMER_ORDER_LOG_ERRORS_V1)
public class CustomerOrderLogErrorController {

    private final CustomerOrderLogErrorService customerOrderLogErrorService;


    public CustomerOrderLogErrorController(CustomerOrderLogErrorService customerOrderLogErrorService) {
        this.customerOrderLogErrorService = customerOrderLogErrorService;
    }

    @Operation(summary = "Get list of errors by order number.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "CustomerOrder founded."),
            @ApiResponse(responseCode = "404", description = "CustomerOrder not found."),
            @ApiResponse(responseCode = "400", description = "Missing param."),
            @ApiResponse(responseCode = "500", description = "Error occurred retrieving CustomerOrder.")
    })
    @GetMapping(value = "/{orderNumber}")
    public ResponseEntity<CustomerOrderLogErrorDto> getErrorsByOrderNumber(@PathVariable String orderNumber) {
        CustomerOrderLogErrorDto result = customerOrderLogErrorService.getErrorByOrderNumber(orderNumber);
        return ResponseEntity.ok(result);
    }
}
