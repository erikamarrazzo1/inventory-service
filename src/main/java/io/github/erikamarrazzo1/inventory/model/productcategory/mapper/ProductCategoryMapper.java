package io.github.erikamarrazzo1.inventory.model.productcategory.mapper;

import io.github.erikamarrazzo1.inventory.model.productcategory.ProductCategory;
import io.github.erikamarrazzo1.inventory.model.productcategory.dto.ProductCategoryDto;
import org.springframework.stereotype.Component;

@Component
public class ProductCategoryMapper {

    public ProductCategory toEntity(ProductCategoryDto productCategoryDto) {
        ProductCategory productCategory = new ProductCategory();
        productCategory.setId(productCategoryDto.getId());
        productCategory.setName(productCategoryDto.getName());
        productCategory.setDescription(productCategoryDto.getDescription());
        return productCategory;
    }

    public ProductCategoryDto toDto(ProductCategory productCategory) {
        ProductCategoryDto productCategoryDto = new ProductCategoryDto();
        productCategoryDto.setId(productCategory.getId());
        productCategoryDto.setName(productCategory.getName());
        productCategoryDto.setDescription(productCategory.getDescription());
        return productCategoryDto;
    }

    public ProductCategoryDto partialUpdate(ProductCategoryDto productCategoryDto, ProductCategory productCategory) {
        productCategory.setName(productCategoryDto.getName());
        productCategory.setDescription(productCategoryDto.getDescription());
        return productCategoryDto;
    }
}
