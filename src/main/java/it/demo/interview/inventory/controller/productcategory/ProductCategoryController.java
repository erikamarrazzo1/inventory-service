package it.demo.interview.inventory.controller.productcategory;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import it.demo.interview.inventory.constant.ApiResourcePaths;
import it.demo.interview.inventory.model.productcategory.dto.ProductCategoryDto;
import it.demo.interview.inventory.service.ProductCategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static org.springframework.http.ResponseEntity.*;

@Tag(name = "Product Categories API")
@Slf4j
@RestController
@RequestMapping(ApiResourcePaths.PRODUCT_CATEGORIES)
public class ProductCategoryController {

    private final ProductCategoryService productCategoryService;

    public ProductCategoryController(ProductCategoryService productCategoryService) {
        this.productCategoryService = productCategoryService;
    }

    @Operation(summary = "Create a new product category.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "ProductCategory created successfully."),
            @ApiResponse(responseCode = "500", description = "Error occurred creating ProductCategory."),
            @ApiResponse(responseCode = "400", description = "Missing body.")
    })
    @PostMapping
    public ResponseEntity<ProductCategoryDto> createProductCategory(@RequestBody ProductCategoryDto productCategoryDto) {
        ProductCategoryDto result = productCategoryService.save(productCategoryDto);
        return ok().body(result);
    }

    @Operation(summary = "Get a product category by ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "ProductCategory founded."),
            @ApiResponse(responseCode = "404", description = "ProductCategory not found."),
            @ApiResponse(responseCode = "400", description = "Missing param."),
            @ApiResponse(responseCode = "500", description = "Error occurred retrieving ProductCategory.")
    })
    @GetMapping(value = "/{id}")
    public ResponseEntity<ProductCategoryDto> getProductCategory(@PathVariable Long id) {
        Optional<ProductCategoryDto> result = productCategoryService.getProductCategoryById(id);
        return result.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get all product category.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of ProductCategory."),
            @ApiResponse(responseCode = "500", description = "Error occurred retrieving list of ProductCategory.")
    })
    @GetMapping
    public ResponseEntity<List<ProductCategoryDto>> getAllProductCategories() {
        List<ProductCategoryDto> result = productCategoryService.getAllProductCategory();
        return ok().body(result);
    }

    @Operation(summary = "Delete a product category by ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "ProductCategory deleted."),
            @ApiResponse(responseCode = "404", description = "ProductCategory not found."),
            @ApiResponse(responseCode = "400", description = "Missing param."),
            @ApiResponse(responseCode = "500", description = "Error occurred deleting ProductCategory.")
    })
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteProductCategory(@PathVariable Long id) {
        productCategoryService.deleteProductCategoryById(id);
        return noContent().build();
    }
}
