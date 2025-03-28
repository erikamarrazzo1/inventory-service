package it.demo.interview.inventory.controller.customerorder;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import it.demo.interview.inventory.constant.ApiResourcePaths;
import it.demo.interview.inventory.model.customerorder.CustomerOrderIndex;
import it.demo.interview.inventory.model.customerorder.dto.CustomerOrderDto;
import it.demo.interview.inventory.model.customerorder.search.CustomerOrderSearchParams;
import it.demo.interview.inventory.model.product.dto.ProductDto;
import it.demo.interview.inventory.service.CustomerOrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static it.demo.interview.inventory.constant.ApiResourcePaths.*;
import static org.springframework.http.ResponseEntity.ok;

@Tag(name = "Customer Order API")
@Slf4j
@RestController
@RequestMapping(CUSTOMER_ORDERS)
public class CustomerOrderController {

    private final CustomerOrderService customerOrderService;

    CustomerOrderController(CustomerOrderService customerOrderService) {
        this.customerOrderService = customerOrderService;
    }

    @Operation(summary = "Create a new customer order.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", content = {@Content(mediaType = "application/json")}, description = "Order created successfully."),
            @ApiResponse(responseCode = "500", content = {@Content(mediaType = "application/json")},  description = "Error occurred creating order."),
            @ApiResponse(responseCode = "400", content = {@Content(mediaType = "application/json")},  description = "Missing body.")
    })
    @PostMapping
    public ResponseEntity<CustomerOrderDto> createCustomerOrder(@RequestBody List<ProductDto> orderedProducts) {
        CustomerOrderDto result = customerOrderService.saveAndIndexOrder(orderedProducts);
        return ok().body(result);
    }

    @Operation(summary = "Get list of customer order paginated.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json")},  description = "Page of CustomerOrder."),
    })
    @GetMapping(value = SEARCH)
    public ResponseEntity<PagedModel<CustomerOrderIndex>> createCustomerOrder(CustomerOrderSearchParams params) {
        Page<CustomerOrderIndex> page = customerOrderService.searchOrders(params);
        PagedModel<CustomerOrderIndex> result = new PagedModel<>(page);
        return ok().body(result);
    }
}
