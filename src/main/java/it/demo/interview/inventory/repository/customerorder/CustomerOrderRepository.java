package it.demo.interview.inventory.repository.customerorder;

import it.demo.interview.inventory.model.customerorder.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {
    void deleteByOrderNumber(String orderNumber);
    Optional<CustomerOrder> findByOrderNumber(String orderNumber);
}
