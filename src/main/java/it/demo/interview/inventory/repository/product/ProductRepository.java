package it.demo.interview.inventory.repository.product;

import it.demo.interview.inventory.model.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByProductNumber(String productNumber);
    List<Product> findAllByProductCategoryName(String name);
    List<Product> findByProductCategoryId(long id);
}
