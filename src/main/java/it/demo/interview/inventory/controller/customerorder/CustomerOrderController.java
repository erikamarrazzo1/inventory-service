package it.demo.interview.inventory.controller.customerorder;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import it.demo.interview.inventory.constant.ApiResourcePaths;
import it.demo.interview.inventory.model.customerorder.dto.CustomerOrderDto;
import it.demo.interview.inventory.model.product.dto.ProductDto;
import it.demo.interview.inventory.service.CustomerOrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.ResponseEntity.ok;

@Tag(name = "Order API")
@Slf4j
@RestController
@RequestMapping(ApiResourcePaths.CUSTOMER_ORDERS)
public class CustomerOrderController {

    private final CustomerOrderService customerOrderService;

    CustomerOrderController(CustomerOrderService customerOrderService) {
        this.customerOrderService = customerOrderService;
    }

    @Operation(summary = "Create a new customer order.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Order created successfully."),
            @ApiResponse(responseCode = "500", description = "Error occurred creating order."),
            @ApiResponse(responseCode = "400", description = "Missing body.")
    })
    @PostMapping
    public ResponseEntity<CustomerOrderDto> createCustomerOrder(@RequestBody List<ProductDto> orderedProducts) {
        log.info("Creating a new customer order...");
        CustomerOrderDto result = customerOrderService.saveAndIndexOrder(orderedProducts);
        return ok().body(result);
    }

}
