package it.demo.interview.inventory.service;

import it.demo.interview.inventory.model.productcategory.ProductCategory;
import it.demo.interview.inventory.model.productcategory.dto.ProductCategoryDto;
import it.demo.interview.inventory.model.productcategory.mapper.ProductCategoryMapper;
import it.demo.interview.inventory.repository.productcategory.ProductCategoryRepository;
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

    public Optional<ProductCategoryDto> getById(Long id) {
        return productCategoryRepository.findById(id).map(productCategoryMapper::toDto);
    }

    public List<ProductCategoryDto> getAll() {
        List<ProductCategory> productCategoryList = productCategoryRepository.findAll();
        return productCategoryList.stream().map(productCategoryMapper::toDto).collect(Collectors.toList());
    }

    public void deleteById(Long id) {
        productCategoryRepository.deleteById(id);
    }
}
