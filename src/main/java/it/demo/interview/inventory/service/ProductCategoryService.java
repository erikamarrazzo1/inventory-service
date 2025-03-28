package it.demo.interview.inventory.service;

import it.demo.interview.inventory.model.productcategory.ProductCategory;
import it.demo.interview.inventory.model.productcategory.dto.ProductCategoryDto;
import it.demo.interview.inventory.model.productcategory.mapper.ProductCategoryMapper;
import it.demo.interview.inventory.repository.productcategory.ProductCategoryRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductCategoryService {

    private final ProductCategoryRepository productCategoryRepository;
    private final ProductCategoryMapper productCategoryMapper;

    public ProductCategoryService(ProductCategoryRepository productCategoryRepository,
                                  ProductCategoryMapper productCategoryMapper) {
        this.productCategoryRepository = productCategoryRepository;
        this.productCategoryMapper = productCategoryMapper;
    }

    public ProductCategoryDto save(ProductCategoryDto productCategoryDto) {
        ProductCategory productCategory = productCategoryMapper.toEntity(productCategoryDto);
        productCategory = productCategoryRepository.save(productCategory);
        return productCategoryMapper.toDto(productCategory);
    }

    public Optional<ProductCategoryDto> getProductCategoryById(Long id) {
        Optional<ProductCategory> productCategory = productCategoryRepository.findById(id);
        return productCategory.map(productCategoryMapper::toDto);
    }

    public List<ProductCategoryDto> getAllProductCategory() {
        List<ProductCategory> productCategoryList = productCategoryRepository.findAll();
        return productCategoryList.stream().map(productCategoryMapper::toDto).collect(Collectors.toList());
    }

    public void deleteProductCategoryById(Long id) {
        productCategoryRepository.deleteById(id);
    }
}
