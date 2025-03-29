package it.demo.interview.inventory.controller.product.v1;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import it.demo.interview.inventory.constant.ApiResourcePaths;
import it.demo.interview.inventory.model.product.dto.ProductDto;
import it.demo.interview.inventory.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static org.springframework.http.ResponseEntity.*;

@Tag(name = "Product API")
@Slf4j
@RestController
@RequestMapping(ApiResourcePaths.PRODUCTS_V1)
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(summary = "Create a new product.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Product created successfully."),
            @ApiResponse(responseCode = "500", description = "Error occurred creating Product."),
            @ApiResponse(responseCode = "400", description = "Missing body.")
    })
    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto) {
        ProductDto result = productService.save(productDto);
        return ok().body(result);
    }

    @Operation(summary = "Get a product by ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product founded."),
            @ApiResponse(responseCode = "404", description = "Product not found."),
            @ApiResponse(responseCode = "400", description = "Missing param."),
            @ApiResponse(responseCode = "500", description = "Error occurred retrieving Product.")
    })
    @GetMapping(value = "/{id}")
    public ResponseEntity<ProductDto> getProduct(@PathVariable Long id) {
        Optional<ProductDto> result = productService.getById(id);
        return result.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get all product.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of Product."),
            @ApiResponse(responseCode = "500", description = "Error occurred retrieving list of Product.")
    })
    @GetMapping
    public ResponseEntity<List<ProductDto>> getAllProduct() {
        List<ProductDto> result = productService.getAll();
        return ok().body(result);
    }

    @Operation(summary = "Get all product by product category ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of Product."),
            @ApiResponse(responseCode = "500", description = "Error occurred retrieving list of Product.")
    })
    @GetMapping(value = "/product-categories/{id}")
    public ResponseEntity<List<ProductDto>> getAllProductByProductCategory(@PathVariable Long id) {
        List<ProductDto> result = productService.getAllByCategoryId(id);
        return ok().body(result);
    }

    @Operation(summary = "Update a product by ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product updated."),
            @ApiResponse(responseCode = "400", description = "Missing param."),
            @ApiResponse(responseCode = "500", description = "Error occurred updating Product.")
    })
    @PatchMapping(value = "/{id}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable Long id, @RequestBody ProductDto productDto) {
        ProductDto result = productService.update(id, productDto);
        return ok().body(result);
    }


    @Operation(summary = "Delete a product category by ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Product deleted."),
            @ApiResponse(responseCode = "404", description = "Product not found."),
            @ApiResponse(responseCode = "400", description = "Missing param."),
            @ApiResponse(responseCode = "500", description = "Error occurred deleting Product.")
    })
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteByOrderNumber(id);
        return noContent().build();
    }
}
