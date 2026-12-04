package io.github.erikamarrazzo1.inventory.repository;

import io.github.erikamarrazzo1.inventory.model.customerorderlogerror.CustomerOrderLogError;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerOrderLogErrorRepository extends JpaRepository<CustomerOrderLogError, Long> {
    CustomerOrderLogError findByOrderNumber(String orderNumber);
}
