package io.github.erikamarrazzo1.inventory.repository;

import io.github.erikamarrazzo1.inventory.model.customerorderproduct.CustomerOrderProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerOrderProductRepository extends JpaRepository<CustomerOrderProduct, Long> {
}
