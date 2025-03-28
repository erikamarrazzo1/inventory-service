package it.demo.interview.inventory.model.product.mapper;

import it.demo.interview.inventory.model.product.Product;
import it.demo.interview.inventory.model.product.dto.ProductDto;
import it.demo.interview.inventory.model.productcategory.ProductCategory;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductDto productDto) {
        Product product = new Product();
        product.setId(productDto.getId());
        product.setName(product.getName());
        product.setProductNumber(productDto.getProductNumber());
        product.setAmount(productDto.getAmount());
        ProductCategory productCategory = new ProductCategory();
        productCategory.setId(productDto.getProductCategoryId());
        product.setProductCategory(productCategory);
        return product;
    }

    public ProductDto toDto(Product product) {
        ProductDto productDto = new ProductDto();
        productDto.setId(product.getId());
        productDto.setProductName(product.getName());
        productDto.setProductNumber(product.getProductNumber());
        productDto.setProductCategoryId(product.getProductCategory().getId());
        productDto.setAmount(product.getAmount());
        return productDto;
    }

    public Product partialUpdate(ProductDto productDto, Product product) {
        ProductCategory productCategory = new ProductCategory();
        productCategory.setId(productDto.getProductCategoryId());
        product.setProductCategory(productCategory);
        product.setAmount(productDto.getAmount());
        product.setName(productDto.getProductName());
        return product;
    }
}
