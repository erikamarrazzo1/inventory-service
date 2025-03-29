package it.demo.interview.inventory.repository;

import it.demo.interview.inventory.model.customerorderproduct.CustomerOrderProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerOrderProductRepository extends JpaRepository<CustomerOrderProduct, Long> {
}
