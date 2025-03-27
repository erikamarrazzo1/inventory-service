package it.demo.interview.inventory.repository.productcategory;

import it.demo.interview.inventory.model.productcategory.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductCategoryRepository extends JpaRepository<ProductCategory, Long> {

    ProductCategory findById(long id);
    ProductCategory findByName(String name);

}
