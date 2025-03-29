package it.demo.interview.inventory.controller.customerorder.v1;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import it.demo.interview.inventory.model.customerorder.dto.CustomerOrderDto;
import it.demo.interview.inventory.model.customerorder.search.CustomerOrderSearchParams;
import it.demo.interview.inventory.model.product.dto.ProductDto;
import it.demo.interview.inventory.service.CustomerOrderIndexService;
import it.demo.interview.inventory.service.CustomerOrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static it.demo.interview.inventory.constant.ApiResourcePaths.*;
import static org.springframework.http.ResponseEntity.noContent;
import static org.springframework.http.ResponseEntity.ok;

@Tag(name = "Customer Order API")
@Slf4j
@RestController
@RequestMapping(CUSTOMER_ORDERS_V1)
public class CustomerOrderController {

    private final CustomerOrderService customerOrderService;
    private final CustomerOrderIndexService customerOrderIndexService;

    CustomerOrderController(CustomerOrderService customerOrderService,
                            CustomerOrderIndexService customerOrderIndexService) {
        this.customerOrderService = customerOrderService;
        this.customerOrderIndexService = customerOrderIndexService;
    }

    @Operation(summary = "Create a new customer order.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", content = {@Content(mediaType = "application/json")}, description = "Order created successfully."),
            @ApiResponse(responseCode = "500", content = {@Content(mediaType = "application/json")},  description = "Error occurred creating order."),
            @ApiResponse(responseCode = "400", content = {@Content(mediaType = "application/json")},  description = "Missing body.")
    })
    @PostMapping
    public ResponseEntity<CustomerOrderDto> createCustomerOrder(@RequestBody List<ProductDto> orderedProducts) {
        CustomerOrderDto result = customerOrderService.saveAndIndex(orderedProducts);
        return ok().body(result);
    }

    @Operation(summary = "Get list of customer order paginated.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CustomerOrderSearchParams.class))},
                    description = "Page of CustomerOrder."),
    })
    @GetMapping(value = SEARCH)
    public ResponseEntity<PagedModel<CustomerOrderDto>> createCustomerOrder(CustomerOrderSearchParams params) {
        Page<CustomerOrderDto> page = customerOrderIndexService.searchOrders(params);
        PagedModel<CustomerOrderDto> result = new PagedModel<>(page);
        return ok().body(result);
    }

    @Operation(summary = "Update a customer order by order number.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "CustomerOrder updated."),
            @ApiResponse(responseCode = "400", description = "Missing param."),
            @ApiResponse(responseCode = "500", description = "Error occurred updating CustomerOrder.")
    })
    @PatchMapping(value = "/{orderNumber}")
    public ResponseEntity<CustomerOrderDto> updateCustomerOrder(@PathVariable String orderNumber, @RequestBody CustomerOrderDto customerOrderDto) {
        CustomerOrderDto result = customerOrderService.update(orderNumber, customerOrderDto);
        return ok().body(result);
    }

    @Operation(summary = "Get a customer order by order number.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "CustomerOrder founded."),
            @ApiResponse(responseCode = "404", description = "CustomerOrder not found."),
            @ApiResponse(responseCode = "400", description = "Missing param."),
            @ApiResponse(responseCode = "500", description = "Error occurred retrieving CustomerOrder.")
    })
    @GetMapping(value = "/{orderNumber}")
    public ResponseEntity<CustomerOrderDto> getCustomerOrder(@PathVariable String orderNumber) {
        Optional<CustomerOrderDto> result = customerOrderService.getByOrderNumber(orderNumber);
        return result.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Delete a product category by order number.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "ProductCategory deleted."),
            @ApiResponse(responseCode = "404", description = "ProductCategory not found."),
            @ApiResponse(responseCode = "400", description = "Missing param."),
            @ApiResponse(responseCode = "500", description = "Error occurred deleting ProductCategory.")
    })
    @DeleteMapping(value = "/{orderNumber}")
    public ResponseEntity<Void> deleteCustomerOrder(@PathVariable String orderNumber) {
        customerOrderService.deleteByOrderNumber(orderNumber);
        return noContent().build();
    }
}
