package it.demo.interview.inventory.service;

import it.demo.interview.inventory.model.product.Product;
import it.demo.interview.inventory.repository.product.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class ProductDomainService {

    private final ProductRepository productRepository;

    ProductDomainService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product save(Product product) {
        return productRepository.save(product);
    }

    public Optional<Product> geByProductNumber(String productNumber) {
        return productRepository.findByProductNumber(productNumber);
    }

    public List<Product> getAllByCategory(String productCategoryName) {
        return productRepository.findAllByProductCategoryName(productCategoryName);
    }

    public List<Product> getAllByCategory(Long productCategoryId) {
        return productRepository.findByProductCategoryId(productCategoryId);
    }
}
