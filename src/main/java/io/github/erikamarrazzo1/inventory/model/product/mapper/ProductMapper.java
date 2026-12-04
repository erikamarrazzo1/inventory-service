package io.github.erikamarrazzo1.inventory.model.product.mapper;

import io.github.erikamarrazzo1.inventory.model.product.Product;
import io.github.erikamarrazzo1.inventory.model.product.dto.ProductDto;
import io.github.erikamarrazzo1.inventory.model.productcategory.ProductCategory;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductDto productDto) {
        Product product = new Product();
        product.setId(productDto.getId());
        product.setName(product.getName());
        product.setProductNumber(productDto.getProductNumber());
        product.setPrice(productDto.getPrice());
        product.setCreateDateTime(productDto.getCreateDateTime());
        product.setAvailableStock(productDto.getAvailableStock());
        ProductCategory productCategory = new ProductCategory();
        productCategory.setId(productDto.getProductCategoryId());
        product.setProductCategory(productCategory);
        return product;
    }

    public ProductDto toDto(Product product) {
        ProductDto productDto = new ProductDto();
        productDto.setId(product.getId());
        productDto.setName(product.getName());
        productDto.setCreateDateTime(product.getCreateDateTime());
        productDto.setProductNumber(product.getProductNumber());
        productDto.setProductCategoryId(product.getProductCategory().getId());
        productDto.setPrice(product.getPrice());
        productDto.setAvailableStock(product.getAvailableStock());
        return productDto;
    }

    public Product partialUpdate(ProductDto productDto, Product product) {
        product.setPrice(productDto.getPrice() != null ? productDto.getPrice() : product.getPrice());
        product.setName(productDto.getName() != null ? productDto.getName() : product.getName());
        product.setAvailableStock(productDto.getAvailableStock() != null ? productDto.getAvailableStock() : product.getAvailableStock());
        return product;
    }
}
