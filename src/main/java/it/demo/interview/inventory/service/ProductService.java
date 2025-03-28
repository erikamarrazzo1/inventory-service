package it.demo.interview.inventory.service;

import it.demo.interview.inventory.model.product.Product;
import it.demo.interview.inventory.model.product.dto.ProductDto;
import it.demo.interview.inventory.model.product.mapper.ProductMapper;
import it.demo.interview.inventory.repository.product.ProductRepository;
import it.demo.interview.inventory.utils.UUIDUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    
    private final static int PRODUCT_NUMBER_LENGTH = 8;

    ProductService(ProductRepository productRepository,
                   ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    public ProductDto save(ProductDto productDto) {
        Product product = productMapper.toEntity(productDto);
        product.setProductNumber(UUIDUtils.generateID(PRODUCT_NUMBER_LENGTH));
        product = productRepository.save(product);
        return productMapper.toDto(product);
    }

    public ProductDto update(Long id, ProductDto productDto) {
        Optional<Product> product = productRepository.findById(id);
        Assert.isTrue(product.isPresent(), "Product not found.");
        Product productUpdate = productMapper.partialUpdate(productDto, product.get());
        productUpdate = productRepository.save(productUpdate);
        return productMapper.toDto(productUpdate);
    }

    public Optional<ProductDto> getById(Long id) {
        return productRepository.findById(id).map(productMapper::toDto);
    }

    public List<ProductDto> getAll() {
        List<Product> products = productRepository.findAll();
        return products.stream().map(productMapper::toDto).collect(Collectors.toList());
    }

    public List<ProductDto> getAllByCategoryId(Long id) {
        List<Product> products = productRepository.findAllByProductCategoryId(id);
        return products.stream().map(productMapper::toDto).collect(Collectors.toList());
    }

    public void deleteByOrderNumber(Long id) {
        productRepository.deleteById(id);
    }

}
