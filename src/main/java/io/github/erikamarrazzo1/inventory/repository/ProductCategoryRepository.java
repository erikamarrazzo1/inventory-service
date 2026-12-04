package io.github.erikamarrazzo1.inventory.repository;

import io.github.erikamarrazzo1.inventory.model.productcategory.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductCategoryRepository extends JpaRepository<ProductCategory, Long> {
}
